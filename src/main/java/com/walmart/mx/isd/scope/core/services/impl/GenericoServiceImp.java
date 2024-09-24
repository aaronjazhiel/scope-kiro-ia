package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.ScopeRequest;
import com.walmart.mx.isd.scope.core.dto.TiposSortColumn;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;
import com.walmart.mx.isd.scope.core.repositories.CatalogosAdministracionRepository;
import com.walmart.mx.isd.scope.core.repositories.HistorialComentarioRepository;
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsCatalogsRepository;
import com.walmart.mx.isd.scope.core.repositories.PrototipoRepository;
import com.walmart.mx.isd.scope.core.repositories.ViewTiposPrototiposRepository;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;


@Service
@Slf4j
public class GenericoServiceImp implements GenericoService {

    private  final JpaLayoutRepository layoutRepository;
    private  final HistorialComentarioRepository historialComentarioRepository;
    private  final OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository;

    @Autowired
    ViewTiposPrototiposRepository viewTiposPrototiposRepository;


    private final Utileria utileria;
    private final CatalogosAdministracionRepository catalogosAdministracionRepository;
    private  final PrototipoRepository prototipoRepository;

    public GenericoServiceImp(JpaLayoutRepository layoutRepository, HistorialComentarioRepository historialComentarioRepository, OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository, Utileria utileria, CatalogosAdministracionRepository catalogosAdministracionRepository, PrototipoRepository prototipoRepository) {
        this.layoutRepository = layoutRepository;
        this.historialComentarioRepository = historialComentarioRepository;
        this.ordersLayoutsCatalogsRepository = ordersLayoutsCatalogsRepository;
        this.utileria = utileria;
        this.catalogosAdministracionRepository = catalogosAdministracionRepository;
        this.prototipoRepository = prototipoRepository;
    }

    public Page<ViewTipoPrototipoModel> getTipos(Integer idPrototipo, PageParams pageParams) {

        Integer pageNumber = (pageParams.getPageNumber() != null) ? pageParams.getPageNumber() : 0;
        Integer pageSize = (pageParams.getPageSize() != null) ? pageParams.getPageSize() : 20;
        Sort.Direction direction = Sort.Direction.DESC;

        String sort = "idTipo";
        TiposSortColumn sortColumn = TiposSortColumn.fromSortColumn(sort);

        Pageable page = PageRequest.of(pageNumber, pageSize, Sort.by(direction, sortColumn.getDbColumn()));
        Page<ViewTipoPrototipoModel> responseBd = viewTiposPrototiposRepository.findByIdPrototipo(idPrototipo, page);
        log.info("ResponseBd:{}", responseBd);
        return responseBd;
    }

    @Override
    public byte[] exportScope(Integer idLayout) {

        LayoutsModel layoutModel = layoutRepository.findByIdLayout(idLayout);


        List<ScCatalogosAdministracionModel> model = catalogosAdministracionRepository.findAllByIdPrototipo(layoutModel.getIdPrototipo());

        List<OrdersLayoutsCatalogsModel> ScopModificado = ordersLayoutsCatalogsRepository.findByIdLayouts(Long.valueOf(idLayout));

        for (OrdersLayoutsCatalogsModel persona2 : ScopModificado) {
            for (ScCatalogosAdministracionModel persona1 : model) {
                if (persona1.getIdCatalogo()== persona2.getIdCatalogo()) {
                    persona1.setCantidadDispositivo(Long.parseLong(persona2.getCantidadDispositivos())); // Modificar el nombre
                }
            }
        }





        //merge de total de cagatlof vs catalgoos modificados
        String nombreNegocio=prototipoRepository.findidNegocioByPrototipo(layoutModel.getIdPrototipo());

        PrototipoModelo prototipo = prototipoRepository.findByIdPrototipo(layoutModel.getIdPrototipo());

        List<ScHistorialComentario> comentarios = historialComentarioRepository.findByIdOrder(Long.valueOf(idLayout));
        ScopeRequest scopeRequest = new  ScopeRequest();
        scopeRequest.setIdLayout(layoutModel.getIdLayouts());
        scopeRequest.setIdPrototipo(layoutModel.getIdPrototipo());
        scopeRequest.setNombreNegocio(nombreNegocio);
        scopeRequest.setIdFormato(Math.toIntExact(prototipo.getIdFormato()));
        scopeRequest.setDescNegocio(prototipo.getDescPrototipo());
        scopeRequest.setCatalogo(model);
        scopeRequest.setComentarios(comentarios);
        scopeRequest.setUsuarioPropietario(layoutModel.getUsrPropietario());


        byte[] response = new byte[0];
        try {
            response = utileria.generateScope(scopeRequest);
        } catch (IOException | BusinessException e) {
            e.printStackTrace();
        }
        return response;

    }
}

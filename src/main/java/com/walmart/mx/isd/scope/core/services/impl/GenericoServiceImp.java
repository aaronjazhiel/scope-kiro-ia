package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.ScopeRequest;
import com.walmart.mx.isd.scope.core.dto.ScopeResponse;
import com.walmart.mx.isd.scope.core.dto.TiposSortColumn;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsComboCatalogsModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;
import com.walmart.mx.isd.scope.core.repositories.CatalogosAdministracionRepository;
import com.walmart.mx.isd.scope.core.repositories.HistorialComentarioRepository;
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsCatalogsRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsComboCatalogsRepository;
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
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
@Slf4j
public class GenericoServiceImp implements GenericoService {

    private  final JpaLayoutRepository layoutRepository;
    private  final HistorialComentarioRepository historialComentarioRepository;
    private  final OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository;
    private  final  OrdersLayoutsComboCatalogsRepository ordersLayoutsComboCatalogsRepository;

    @Autowired
    ViewTiposPrototiposRepository viewTiposPrototiposRepository;


    private final Utileria utileria;
    private final CatalogosAdministracionRepository catalogosAdministracionRepository;
    private  final PrototipoRepository prototipoRepository;

    public GenericoServiceImp(JpaLayoutRepository layoutRepository, HistorialComentarioRepository historialComentarioRepository, OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository, OrdersLayoutsComboCatalogsRepository ordersLayoutsComboCatalogsRepository, Utileria utileria, CatalogosAdministracionRepository catalogosAdministracionRepository, PrototipoRepository prototipoRepository) {
        this.layoutRepository = layoutRepository;
        this.historialComentarioRepository = historialComentarioRepository;
        this.ordersLayoutsCatalogsRepository = ordersLayoutsCatalogsRepository;
        this.ordersLayoutsComboCatalogsRepository = ordersLayoutsComboCatalogsRepository;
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
    @Transactional(readOnly = true)
    public ScopeResponse exportScope(Integer idLayout) {
        ScopeResponse scopeResponse = new ScopeResponse();
        List<ScCatalogosAdministracionModel> model = new ArrayList<>();
        LayoutsModel layoutModel = layoutRepository.findByIdLayout(idLayout);

        if (layoutModel ==null){
            log.error( "no se encuentra informacion para el id"+idLayout);
        }

        List<ScCatalogosAdministracionModel> catalogobyPrototipo = catalogosAdministracionRepository.findAllByIdPrototipoAndEstatusNot(Long.valueOf(layoutModel.getIdPrototipo()), 2);
        model.addAll(catalogobyPrototipo);

        List<OrdersLayoutsComboCatalogsModel> orderCabecera = ordersLayoutsComboCatalogsRepository.findByIdLayouts(Long.valueOf(idLayout));
        Map<Integer,Integer> orderComboIdsMap = new HashMap<>();

        for (OrdersLayoutsComboCatalogsModel ordersLayoutsComboCatalogsModel : orderCabecera) {
            Long idOrderCombo = ordersLayoutsComboCatalogsModel.getIdOrderCombo();
            orderComboIdsMap.put(idOrderCombo.intValue(), ordersLayoutsComboCatalogsModel.getCantidad());
        }

        List<OrdersLayoutsCatalogsModel> detalleOrdenes = ordersLayoutsCatalogsRepository.findAllByIdOrderComboIn(orderComboIdsMap.keySet().stream().collect(Collectors.toList()));

        //##Obtener listado de combos del objeto request y validar la informacion
        List<Long> listaDeIdsDistinct = detalleOrdenes.stream()
                .map(OrdersLayoutsCatalogsModel::getIdCatalogo)  // Extraemos el ID de cada objeto
                .distinct()            // Eliminamos los duplicados
                .collect(Collectors.toList());


        Map<Long, List<OrdersLayoutsCatalogsModel>> deviceDetalleOrden = detalleOrdenes.stream().collect(Collectors.groupingBy(OrdersLayoutsCatalogsModel::getIdCatalogo));

        // Mapear el ID de los catálogos para no repetir búsquedas
        Map<Long, ScCatalogosAdministracionModel> catalogosMap = model.stream()
                .collect(Collectors.toMap(ScCatalogosAdministracionModel::getIdCatalogo, catalogo -> catalogo));


        Map<Long, Long> catalogoCantidadMap = listaDeIdsDistinct.stream()
                .collect(Collectors.toMap(
                        id -> id,
                        id -> deviceDetalleOrden.get(id).stream()
                                .mapToLong(detailEquipo -> Long.parseLong(detailEquipo.getCantidadDispositivos()) * orderComboIdsMap.get(detailEquipo.getIdOrderCombo()))
                                .sum()
                ));

        // Modificar o agregar los elementos de 'catalogosMap'
        catalogoCantidadMap.forEach((detalleId, cantidad) -> {
            ScCatalogosAdministracionModel catalogo = catalogosMap.get(detalleId);
            if (catalogo != null) {
                catalogo.setCantidadDispositivo(cantidad);
            }
        });

        //mcaperge de total de cagatlof vs catalgoos modificados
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

            LocalDate currentDate = LocalDate.now();
            int year = currentDate.getYear();

            nombreNegocio=" "+idLayout+" SCOPE Sistemas " +nombreNegocio+ " "+prototipo.getDescPrototipo() +" Emisión "+year+".xlsx";
            scopeResponse.setNombre( nombreNegocio);
            scopeResponse.setFile(response);
        } catch (IOException | BusinessException e) {
            e.printStackTrace();
        }
        return scopeResponse;
    }
}
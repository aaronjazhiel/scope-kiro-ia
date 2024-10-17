package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.AdministradorCatalogoEnum;
import com.walmart.mx.isd.scope.core.dto.Catalog;
import com.walmart.mx.isd.scope.core.dto.CatalogoRequest;
import com.walmart.mx.isd.scope.core.dto.ComboEquipoRequest;
import com.walmart.mx.isd.scope.core.dto.ComboRequest;
import com.walmart.mx.isd.scope.core.dto.Equipos;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.ComboClass;
import com.walmart.mx.isd.scope.core.model.ComboDevicesCountProjection;
import com.walmart.mx.isd.scope.core.model.ComboEquipoModel;
import com.walmart.mx.isd.scope.core.model.ComboFormatoNegocioProjection;
import com.walmart.mx.isd.scope.core.model.ComboMaestro;
import com.walmart.mx.isd.scope.core.model.ComboMaestroEquipoDetalle;
import com.walmart.mx.isd.scope.core.model.ComboModel;
import com.walmart.mx.isd.scope.core.model.ComboNegocioClass;
import com.walmart.mx.isd.scope.core.model.ComboNegocioModel;
import com.walmart.mx.isd.scope.core.model.DevicesByComboProjection;
import com.walmart.mx.isd.scope.core.model.EquiposProjection;
import com.walmart.mx.isd.scope.core.model.FormatoNegocioModel;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.PrototiposProjection;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.repositories.CatalogosAdministracionRepository;
import com.walmart.mx.isd.scope.core.repositories.ComboEquipoRepository;
import com.walmart.mx.isd.scope.core.repositories.ComboNegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.ComboRepository;
import com.walmart.mx.isd.scope.core.repositories.FormatosNegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.NegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.PrototipoRepository;
import com.walmart.mx.isd.scope.core.repositories.TiposRepository;
import com.walmart.mx.isd.scope.core.response.EquipoResponse;
import com.walmart.mx.isd.scope.core.response.FormatoNegocioResponse;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.response.PrototipoResponse;
import com.walmart.mx.isd.scope.core.response.ResponseFileAdmin;
import com.walmart.mx.isd.scope.core.utils.ScopeUtils;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


@Slf4j
@Service
public class AdministracionCatalogoService {

    private final TiposRepository tiposRepository;
    private final PrototipoRepository prototipoRepository;
    private  final Utileria utileria;
    private final NegocioRepository negocioRepository;
    private final CatalogosAdministracionRepository catalogosAdministracionRepository;
    private final FormatosNegocioRepository formatosNegocioRepository;
    private  final ComboEquipoRepository comboEquipoRepository;
    private  final ComboRepository comboRepository;
    private  final ComboNegocioRepository comboNegocioRepository;
    private  Integer desactivadoEstatus=2;

    public AdministracionCatalogoService(TiposRepository tiposRepository, PrototipoRepository prototipoRepository, Utileria utileria, NegocioRepository negocioRepository, CatalogosAdministracionRepository catalogosAdministracionRepository, FormatosNegocioRepository formatosNegocioRepository, ComboEquipoRepository comboEquipoRepository, ComboRepository comboRepository, ComboNegocioRepository comboNegocioRepository) {
        this.tiposRepository = tiposRepository;
        this.prototipoRepository = prototipoRepository;
        this.utileria = utileria;
        this.negocioRepository = negocioRepository;
        this.catalogosAdministracionRepository = catalogosAdministracionRepository;
        this.formatosNegocioRepository = formatosNegocioRepository;
        this.comboEquipoRepository = comboEquipoRepository;
        this.comboRepository = comboRepository;
        this.comboNegocioRepository = comboNegocioRepository;
    }

    public GenericResponse<Page<Tipos>> getTiposList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"id");
            Pageable page = utileria.getPage(pageParams);
            Page<Tipos> responseBd = tiposRepository.findAllByEstatusNot(desactivadoEstatus,page);
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }

    public GenericResponse<Page<PrototipoResponse>> getPrototipoList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{

            List<Integer>estatus = new ArrayList<>();
            if(pageParams.getEstatus()==null){
                estatus.add(1);
                estatus.add(0);
            }else{
                estatus.add(pageParams.getEstatus());
            }



            PageImpl<PrototipoResponse> valor=null;
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idPrototipo");
            //crear utileria para simplificar codigo
            Pageable page = utileria.getPage(pageParams);
            Page<PrototipoModelo> responseBd;

            if(pageParams.getIdPrototipo()!=null){
                responseBd = prototipoRepository.findByIdPrototipoAndEstatusIn(Long.valueOf(pageParams.getIdPrototipo()),estatus,page);
            }else if(pageParams.getDescFormato()!=null&&!pageParams.getDescFormato().isEmpty()){
                responseBd = prototipoRepository.findBySecondaryEntityAttribute(pageParams.getDescFormato(),estatus,page);
            }else if(pageParams.getDescPrototipo()!=null&&!pageParams.getDescPrototipo().isEmpty()) {
                responseBd = prototipoRepository.findByDescPrototipoAndEstatusIn(pageParams.getDescPrototipo(), estatus,page);
            }else if(pageParams.getIdFormato()!=null&&!pageParams.getIdFormato().isEmpty()) {
                List<Long> lista = pageParams.getIdFormato().isEmpty() ?
                        Arrays.asList() :
                        Arrays.stream(pageParams.getIdFormato().split(","))
                                .map(Long::parseLong) // Convertimos cada String a Long
                                .collect(Collectors.toList());
                responseBd = prototipoRepository.findByIdFormatoInAndEstatusIn(lista, estatus,page);

            }else{
                responseBd = prototipoRepository.findAllByEstatusIn(estatus,page);
            }


            List<PrototipoResponse> productosModificados = responseBd.getContent().stream()
                    .map(elt -> {
                        PrototipoResponse prototipoResponse = new PrototipoResponse();
                        prototipoResponse.setIdPrototipo(elt.getIdPrototipo());
                        prototipoResponse.setIdFormato(elt.getIdFormato());
                        prototipoResponse.setDescFormato(elt.getFormatoNegocioModel().getDescFormato());
                        prototipoResponse.setDescPrototipo(elt.getDescPrototipo());
                        prototipoResponse.setEstatus(elt.getEstatus());
                        return prototipoResponse;

                    })
                    .collect(Collectors.toList());

            valor = new PageImpl<>(productosModificados, page, responseBd.getTotalElements());


            response.setCode(0);
            response.setMessage("OK");
            response.setResult(valor);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }

    public GenericResponse<Page<NegocioModel>> getNegocioList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            Page<NegocioModel> responseBd;
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idNegocio");
            //crear utileria para simplificar codigo
            Pageable page = utileria.getPage(pageParams);
            if(pageParams.getDescNegocio()!=null&&!pageParams.getDescNegocio().isEmpty()){
                responseBd = negocioRepository.findAllByDescNegocioAndEstatusNot(pageParams.getDescNegocio(),desactivadoEstatus,page);
            }else{
                responseBd = negocioRepository.findAllByEstatusNot(desactivadoEstatus,page);
            }

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }

    public GenericResponse<Page<EquiposProjection>> getCatalogosList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();

        try{
            pageParams.setSort("ID_CATALOGO");
            Pageable page = utileria.getPage(pageParams);

            Long idPrototipo = null;
            if(pageParams.getIdPrototipo() == null){
                if(pageParams.getDescPrototipo() != null && !pageParams.getDescPrototipo().isEmpty()){
                    PrototiposProjection prototipoModelo = prototipoRepository.findByDescPrototipo(pageParams.getDescPrototipo());
                    idPrototipo = prototipoModelo.getIdPrototipo();
                }
            }else{
                idPrototipo = Long.valueOf(pageParams.getIdPrototipo());
            }

            Page<EquiposProjection> responseBd = catalogosAdministracionRepository.findBySecondaryAll(idPrototipo,
                                                                                                      desactivadoEstatus,
                                                                                                      pageParams.getDescCatalogo(),
                                                                                                      pageParams.getTipo(),
                                                                                                      page);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);
        }catch (Exception exc){
            log.error("EXCEPCION AL CONSULTAR EQUIPOS", exc);
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }
    public GenericResponse<List<String>> getCatalogosAdminList() {
        GenericResponse response = new GenericResponse();
        try{
            List<String> responseService = Arrays.stream(Catalog.values()).map(Enum::name).collect(Collectors.toList());
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseService);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }
    public GenericResponse<Page<FormatoNegocioResponse>> getFormatoNegociosList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            Page<FormatoNegocioModel> responseBd;
            PageImpl<FormatoNegocioResponse> valor=null;
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idFormato");
            Pageable page = utileria.getPage(pageParams);

            if(pageParams.getDescNegocio()!=null&&!pageParams.getDescNegocio().isEmpty()){
                responseBd=  formatosNegocioRepository.findByNombreNecio(pageParams.getDescNegocio(),desactivadoEstatus,page);
            }else{
                responseBd = formatosNegocioRepository.findAllByEstatusNot(desactivadoEstatus,page);
            }

            List<FormatoNegocioResponse> productosModificados = responseBd.getContent().stream()
                    .map(elt -> {
                        FormatoNegocioResponse formatoNegocioResponse = new FormatoNegocioResponse();
                        formatoNegocioResponse.setIdFormato(elt.getIdFormato());
                        formatoNegocioResponse.setIdNegocio(elt.getIdNegocio());
                        formatoNegocioResponse.setDescFormato(elt.getDescFormato());
                        formatoNegocioResponse.setDescNegocio(elt.getNegocioModel().getDescNegocio());
                        formatoNegocioResponse.setEstatus(elt.getEstatus());
                        return formatoNegocioResponse;

                    })
                    .collect(Collectors.toList());

            valor = new PageImpl<>(productosModificados, page, responseBd.getTotalElements());

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(valor);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }


    public GenericResponse<Boolean> updateStatusTipoEquipo(Long id) {
        log.info("updateStatusEquipo::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            Tipos tipoEquipo;
            tipoEquipo = tiposRepository.findById(Math.toIntExact(id));
            if(tipoEquipo==null){
                throw new Exception("no existe el id "+id);
            }
            Integer status = tipoEquipo.getEstatus().equals(1) ? 0 : 1;
            tipoEquipo.setEstatus(status);
            tiposRepository.save(tipoEquipo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("updateStatusEquipo::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> updateStatusPrototipos(Long id) {
        log.info("updateStatusPrototipos::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            PrototipoModelo prototipoModelo = prototipoRepository.findByIdPrototipo(id);
            if(prototipoModelo==null){
                throw new Exception("no existe el id "+id);
            }
            Integer status = prototipoModelo.getEstatus().equals(1) ? 0 : 1;
            prototipoModelo.setEstatus(status);
            prototipoRepository.save(prototipoModelo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("eliminarTipoEquipo::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> updateStatusNegocios(Long id) {
        log.info("updateStatusNegocios::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            NegocioModel negocios = negocioRepository.findByIdNegocio(Math.toIntExact(id));
            if(negocios==null){
                throw new Exception("no existe el id "+id);
            }
            Integer status = negocios.getEstatus().equals(1) ? 0 : 1;
            negocios.setEstatus(status);
            negocioRepository.save(negocios);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("updateStatusNegocios::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> updateStatusformatoNegocio(Long id) {
        log.info("updateStatusformatoNegocio::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            FormatoNegocioModel fomatoNegocio = formatosNegocioRepository.findByIdFormato(Math.toIntExact(id));
            if(fomatoNegocio==null){
                throw new Exception("no existe el id "+id);
            }
            Integer status = fomatoNegocio.getEstatus().equals(1) ? 0 : 1;
            fomatoNegocio.setEstatus(status);
            formatosNegocioRepository.save(fomatoNegocio);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("updateStatusformatoNegocio::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> updateStatusEquipos(Long id) {
        log.info("updateStatusCatalgos::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            ScCatalogosAdministracionModel catalogo = catalogosAdministracionRepository.findByIdCatalogo(id);
            if(catalogo==null){
                throw new Exception("no existe el id "+id);
            }
            Integer status = catalogo.getEstatus().equals(1) ? 0 : 1;
            catalogo.setEstatus(status);
            catalogosAdministracionRepository.save(catalogo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("updateStatusCatalgos::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> desactivarEquipo(Long id) {
        log.info("eliminarTipoEquipo::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            Tipos tipoEquipo;
            tipoEquipo = tiposRepository.findById(Math.toIntExact(id));
            if(tipoEquipo==null){
                throw new Exception("no existe el id "+id);
            }

            tipoEquipo.setEstatus(2);
            tiposRepository.save(tipoEquipo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("eliminarTipoEquipo::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> desactivarPrototipos(Long id) {
        log.info("eliminarTipoEquipo::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            PrototipoModelo prototipoModelo = prototipoRepository.findByIdPrototipo(id);
            if(prototipoModelo==null){
                throw new Exception("no existe el id "+id);
            }
            prototipoModelo.setEstatus(2);
            prototipoRepository.save(prototipoModelo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("eliminarTipoEquipo::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> desactivarNegocios(Long id) {
        log.info("desactivarNegocios::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            NegocioModel negocios = negocioRepository.findByIdNegocio(Math.toIntExact(id));
            if(negocios==null){
                throw new Exception("no existe el id "+id);
            }
            negocios.setEstatus(2);
            negocioRepository.save(negocios);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("desactivarNegocios::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> desactivarformatoNegocio(Long id) {
        log.info("desactivarformatoNegocio::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            FormatoNegocioModel fomatoNegocio = formatosNegocioRepository.findByIdFormato(Math.toIntExact(id));
            if(fomatoNegocio==null){
                throw new Exception("no existe el id "+id);
            }
            fomatoNegocio.setEstatus(2);
            formatosNegocioRepository.save(fomatoNegocio);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("desactivarformatoNegocio::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Boolean> desactivarCatalgos(Long id) {
        log.info("desactivarCatalgos::REQUEST::{}", id);
        GenericResponse<Boolean> response = new GenericResponse<>();
        try{
            ScCatalogosAdministracionModel catalogo = catalogosAdministracionRepository.findByIdCatalogo(id);
            if(catalogo==null){
                throw new Exception("no existe el id "+id);
            }
            catalogo.setEstatus(2);
            catalogosAdministracionRepository.save(catalogo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("desactivarCatalgos::Exception::{}",e.getMessage());
        }

        return response;
    }

    public GenericResponse<Integer> mergeTipoEquipos(CatalogoRequest request) {
        log.info("mergeTipoEquipos::REQUEST::{}", request);
        GenericResponse<Integer> response = new GenericResponse<>();

        try{
            Tipos tipoEquipo;
            tipoEquipo = tiposRepository.findById(request.getId());
            Tipos nombreBd = tiposRepository.findByNombre(request.getNombre());
            if(tipoEquipo==null){
                tipoEquipo = new Tipos();

            }

            if (nombreBd!=null){
                if(request.getId()==null){
                    log.info("ya exit");
                    throw new  Exception("ya existe el nombre a validar");
                }else{
                    if (request.getId()==nombreBd.getId()){
                        throw new  Exception("ya existe el nombre a validar");
            }
                }
            }






            tipoEquipo.setNombre(request.getNombre());
            tipoEquipo.setEstatus(1);
            tipoEquipo=tiposRepository.save(tipoEquipo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(tipoEquipo.getId());
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("mergeTipoEquipos::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Integer> mergenegocios(CatalogoRequest request) {
        log.info("mergeNegocios::REQUEST::{}", request);
        GenericResponse<Integer> response = new GenericResponse<>();
        try{
            NegocioModel negocios=null;

            if (request.getIdNegocio()!=null){
                negocios = negocioRepository.findByIdNegocio(request.getIdNegocio());
                if(negocios==null){
                    throw new Exception("no existe el id a actualizar");
                }
            }else{
                negocios = new NegocioModel();
            }

            negocios.setDescNegocio(request.getDescNegocio());
            negocios.setEstatus(1);
            negocios=negocioRepository.save(negocios);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(negocios.getIdNegocio());
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("mergeNegocios::Exception::{}",e.getMessage());
        }

        return response;
    }
    public GenericResponse<Integer> mergeFormatoNegocios(CatalogoRequest request) {
        log.info("mergeFormatoNegocios::REQUEST::{}", request);
        GenericResponse<Integer> response = new GenericResponse<>();
        try{
            FormatoNegocioModel formatoNegocioModel;


            if (request.getIdFormato()!=null){
                formatoNegocioModel = formatosNegocioRepository.findByIdFormato(request.getIdFormato());
                if(formatoNegocioModel==null){
                    throw new Exception("no existe el id a actualizar");
                }
            }else{
                formatoNegocioModel = new FormatoNegocioModel();
            }

            if (request.getIdNegocio()!=null&&formatoNegocioModel.getIdNegocio()!=request.getIdNegocio()){
                NegocioModel idnegocio = negocioRepository.findByIdNegocio(request.getIdNegocio());

                if(idnegocio ==null){
                    throw new Exception("no existe id Negocio a actualizar , favor de validar");
                }

                formatoNegocioModel.setIdNegocio(request.getIdNegocio());
            }

            formatoNegocioModel.setDescFormato(request.getDescFormato());
            formatoNegocioModel.setEstatus(1);
            FormatoNegocioModel id = formatosNegocioRepository.save(formatoNegocioModel);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(id.getIdFormato());

        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("mergeFormatoNegocios::Exception::{}",e.getMessage());
            e.printStackTrace();
        }
        return response;
    }
    public GenericResponse<Integer> mergePrototipos(CatalogoRequest request) {
        log.info("mergePrototipos::REQUEST::{}", request);
        GenericResponse<Integer> response = new GenericResponse<>();
        try{
            PrototipoModelo prototipoModelo;
            if (request.getIdPrototipo()!=null){
                prototipoModelo = prototipoRepository.findByIdPrototipo(request.getIdPrototipo());
                if(prototipoModelo==null){
                    throw new Exception("no existe el id a actualizar");
                }
            }else{
                prototipoModelo = new PrototipoModelo();
            }

            if (request.getIdFormato()!=null&&prototipoModelo.getIdFormato()!=request.getIdFormato()){
                FormatoNegocioModel idSecundario = formatosNegocioRepository.findByIdFormato(request.getIdFormato());
                if(idSecundario ==null){
                    throw new Exception("no existe id Formato a actualizar , favor de validar");
                }
                prototipoModelo.setIdFormato(request.getIdFormato());
            }
            prototipoModelo.setDescPrototipo(request.getDescPrototipo());
            prototipoModelo.setEstatus(1);
            log.info("pro:{}",prototipoModelo);
            PrototipoModelo id = prototipoRepository.save(prototipoModelo);
            Integer idPrototipo= Math.toIntExact(id.getIdPrototipo());

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(idPrototipo);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("mergeFormatoNegocios::Exception::{}",e.getMessage());
            e.printStackTrace();
        }

        return response;
    }
    public GenericResponse<Integer> mergeCatalogos(CatalogoRequest request) {
        log.info("mergeCatalogos::REQUEST::{}", request);
        GenericResponse<Integer> response = new GenericResponse<>();
        try{
            ScCatalogosAdministracionModel catalogos=null;
            if (request.getIdCatalogo()!=null){
                catalogos = catalogosAdministracionRepository.findByIdCatalogo(Long.valueOf(request.getIdCatalogo()));
                if(catalogos==null){
                    throw new Exception("no existe el id a actualizar");
                }
            }else{
                catalogos = new ScCatalogosAdministracionModel();
            }


            if(request.getIdTipo()!=null){
                Tipos tipo = tiposRepository.findById(request.getIdTipo());
                if(tipo==null){
                    throw new Exception("no existe el id tipo a proporcionado verifique la informacion");
                }else{
                    catalogos.setIdTipo(Long.valueOf(request.getIdTipo()));
                    catalogos.setTipo(tipo.getNombre());
                }

            }

            if(request.getIdPrototipo()>=0){
                PrototipoModelo idPrototipo = prototipoRepository.findByIdPrototipo(request.getIdPrototipo());

                if(idPrototipo==null){
                    throw new Exception("no existe el id Prototipo   proporcionado verifique la informacion");
                }else{
                    catalogos.setIdPrototipo(request.getIdPrototipo());
                }
            }

            catalogos.setEquipo(request.getEquipo());
            catalogos.setUbicacion(request.getUbicacion());
            catalogos.setImagenConfiguracion(request.getImagenConfiguracion());
            catalogos.setOpcion(request.getOpcion());
            catalogos.setModeloNumeroParte(request.getModeloNumeroParte());
            catalogos.setResponsableIt(request.getResponsableIt());
            catalogos.setProveedor(request.getProveedor());
            catalogos.setDescripcion(request.getDescripcion());
            catalogos.setCantidadDispositivo(request.getCantidadDispositivo());
            catalogos.setEstatus(1);
            catalogos.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
            catalogosAdministracionRepository.save(catalogos);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(Math.toIntExact(catalogos.getIdCatalogo()));
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("mergeCatalogos::Exception::{}",e.getMessage());
        }

        return response;
    }

    public GenericResponse<ResponseFileAdmin> exportTableToExcel(AdministradorCatalogoEnum tableName) throws IOException {
        GenericResponse<ResponseFileAdmin> responseService = new GenericResponse<ResponseFileAdmin>();
        ResponseFileAdmin responseFileAdmin = new ResponseFileAdmin();
        List<?> models;
        String nombre;

        switch (tableName.name()) {
            case "TIPO_EQUIPO":
                models = tiposRepository.findAll();  //OK
                break;
            case "PROTOTIPO":
                models = prototipoRepository.findAll();
                break;
            case "NEGOCIO":
                models = negocioRepository.findAll();  //OK
                break;
            case "EQUIPO":
                models = catalogosAdministracionRepository.findAll();
                break;
            case "FORMATO_NEGOCIO":
                models = formatosNegocioRepository.findAll();

                break;
            default:
                throw new IllegalArgumentException("Unknown table: " + tableName);
        }
        nombre=tableName.name();
        ResponseFileAdmin repsonseExe = utileria.generateExcel(models,nombre);
        responseService.setResult(repsonseExe);

        return responseService;
    }

    public GenericResponse<Page<ComboClass>> getComboList(PageParams pageParams) {
        GenericResponse<Page<ComboClass>> response = new  GenericResponse<>();

        try{
            pageParams.setSort("ID_COMBO");
            pageParams.setSortDir("DESC");
            Pageable page = utileria.getPage(pageParams);

            Page<ComboDevicesCountProjection> comboDevicesCountMaestro = comboRepository.findAllCombosInAdmin(page);

            List<Integer> comboIdList = comboDevicesCountMaestro.stream().map(x -> x.getIdCombo()).collect(Collectors.toList());
            Map<Integer, List<ComboFormatoNegocioProjection>> mapComboFormatoNegocio = comboRepository.findAllFormatoNegocioByComboList(comboIdList).stream().collect(Collectors.groupingBy(ComboFormatoNegocioProjection::getIdCombo));

            List<ComboClass> result = new ArrayList<>();

            for (ComboDevicesCountProjection entity : comboDevicesCountMaestro) {
                List<ComboFormatoNegocioProjection> comboFormatoNegocioList = mapComboFormatoNegocio.get(entity.getIdCombo());

                List<ComboNegocioClass> comboFormatoNegocioResult = null;
                if(comboFormatoNegocioList != null && !comboFormatoNegocioList.isEmpty()){
                    comboFormatoNegocioResult = comboFormatoNegocioList
                                                                .stream()
                                                                .map(x -> ComboNegocioClass
                                                                            .builder()
                                                                                .idformatoNegocio(x.getIdFormatoNegocio())
                                                                                .descFormato(x.getDescFormato())
                                                                                .estatus(x.getEstatus())
                                                                            .build())
                                                                .collect(Collectors.toList());
                }

                ComboClass comboResult = ComboClass
                                            .builder()
                                                .idCombo(entity.getIdCombo())
                                                .nombreCombo(entity.getNombreCombo())
                                                .estatus(entity.getEstatusCombo())
                                                .cantidad(entity.getTotalEquipos())
                                                .comboNegocioClassList(comboFormatoNegocioResult)
                                            .build();

                result.add(comboResult);
            }

            Page<ComboClass> pageResult = new PageImpl<>(result, comboDevicesCountMaestro.getPageable(), comboDevicesCountMaestro.getTotalElements());

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(pageResult);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }

        return  response;
    }

    public GenericResponse<Page<DevicesByComboProjection>> getComboEquipoList(PageParams pageParams) {
        GenericResponse<Page<DevicesByComboProjection>> response = new  GenericResponse<>();
        try{
            if(pageParams.getIdCombo()==null){
                throw  new Exception(" Id combo es ibligatorio");

            }
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"id_Catalogo");
            Pageable page = utileria.getPage(pageParams);

            Page<DevicesByComboProjection> responseBd = comboEquipoRepository.findBySecondaryAll(pageParams.getIdCombo(),page);
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);

        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }

        return  response;

    }

    public GenericResponse<Integer> mergeCombo(ComboRequest request) {
        GenericResponse<Integer> response = new GenericResponse<>();
        ComboModel responseBd=null;
        List<ComboNegocioModel> listaFormatoNegocioBd = null;
        try {
            if(request.getIdFormatoNegocio()==null){
                throw new Exception("los ids de Formato negocio son oblgatorios");
            }
            if (request.getIdCombo()!=null){
                responseBd = comboRepository.findByIdCombo(request.getIdCombo());
                if(responseBd ==null){
                    throw new Exception("no existe el id a actualizar");
                }
            }else{
                responseBd = new ComboModel();
            }
            ComboModel comboBd = comboRepository.findByNombreCombo(request.getNombreCombo());
            if(comboBd!=null){
                if(request.getIdCombo()!=comboBd.getIdCombo()) {
                    throw new Exception("no se puede  , el nombre ya existe" + request.getNombreCombo());
                }
            }

            List<Long> listaFormato = utileria.ConvertirStringAlist(request.getIdFormatoNegocio());
            for (Long elt : listaFormato) {
                FormatoNegocioModel responseBdFormato = formatosNegocioRepository.findByIdFormato(Math.toIntExact(elt));
            if(responseBdFormato==null){
                    throw new BusinessException("no existe formato de negocio "+elt);
                }
            }

            responseBd.setEstatus(1);
            responseBd.setNombreCombo(request.getNombreCombo());
            ComboModel comboModelBd = comboRepository.save(responseBd);
            comboRepository.flush();

            Set<Long> setDeIds = new HashSet<>(listaFormato);
            Set<Long> idsExistentes = new HashSet<>();

            listaFormatoNegocioBd = comboNegocioRepository.findAllByIdCombo(request.getIdCombo());
            if (listaFormatoNegocioBd!=null){
                for (ComboNegocioModel combo : listaFormatoNegocioBd) {
                    idsExistentes.add(Long.valueOf(combo.getIdformatoNegocio()));  // Asegúrate de que este sea el ID que deseas comparar
                }
                listaFormatoNegocioBd.forEach(combo -> {
                    Long idCombo = Long.valueOf(combo.getIdformatoNegocio());
                    if (!setDeIds.contains(idCombo)) {
                        log.info("se descativa el id formato:{} " + idCombo);
                        combo.setEstatus(0);
                    }else{
                        combo.setEstatus(1);
                    }
                    comboNegocioRepository.save(combo);
                });
            }

            setDeIds.stream()
                    .filter(id -> !idsExistentes.contains(id))
                    .forEach(id -> {
                        ComboNegocioModel comboNegocioBd = new ComboNegocioModel();
                        Integer idcombo = comboModelBd.getIdCombo();
                        comboNegocioBd.setIdCombo(idcombo);
                        comboNegocioBd.setIdformatoNegocio(Math.toIntExact(id));
                        comboNegocioBd.setEstatus(1);
                        comboNegocioRepository.save(comboNegocioBd);  // Guardar o actualizar el combo
                    });

            List<ComboEquipoModel> catalogosExistentes = new ArrayList<>();
            List<Integer>idCatalogoList= new ArrayList<>();

            for (Equipos cat : request.getEquipos()) {
                ScCatalogosAdministracionModel catalogoBd = catalogosAdministracionRepository.findByIdCatalogo(Long.valueOf(cat.getIdCatalogo()));
                if (catalogoBd == null) {
                    throw new BusinessException("el  equipo no existe "+cat.getIdCatalogo());
                }
                idCatalogoList.add(cat.getIdCatalogo());
            }

            if(request.getIdCombo()!=null){
                catalogosExistentes = comboEquipoRepository.findAllByIdCombo(comboModelBd.getIdCombo());
                for (ComboEquipoModel catalogo : catalogosExistentes) {
                    if (!idCatalogoList.contains(catalogo.getIdEquipo())) {
                        // Si no está en la lista, eliminarlo
                        comboEquipoRepository.delete(catalogo);
                    }
                }
            }

            for (Integer idCatalogo : idCatalogoList) {
                if (!catalogosExistentes.stream()
                        .map(ComboEquipoModel::getIdEquipo)
                        .collect(Collectors.toList())
                        .contains(idCatalogo)) {
                    // Si no existe, lo insertamos
                    ComboEquipoModel nuevoEquipo = new ComboEquipoModel();
                    nuevoEquipo.setIdCombo(comboModelBd.getIdCombo());
                    nuevoEquipo.setIdEquipo(idCatalogo);
                    comboEquipoRepository.save(nuevoEquipo);
                }
            }
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(comboModelBd.getIdCombo());

        }catch (Exception e){
            log.error("mensaje:{}",e.getMessage());
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }
        return  response;
    }

    public GenericResponse<Boolean> mergeComboEquipo(ComboEquipoRequest request) {
        GenericResponse<Boolean> response = new  GenericResponse<Boolean>();
        ComboEquipoModel comboBdEquipo;
        try {
            if(request.getIdComboEquipo()!=null){
                comboBdEquipo = comboEquipoRepository.findByIdComboEquipo(request.getIdComboEquipo());
                if(comboBdEquipo ==null){
                    throw new Exception("no existe el id a actualizar");
                }
            }else{
                comboBdEquipo = new ComboEquipoModel();
            }

            if (request.getIdEquipo()==null){
                throw new Exception("idEquipo es obligatorio");
            }

            ScCatalogosAdministracionModel equipoBd = catalogosAdministracionRepository.getById(Long.valueOf(request.getIdEquipo()));

            if (equipoBd==null){
                throw new Exception("el equipo no existe ");
            }

            ComboModel combo = comboRepository.findByIdCombo(request.getIdCombo());
            if(combo==null){
                throw new Exception("no existe la combinacion proporcionada");
            }


            comboBdEquipo.setIdCombo(request.getIdCombo());
            comboBdEquipo.setIdEquipo(request.getIdEquipo());
            comboEquipoRepository.save(comboBdEquipo);
            comboEquipoRepository.flush();

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }
        return response;
    }

    public GenericResponse<Boolean> desactivacionCombo(Integer idCombo) {
        GenericResponse<Boolean> response = new GenericResponse<Boolean>();
        try{
            ComboModel comboBd = comboRepository.findByIdCombo(idCombo);
            if (comboBd==null){
                throw new BusinessException("no existe id para desactivar");
            }
            comboBd.setEstatus(desactivadoEstatus);
            comboRepository.save(comboBd);
            comboRepository.flush();

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);

        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }

        return response;
    }

    public GenericResponse<Boolean> estatusCombo(Integer idCombo) {
        GenericResponse<Boolean> response = new GenericResponse<Boolean>();
        try{
            ComboModel comboBd = comboRepository.findByIdCombo(idCombo);
            if (comboBd==null){
                throw new BusinessException("no existe id para desactivar");
            }

            Integer status = comboBd.getEstatus().equals(1) ? 0 : 1;
            comboBd.setEstatus(status);
            comboRepository.save(comboBd);
            comboRepository.flush();

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(true);

        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }

        return response;
    }

    public GenericResponse<Page<ComboMaestroEquipoDetalle>> getComboDetalleEquipoList(PageParams pageParams) {
        GenericResponse<Page<ComboMaestroEquipoDetalle>> response = new GenericResponse();
        try{
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"ID_COMBO");
            pageParams.setSortDir("ASC");
            Pageable page = utileria.getPage(pageParams);

            Page<ComboMaestro> comboMaestroPagina = comboRepository.findAllActiveCombosAndCountDevicesByCriteria(pageParams.getIdPrototipo(), pageParams.getCombo(), page);

            List<Integer> idComboInPage = comboMaestroPagina.stream().map(x -> x.getIdCombo()).collect(Collectors.toList());

            List<ComboMaestroEquipoDetalle> resultComboEquipoDetalleList = new ArrayList<>();

            List<DevicesByComboProjection> devicesByComboList = comboRepository.findAllActiveDevicesByIdComboListAndIdPrototipo(idComboInPage, pageParams.getIdPrototipo());
            Map<Integer, List<DevicesByComboProjection>> devicesByComboMap = devicesByComboList.stream().collect(Collectors.groupingBy(DevicesByComboProjection::getIdCombo));

            for (ComboMaestro comboMaestro : comboMaestroPagina) {
                ComboMaestroEquipoDetalle comboMaestroEquipoDetalle = new ComboMaestroEquipoDetalle();
                comboMaestroEquipoDetalle.setIdCombo(comboMaestro.getIdCombo());
                comboMaestroEquipoDetalle.setNombreCombo(comboMaestro.getNombreCombo());

                List<DevicesByComboProjection> devicesInComboList = devicesByComboMap.get(comboMaestro.getIdCombo());

                comboMaestroEquipoDetalle.setTotalEquipos(devicesInComboList.size());
                comboMaestroEquipoDetalle.setResponsable(devicesByComboList
                                                            .stream()
                                                            .filter(y -> y.getResponsableIT() != null
                                                                            && !y.getResponsableIT().isEmpty()
                                                                                && y.getIdCombo().equals(comboMaestro.getIdCombo()))
                                                            .map(x -> x.getResponsableIT().trim())
                                                            .distinct()
                                                            .collect(Collectors.joining(",")));

                comboMaestroEquipoDetalle.setEquipoDetalle(devicesInComboList
                                                                .stream()
                                                                .map(x -> EquipoResponse
                                                                            .builder()
                                                                                .idCatalogo(x.getIdCatalogo())
                                                                                .idPrototipo(pageParams.getIdPrototipo())
                                                                                .equipo(x.getEquipo())
                                                                                .ubicacion(x.getUbicacion())
                                                                                .imagenConfiguracion(x.getImagenConfiguracion())
                                                                                .modeloNumeroParte(x.getModeloNumeroParte())
                                                                                .proveedor(x.getProveedor())
                                                                                .tipo(x.getTipo())
                                                                                .responsableIt(x.getResponsableIT())
                                                                                .cantidadDispositivo(x.getCantidadDispositivo())
                                                                                .idTipo(x.getIdTipo())
                                                                                .descripcion(x.getDescripcion())
                                                                                .opcion(x.getOpcion())
                                                                            .build())
                                                                .collect(Collectors.toList()));

                resultComboEquipoDetalleList.add(comboMaestroEquipoDetalle);
            }

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(new PageImpl<>(resultComboEquipoDetalleList, comboMaestroPagina.getPageable(), comboMaestroPagina.getTotalElements()));
        }catch (Exception e){
            e.printStackTrace();
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }
        return response;
    }
}



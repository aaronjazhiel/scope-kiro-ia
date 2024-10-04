package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.AdministradorCatalogoEnum;
import com.walmart.mx.isd.scope.core.dto.Catalog;
import com.walmart.mx.isd.scope.core.dto.CatalogoRequest;
import com.walmart.mx.isd.scope.core.dto.ComboEquipoRequest;
import com.walmart.mx.isd.scope.core.dto.ComboRequest;
import com.walmart.mx.isd.scope.core.dto.Equipos;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.ComboCabecera;
import com.walmart.mx.isd.scope.core.model.ComboClass;
import com.walmart.mx.isd.scope.core.model.ComboEquipoDetalleClass;
import com.walmart.mx.isd.scope.core.model.ComboEquipoModel;
import com.walmart.mx.isd.scope.core.model.ComboEquipoProjection;
import com.walmart.mx.isd.scope.core.model.ComboModel;
import com.walmart.mx.isd.scope.core.model.ComboNegocioClass;
import com.walmart.mx.isd.scope.core.model.ComboNegocioModel;
import com.walmart.mx.isd.scope.core.model.EquipoDetalle;
import com.walmart.mx.isd.scope.core.model.FormatoNegocioModel;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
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
import com.walmart.mx.isd.scope.core.response.CatalogResponse;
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
    public GenericResponse<Page<CatalogResponse>> getCatalogosList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();

        try{
            Page<ScCatalogosAdministracionModel> responseBd= null;
            PageImpl<CatalogResponse> valor=null;
            List<CatalogResponse> productosModificados=null;
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idCatalogo");
            Pageable page = utileria.getPage(pageParams);

/*
            if(pageParams.getDescPrototipo()!=null&&!pageParams.getDescPrototipo().isEmpty()&&pageParams.getTipo()!=null){

            }else if (pageParams.getDescPrototipo()!=null&&!pageParams.getDescPrototipo().isEmpty()){
                responseBd = catalogosAdministracionRepository.findBySecondaryEntityAttribute(pageParams.getDescPrototipo(),desactivadoEstatus, page);
            }else if(pageParams.getTipo()!=null) {
                responseBd = catalogosAdministracionRepository.findBySecondaryTipo(pageParams.getTipo(), desactivadoEstatus,page);
            }else if  (pageParams.getDescCatalogo()!=null&&!pageParams.getDescCatalogo().isEmpty()){
                responseBd = catalogosAdministracionRepository.findByDescCatalog(pageParams.getDescCatalogo(),desactivadoEstatus, page);
            }else{
                responseBd = catalogosAdministracionRepository.findAllByEstatusNot(desactivadoEstatus, page);
            }

 */

            responseBd = catalogosAdministracionRepository.findBySecondaryAll(pageParams.getDescPrototipo(),pageParams.getTipo(), desactivadoEstatus,pageParams.getDescCatalogo(),page);

            productosModificados = responseBd.getContent().stream()
                    .map(elt -> {
                        CatalogResponse catalogResponse = new CatalogResponse();
                        catalogResponse.setIdCatalogo(elt.getIdCatalogo());
                        catalogResponse.setIdPrototipo(elt.getIdPrototipo());
                        catalogResponse.setEquipo(elt.getEquipo());
                        catalogResponse.setTipo(elt.getTipo());
                        catalogResponse.setUbicacion(elt.getUbicacion());
                        catalogResponse.setImagenConfiguracion(elt.getImagenConfiguracion());
                        catalogResponse.setOpcion(elt.getOpcion());
                        catalogResponse.setUltimaModificacion(elt.getUltimaModificacion());
                        catalogResponse.setResponsableIt(elt.getResponsableIt());
                        catalogResponse.setProveedor(elt.getProveedor());
                        catalogResponse.setDescripcion(elt.getDescripcion());
                        catalogResponse.setCantidadDispositivo(elt.getCantidadDispositivo());
                        catalogResponse.setUltimaModificacion(elt.getUltimaModificacion());
                        catalogResponse.setProveedor(elt.getProveedor());
                        catalogResponse.setIdTipo(elt.getIdTipo());
                        catalogResponse.setEstatus(elt.getEstatus());
                        catalogResponse.setModeloNumeroParte(elt.getModeloNumeroParte());
                        catalogResponse.setDescPrototipo(elt.getPrototipoModelo().getDescPrototipo());
                        return catalogResponse;

                    })
                    .collect(Collectors.toList());
            valor = new PageImpl<>(productosModificados, page, responseBd.getTotalElements());

            response.setCode(0);
            response.setMessage("OK");
            response.setResult( valor );
        }catch (Exception exc){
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
            utileria.getCatFormato();
            List<Integer> valorEstatus = new ArrayList<>();

            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idCombo");
            Pageable page = utileria.getPage(pageParams);
            if (pageParams.getEstatus() !=null){
                valorEstatus.add(pageParams.getEstatus());
            }else{
                valorEstatus.add(1);
                valorEstatus.add(0);
            }

            Page<ComboModel> responseBd = comboRepository.findAllByEstatusIn(valorEstatus, page);

            List<ComboClass> dtoList = new ArrayList<>();

            for (ComboModel entity : responseBd.getContent()) {
                List<ComboNegocioClass> listNegocio = new ArrayList<>();
                entity.getComboNegocioModel().forEach(eltne->{
                    ComboNegocioClass comboNegocioClass=new ComboNegocioClass();
                    comboNegocioClass.setEstatus(eltne.getEstatus());
                    comboNegocioClass.setIdformatoNegocio(eltne.getIdformatoNegocio());
                    comboNegocioClass.setDescFormato(utileria.recoveryFormatos(String.valueOf(eltne.getIdformatoNegocio())));
                    listNegocio.add(comboNegocioClass);
                });
                Integer cantidad= comboRepository.findCount(entity.getIdCombo(),valorEstatus);
                ComboClass comboClass = new ComboClass(
                        entity.getIdCombo(), entity.getNombreCombo(), entity.getEstatus(),cantidad , listNegocio);
                dtoList.add(comboClass);
            }
            Page<ComboClass> pageResult = new PageImpl<>(dtoList, responseBd.getPageable(), responseBd.getTotalElements());

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(pageResult);

        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }

        return  response;
    }

    public GenericResponse<Page<ComboEquipoProjection>> getComboEquipoList(PageParams pageParams) {
        GenericResponse<Page<ComboEquipoProjection>> response = new  GenericResponse<Page<ComboEquipoProjection>>();
        try{
            if(pageParams.getIdCombo()==null){
                throw  new Exception(" Id combo es ibligatorio");

            }
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"id_Catalogo");
            Pageable page = utileria.getPage(pageParams);

            Page<ComboEquipoProjection> responseBd = comboEquipoRepository.findBySecondaryAll(pageParams.getIdCombo(),page);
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

    public GenericResponse<Page<ComboEquipoDetalleClass>> getComboDetalleEquipoList(PageParams pageParams) {
        GenericResponse<Page<ComboEquipoDetalleClass>> response = new GenericResponse();
        try{
            pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idCombo");
            Pageable page = utileria.getPage(pageParams);
            List<Integer> valorEstatus = new ArrayList<>();

            if (pageParams.getEstatus() !=null){
                valorEstatus.add(pageParams.getEstatus());
            }else{
                valorEstatus.add(1);
                valorEstatus.add(0);
            }


            String responsable="N/A";
            Page<ComboModel> responseBd = comboRepository.findAllByEstatusInCombo(valorEstatus, page,pageParams.getCombo());

            List<ComboEquipoDetalleClass> dtoList = new ArrayList<>();

            for (ComboModel entity : responseBd.getContent()) {
                List<CatalogResponse> equipoDetalleList = new ArrayList<>();
                List<ComboEquipoProjection> responseDeta = new ArrayList<>();
                ComboCabecera cabecera;

                cabecera   = comboRepository.findProjeccionCabeceraPrototipo(entity.getIdCombo(),pageParams.getIdPrototipo(), valorEstatus,pageParams.getCombo());
                Integer cantidad =0;
                if (cabecera !=null){
                    responsable=utileria.getDistinctValues(cabecera.getResponsable());
                    List<String> respon = Arrays.stream(responsable.split(","))
                            .map(String::trim)  // Eliminar los espacios en blanco de cada elemento
                            .collect(Collectors.toList());  // Convertir a una lista
                    responseDeta = comboRepository.findBySecondaryAllByIdProtipo(entity.getIdCombo(),pageParams.getIdPrototipo(),valorEstatus,respon);
                    responseDeta.forEach(eltDetall->{

                        Long cantidadDispo;
                        if (eltDetall.getCantidadDispositivo()==null){
                             cantidadDispo = Long.valueOf(0);
                        }else{
                            cantidadDispo= Long.valueOf(eltDetall.getCantidadDispositivo());
                        }



                        CatalogResponse equipoDetalle=new CatalogResponse();
                        equipoDetalle.setIdCatalogo(Long.valueOf(eltDetall.getIdCatalogo()));
                        equipoDetalle.setDescPrototipo(equipoDetalle.descPrototipo);
                        equipoDetalle.setEquipo(eltDetall.getEquipo());
                        equipoDetalle.setTipo(eltDetall.getTipo());
                        equipoDetalle.setUbicacion(eltDetall.getUbicacion());
                        equipoDetalle.setImagenConfiguracion(eltDetall.getImagenConfiguracion());
                        equipoDetalle.setOpcion(eltDetall.getTipo());
                        equipoDetalle.setModeloNumeroParte(eltDetall.getModeloNumeroParte());
                        equipoDetalle.setProveedor(eltDetall.getProveedor());
                        equipoDetalle.setDescripcion(eltDetall.getDescripcion());
                        equipoDetalle.setCantidadDispositivo(cantidadDispo);
                        equipoDetalle.setIdTipo(Long.valueOf(eltDetall.getIdTipo()));
                        equipoDetalle.setEstatus(eltDetall.getEstatus());
                        equipoDetalle.setDescPrototipo(eltDetall.getDescPrototipo());
                        equipoDetalle.setIdPrototipo(Long.valueOf(eltDetall.getIdPrototipo()));
                        equipoDetalle.setResponsableIt(eltDetall.getResponsableIT());

                        equipoDetalleList.add(equipoDetalle);

                    });
                    log.info("equipoDetalleList:{}",equipoDetalleList);
                    cantidad= cabecera.getCantidad();
                    responsable=utileria.getDistinctValues(cabecera.getResponsable());

                }


                ComboEquipoDetalleClass comboEquipoDetalleClass = new ComboEquipoDetalleClass(
                        entity.getIdCombo(), entity.getNombreCombo(),responsable,cantidad, equipoDetalleList );
                dtoList.add(comboEquipoDetalleClass);

                log.info("dtoList:{}",dtoList);
            }
            Page<ComboEquipoDetalleClass> pageResult = new PageImpl<>(dtoList, responseBd.getPageable(), responseBd.getTotalElements());

            response.setCode(0);
            response.setMessage("ok");
            response.setResult(pageResult);


        }catch (Exception e){
            e.printStackTrace();
            response.setCode(-1);
            response.setMessage(e.getMessage());
        }
        return response;
    }
}



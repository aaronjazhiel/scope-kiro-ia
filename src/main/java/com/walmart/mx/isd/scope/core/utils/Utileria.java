package com.walmart.mx.isd.scope.core.utils;

import com.walmart.mx.isd.scope.core.dto.CatalogType;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.repositories.EstatusRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class Utileria {
    @Autowired
    EstatusRepository estatusRepository;
    private Map<CatalogType, Map<String, String>> mapCatalog = new HashMap<>();

    public void getEstadoLayous(){
        List<EstatusModel> responseCatMessage = estatusRepository.findAll();
        if (responseCatMessage != null && !responseCatMessage.isEmpty()){

            mapCatalog.put(CatalogType.LAYOUTS, responseCatMessage.stream().collect(Collectors.toMap(x -> x.getIdEstatus().toString(), x -> x.getDescEstatus())));
        }else{
            log.warn("CATALOGO VACIO: [{}]", CatalogType.LAYOUTS);
        }

    }
    public String recoveryCatalogs(String clave)  {
        String valor =null;
        try {
            valor =this.recoveryCatalogs(CatalogType.LAYOUTS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }


    public String recoveryCatalogs(CatalogType catalogType, String clave) throws Exception {
        Map<String, String> mapCatalogData = (Map)this.mapCatalog.get(catalogType);
        if (mapCatalogData == null) {

            if (mapCatalogData == null) {
                throw new Exception("Catalogo Mensaje No Encontrado: " + catalogType);
            }
        }
        String valor = (String)mapCatalogData.get(clave);
        if (valor == null) {
            if (valor == null) {
                throw new Exception("Clave de Mensaje No Encontrada: " + catalogType);
            }
        }

        return valor;
    }

    public static boolean isGreaterThanZero(Long i){
        return i != null && i >= 0;
    }
    public static boolean isNotBlankString(String string) {
        return string != null && !string.isEmpty();
    }

}

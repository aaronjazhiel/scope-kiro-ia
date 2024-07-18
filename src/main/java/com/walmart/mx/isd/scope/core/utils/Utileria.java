package com.walmart.mx.isd.scope.core.utils;

import com.walmart.mx.isd.scope.core.model.GrupoModel;
import com.walmart.mx.isd.scope.core.repositories.GrupoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class Utileria {

    @Autowired
    GrupoRepository grupoRepository;

    Map<String, String> mapa = new HashMap<>();

    public void LoadCatalogoGrupo(){
        if(mapa.isEmpty()){
            log.info("LoadCatalogoGrupo:{} se inicia la carga de catalogo :");
            List<GrupoModel> responseGrupo = grupoRepository.findAll();
            responseGrupo.forEach(elt->{
                if (elt.getClave()!=null &&!elt.getClave().isEmpty()){
                    String[] valores = (elt.getClave().split(","));
                    if (valores.length>1){
                        for (String valor : valores) {
                            mapa.put(valor,elt.getDescGrupo());
                        }
                    }else{
                        mapa.put(elt.getClave(),elt.getDescGrupo());
                    }
                }
            });

        }

    }

    public List<String> getCatGrupo(List<String> groups){
        List<String> grupos = null;
        if (mapa.size()>0){
            grupos = new ArrayList<>();
            for (String str : groups) {
                if (!str.isEmpty()){
                    str.trim();
                    if (mapa.containsKey(str)) {
                        grupos.add(mapa.get(str));
                    }
                }
            }
        }
        grupos = grupos.stream().distinct().collect(Collectors.toList());
        return grupos;
    }

}

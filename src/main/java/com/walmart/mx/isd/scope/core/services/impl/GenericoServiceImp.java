package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.repositories.TiposRepository;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class GenericoServiceImp implements GenericoService {

    @Autowired
    TiposRepository tiposRepository;

    public List<Tipos> getTipos() {
        List<Tipos> responseBd = tiposRepository.findAll();
        log.info("ResponseBd:{}",responseBd);
        return responseBd ;
    }

}

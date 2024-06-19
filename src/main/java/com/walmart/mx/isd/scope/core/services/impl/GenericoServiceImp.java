package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.repositories.TiposRepository;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class GenericoServiceImp implements GenericoService {

    @Autowired
    TiposRepository tiposRepository;

    public List<Tipos> getTipos() {
        List<Tipos> responseBd = tiposRepository.findAll();
        return responseBd ;
    }

}

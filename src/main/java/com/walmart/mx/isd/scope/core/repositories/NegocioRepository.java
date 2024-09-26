package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.NegocioModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NegocioRepository extends JpaRepository<NegocioModel, Integer>{
    Page findAllByEstatusNot(Integer estatus, Pageable pageable);
    NegocioModel findByIdNegocio(Integer id);

    Page<NegocioModel> findAllByDescNegocioAndEstatusNot(String nombreNegocio,Integer estatus,Pageable page);
}
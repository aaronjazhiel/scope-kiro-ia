package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.Tipos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiposRepository extends JpaRepository<Tipos, Long>{
    Tipos findById(Integer id);
    Page findAllByEstatus(Integer estatus , Pageable pageable);
    //Tipos findBynombre
}

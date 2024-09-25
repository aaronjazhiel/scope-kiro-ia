package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.Tipos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface TiposRepository extends JpaRepository<Tipos, Long>{
    Tipos findById(Integer id);
    Page findAllByEstatusNot(Integer estatus , Pageable pageable);
    Tipos findByNombre(String nombre);


}

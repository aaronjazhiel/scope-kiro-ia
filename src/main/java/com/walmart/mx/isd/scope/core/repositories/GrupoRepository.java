package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.GrupoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrupoRepository extends JpaRepository<GrupoModel, Long>{
}
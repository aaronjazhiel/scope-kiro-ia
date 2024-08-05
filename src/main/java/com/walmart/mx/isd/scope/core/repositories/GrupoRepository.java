package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.GrupoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrupoRepository extends JpaRepository<GrupoModel, Long>{
    List<GrupoModel> findByDescGrupoIn(List<String> nombres);
}
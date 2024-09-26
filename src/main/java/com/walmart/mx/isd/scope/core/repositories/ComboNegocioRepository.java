package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboNegocioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComboNegocioRepository extends JpaRepository<ComboNegocioModel, Long>{
    List<ComboNegocioModel> findAllByIdCombo(Integer idCombo);
}
package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboEquipoModel;
import com.walmart.mx.isd.scope.core.model.ComboModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComboEquipoRepository extends JpaRepository<ComboEquipoModel, Long>{
    ComboEquipoModel findByIdComboEquipo(Integer Id);

}

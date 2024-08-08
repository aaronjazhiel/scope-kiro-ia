package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.walmart.mx.isd.scope.core.model.EstatusModel;
// clase encargada de interactuar con la tabla Estatus de nuestra base de datos
@Repository
public interface EstatusRepository extends JpaRepository<EstatusModel, Integer>{
//Peticion que trae el estatus	
	@Transactional(readOnly = true)
	EstatusModel findByDescEstatus(String descEstatus);
	
// query que trae una lista de layouts con base en su estatus	
	@Transactional(readOnly = true)
	@Query(value = "SELECT * FROM SC_ESTATUS WHERE ID_ESTATUS IN (?1)", nativeQuery = true)
	List<EstatusModel> findByIdEstatusAprobadores(List<Long> idEstatus);
//peticion que trae una lista de estatus por medio de su id	
	@Transactional(readOnly = true)
	@Query(value = "SELECT DESC_ESTATUS FROM SC_ESTATUS WHERE ID_ESTATUS IN (?1)", nativeQuery = true)
	List<String> findByIdEstadoForOrder(List<Long> idEstatus);
}

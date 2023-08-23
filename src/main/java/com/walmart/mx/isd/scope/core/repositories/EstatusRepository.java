package com.walmart.mx.isd.scope.core.repositories;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.walmart.mx.isd.scope.core.model.EstatusModel;

@Repository
public interface EstatusRepository extends JpaRepository<EstatusModel, Long>{
	
	@Transactional(readOnly = true)
	EstatusModel findByDescEstatus(String descEstatus);
	
	
	@Transactional(readOnly = true)
	@Query(value = "SELECT * FROM SC_ESTATUS WHERE ID_ESTATUS IN (?1)", nativeQuery = true)
	List<EstatusModel> findByIdEstatusAprobadores(List<Long> idEstatus);
	
	@Transactional(readOnly = true)
	@Query(value = "SELECT DESC_ESTATUS FROM SC_ESTATUS WHERE ID_ESTATUS IN (?1)", nativeQuery = true)
	List<String> findByIdEstadoForOrder(List<Long> idEstatus);
}

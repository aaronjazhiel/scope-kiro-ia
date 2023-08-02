package com.walmart.mx.isd.scope.core.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.walmart.mx.isd.scope.core.model.EstatusModel;

@Repository
public interface EstatusRepository extends JpaRepository<EstatusModel, Long>{
	
	@Transactional(readOnly = true)
	EstatusModel findByDescEstatus(String descEstatus);

}

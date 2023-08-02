package com.walmart.mx.isd.scope.core.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.EstatusModel;

@Repository
public interface EstatusRepository extends JpaRepository<EstatusModel, Long>{
	
	public Optional<EstatusModel> findById(Long idEstatus);

}

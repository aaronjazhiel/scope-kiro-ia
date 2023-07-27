package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;

@Repository
public interface CatalogosRepository extends JpaRepository<ScCatalogosModel, Long>{
	
	public List<ScCatalogosModel> findByIdPrototipo(Long idPrototipo);

}

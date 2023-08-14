package com.walmart.mx.isd.scope.core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;

@Repository
public interface HistorialComentarioRepository extends JpaRepository<ScHistorialComentario, Long>{
	
	

}

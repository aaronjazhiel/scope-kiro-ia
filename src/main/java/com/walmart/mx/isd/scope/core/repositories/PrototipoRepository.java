package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;



@Repository
public interface PrototipoRepository extends JpaRepository<PrototipoModelo, Long> {
	List<PrototipoModelo> findByIdFormato(long idFormato);
}
package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;

@Repository
public interface JpaLayoutRepository extends JpaRepository<LayoutsModel, Integer> {
	

}

package com.walmart.mx.isd.scope.core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;

@Repository
public interface OrdersLayoutsCatalogsRepository extends JpaRepository<OrdersLayoutsCatalogsModel, Long>{

}

package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
// clase encargada de interactuar con la tabla ordersLayoutsCatalogos de nuestra base de datos
@Repository
public interface OrdersLayoutsCatalogsRepository extends JpaRepository<OrdersLayoutsCatalogsModel, Long>{
	
// peticion que trae una lista de layouts con base en su id	
	List<OrdersLayoutsCatalogsModel> findByIdLayouts(Long idLayouts);

}

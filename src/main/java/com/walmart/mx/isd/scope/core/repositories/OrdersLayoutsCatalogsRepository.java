package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import org.springframework.transaction.annotation.Transactional;

// clase encargada de interactuar con la tabla ordersLayoutsCatalogos de nuestra base de datos
@Repository
public interface OrdersLayoutsCatalogsRepository extends JpaRepository<OrdersLayoutsCatalogsModel, Long>{
	
// peticion que trae una lista de layouts con base en su id	
	List<OrdersLayoutsCatalogsModel> findByIdLayouts(Long idLayouts);

	@Modifying
	@Query(value = "UPDATE SC_ORDERS_LAYOUTS_CATALOGS SET ID_ESTATUS = :idEstatus WHERE ID_LAYOUTS = :idLayout", nativeQuery = true)
	Integer updateEstatusByIdLayout(Integer idLayout, Integer idEstatus);

	OrdersLayoutsCatalogsModel findByIdLayoutsAndIdCatalogo(Long idLayouts,Long idCatalogo);

	@Transactional
	@Modifying
	@Query(value = "UPDATE SC_ORDERS_LAYOUTS_CATALOGS SET ESTATUS = :idEstatus ,CANTIDAD_DISPOSITIVOS=0  WHERE ID_LAYOUTS = :idLayout", nativeQuery = true)
	void updateDesactivacionByIdLayout(Long idLayout, Integer idEstatus);


	List<OrdersLayoutsCatalogsModel> findByIdLayoutsAndIdOrderCombo(Long idLayouts,Integer idOrderCombo);

}
package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import org.springframework.transaction.annotation.Transactional;

// clase encargada de interactuar con la tabla ordersLayoutsCatalogos de nuestra base de datos
@Repository
public interface OrdersLayoutsCatalogsRepository extends JpaRepository<OrdersLayoutsCatalogsModel, Long>{

	String DEVICES_FROM_COMBO_ASSIGNED_TO_SCOPE_CLAUSE = "select SOLC.ID_ORDER_COMBO idOrderCombo, SOLC.ID_CATALOGO idCatalogo ,sc.ID_PROTOTIPO idPrototipo, " +
			"       sc.EQUIPO, st.NOMBRE tipo, sc.ubicacion ubicacion, sc.imagen_configuracion imagenConfiguracion, sc.RESPONSABLE_TI responsableIt, " +
			"       sc.MODELO_NUMERO_PARTE modeloNumeroParte, SOLC.CANTIDAD_DISPOSITIVOS cantidadDispositivo " +
			"from SC_ORDERS_LAYOUTS_CATALOGS SOLC " +
			"    inner join SC_CATALOGOS SC on SC.ID_CATALOGO = SOLC.ID_CATALOGO " +
			"    inner join SC_TIPOS ST on ST.ID_TIPO = SC.ID_TIPO " +
			"where SOLC.ESTATUS = 0 and ID_LAYOUTS = :idLayout and ID_ORDER_COMBO in :idOrderComboList";
	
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

	@Query(value = DEVICES_FROM_COMBO_ASSIGNED_TO_SCOPE_CLAUSE, countQuery = "SELECT COUNT(x.idOrderCombo) FROM ("+DEVICES_FROM_COMBO_ASSIGNED_TO_SCOPE_CLAUSE+") x", nativeQuery = true)
	List<DevicesByComboInScope> findAllDevicesFromComboAssignedToScope(@Param("idLayout") Integer idLayout, @Param("idOrderComboList") List<Integer> idOrderComboList);

	List<OrdersLayoutsCatalogsModel>findAllByIdOrderComboIn(List<Integer> ids);

}
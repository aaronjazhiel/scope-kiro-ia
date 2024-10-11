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


	@Query(value = "select ol.ID_ORDER_COMBO idOrderCombo,ol.ID_ORDER idOrder ,ol.ID_LAYOUTS idLayouts ,ol.ID_CATALOGO idCatalogo ,sc.ID_PROTOTIPO idPrototipo ,sc.tipo tipo ,sc.EQUIPO equipo ,st.NOMBRE nombre ,sc.ubicacion ubicacion ," +
			" sc.imagen_configuracion imagenConfiguracion ,sc.RESPONSABLE_TI responsable ,sc.MODELO_NUMERO_PARTE numeroModelo ," +
			"ol.CANTIDAD_DISPOSITIVOS cantidad ,sc.ESTATUS estatus from SC_ORDERS_LAYOUTS_CATALOGS ol " +
			" inner join SC_CATALOGOS SC on SC.ID_CATALOGO = ol.ID_CATALOGO " +
			" inner join SC_TIPOS ST on ST.ID_TIPO = SC.ID_TIPO " +
			"where ol.ESTATUS = 0 and ID_LAYOUTS=:idLayout and ID_ORDER_COMBO = :idOrderCombo and ID_PROTOTIPO=:idPrototipo " +
			"AND sc.RESPONSABLE_TI in (:combo) ", nativeQuery = true)
	List<catalogoLayoutProjeccion> findByIdLayoutsAndIdOrderCombo(@Param("idLayout") Long idLayouts, @Param("idOrderCombo") Long idOrderCombo,@Param("idPrototipo") Long idPrototipo,@Param("combo") List<String> combo);

	List<OrdersLayoutsCatalogsModel>findAllByIdOrderComboIn(List<Integer> ids);

List<OrdersLayoutsCatalogsModel>findAllByIdOrderCombo(Integer id);


}
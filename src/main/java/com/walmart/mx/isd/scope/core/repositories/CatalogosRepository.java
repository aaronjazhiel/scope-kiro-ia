package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;

@Repository
public interface CatalogosRepository extends JpaRepository<ScCatalogosModel, Long>{
	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, sc.TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "sc.CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, '0' ID_ORDER   "
			+ "FROM SC_CATALOGOS sc WHERE sc.ID_PROTOTIPO=?1 ", nativeQuery = true)
	public List<ScCatalogosModel> findByIdPrototipo(Long idPrototipo);
	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, sc.TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER   "
			+ "FROM SC_CATALOGOS sc INNER JOIN "
			+ "SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE solc.ID_LAYOUTS=?1", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogs(Long idLayout);
	
	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, sc.TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER   "
			+ "FROM SC_CATALOGOS sc INNER JOIN "
			+ "SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE sc.TIPO IN ('TELECOMUNICACIONES', 'TELEFONIA') and  solc.ID_LAYOUTS=?1", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogsTelecomunaciones(Long idLayout);	
	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, sc.TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER   "
			+ "FROM SC_CATALOGOS sc INNER JOIN "
			+ "SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE sc.TIPO IN ('UPS') and solc.ID_LAYOUTS=?1", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogsGuiasMecanicas(Long idLayout);
	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, sc.TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER   "
			+ "FROM SC_CATALOGOS sc INNER JOIN "
			+ "SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE sc.TIPO NOT IN ('UPS', 'TELECOMUNICACIONES', 'TELEFONIA') and solc.ID_LAYOUTS=?1", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogsPlataformas(Long idLayout);
}

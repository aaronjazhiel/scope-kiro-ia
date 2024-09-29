package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import com.walmart.mx.isd.scope.core.response.CatalogResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
// clase encargada de interactuar con la tabla catalogos de nuestra base de datos
@Repository
public interface CatalogosRepository extends JpaRepository<ScCatalogosModel, Long>{
	public Page<CatalogResponse> findAllProjectedBy(Pageable pageable);




// query que trae una lista de prototipos de la tabla catalogos
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, T.NOMBRE AS TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "sc.CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, '0' ID_ORDER  ,sc.ESTATUS "
			+ "FROM SC_CATALOGOS sc INNER JOIN SC_TIPOS T ON sc.ID_TIPO = T.ID_TIPO "
			+ "WHERE sc.ID_PROTOTIPO=?1 and sc.ESTATUS NOT IN(0,2)", nativeQuery = true)
	public List<ScCatalogosModel> findByIdPrototipo(Long idPrototipo);
// query que trae una lista de layouts de la tabla catalogos	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, T.NOMBRE AS TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER ,solc.ESTATUS  "
			+ "FROM SC_CATALOGOS sc INNER JOIN SC_TIPOS T ON sc.ID_TIPO = T.ID_TIPO  "
			+ "INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE solc.ID_LAYOUTS=?1 and solc.ESTATUS=0", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogs(Long idLayout);
	
// query que trae una lista de de los layouts aprobados por telecomunicaciones de la tabla catalogos	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, T.NOMBRE AS TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER,solc.ESTATUS   "
			+ "FROM SC_CATALOGOS sc INNER JOIN SC_TIPOS T ON sc.ID_TIPO = T.ID_TIPO "
			+ "INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE sc.TIPO IN ('TELECOMUNICACIONES', 'TELEFONIA') and  solc.ID_LAYOUTS=?1  and solc.ESTATUS=0", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogsTelecomunaciones(Long idLayout);	
// query que trae una lista de de los layouts aprobados por guias mecanicas de la tabla catalogos	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, T.NOMBRE AS TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER  ,  solc.ESTATUS "
			+ "FROM SC_CATALOGOS sc INNER JOIN SC_TIPOS T ON sc.ID_TIPO = T.ID_TIPO "
			+ "INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE sc.TIPO IN ('UPS') and solc.ID_LAYOUTS=?1  and solc.ESTATUS=0 ", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogsGuiasMecanicas(Long idLayout);
// query que trae una lista de de los layouts aprobados por plataformas de la tabla catalogos	
	@Query(value = "SELECT sc.ID_CATALOGO, sc.ID_PROTOTIPO, sc.EQUIPO, T.NOMBRE AS TIPO, sc.UBICACION, sc.IMAGEN_CONFIGURACION, "
			+ "sc.OPCION, sc.MODELO_NUMERO_PARTE, sc.RESPONSABLE_TI, sc.PROVEEDOR, sc.DESCRIPCION, "
			+ "solc.CANTIDAD_DISPOSITIVOS AS CANTIDAD_DISPOSITIVO, sc.ULTIMA_MODIFICACION, solc.ID_ORDER  ,solc.ESTATUS "
			+ "FROM SC_CATALOGOS sc INNER JOIN SC_TIPOS T ON sc.ID_TIPO = T.ID_TIPO "
			+ "INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON sc.ID_CATALOGO = solc.ID_CATALOGO "
			+ "WHERE sc.TIPO NOT IN ('UPS', 'TELECOMUNICACIONES', 'TELEFONIA') and solc.ID_LAYOUTS=?1 and solc.ESTATUS=0", nativeQuery = true)
	public List<ScCatalogosModel> findOrderCatalogsPlataformas(Long idLayout);



	@Query(value = "SELECT NOMBRE FROM SC_TIPOs  WHERE ESTATUS = 1", nativeQuery = true)
	List<String> findNombreAll();
}

package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
// clase encargada de interactuar con la tabla Layout de nuestra base de datos
@Repository
public interface JpaLayoutRepository extends JpaRepository<LayoutsModel, Integer> {

	//query que trae una lista de layouts con base en su id de formato
	@Query(value = "SELECT DISTINCT  sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF,"
			+ "			sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION, sl.COMENTARIOS,"
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN "
			+ "				 'LAYOUT' ELSE 'SCOPE' END AS TIPO_SOLICITUD, "
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN "
			+ "				 sl.ID_ESTATUS  ELSE solc.ID_ESTATUS END AS ID_ESTATUS, '0' DESC_ESTATUS, "
			+ " sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO"
			+ "			FROM SC_LAYOUTS sl "
			+ "			LEFT JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS "
			+ "			INNER JOIN  SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO "
			+ "			INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO "
			+ "			INNER JOIN SC_ESTATUS se ON se.ID_ESTATUS = sl.ID_ESTATUS OR solc.ID_ESTATUS = se.ID_ESTATUS "
			+ "			WHERE sfn.ID_FORMATO = ?1", nativeQuery = true)
	public List<LayoutsModel> fetchLayoutEstatusDataInnerJoin(long idFormato);


	@Query(value = "SELECT DISTINCT  sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF,"
			+ "			sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION, sl.COMENTARIOS,"
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN "
			+ "				 'LAYOUT' ELSE 'SCOPE' END AS TIPO_SOLICITUD, "
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN "
			+ "				 sl.ID_ESTATUS  ELSE solc.ID_ESTATUS END AS ID_ESTATUS, '0' DESC_ESTATUS, "
			+ " sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO "+
			" FROM SC_LAYOUTS sl LEFT JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS " +
			"INNER JOIN  SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO "
			+ "			INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO " +
			"INNER JOIN SC_ESTATUS se ON se.ID_ESTATUS = sl.ID_ESTATUS OR solc.ID_ESTATUS = se.ID_ESTATUS WHERE sfn.ID_FORMATO = :idFormato",
			countQuery = "SELECT COUNT(*) FROM (SELECT DISTINCT sl.ID_LAYOUTS FROM SC_LAYOUTS sl "
					+"    LEFT JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS "
					+"   INNER JOIN SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO"
					+" INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO     "
					+" INNER JOIN SC_ESTATUS se ON se.ID_ESTATUS = sl.ID_ESTATUS OR solc.ID_ESTATUS = se.ID_ESTATUS "
					+"WHERE sfn.ID_FORMATO = :idFormato) AS countQueryAlias",nativeQuery = true)
	public Page<LayoutsModel>fetchLayoutEstatusDataInnerJoinPage(@Param("idFormato") Long idFormato, Pageable pageParams);

	//query que trae el estatus de los layouts, ya sea aprobado, rechazado o en flujo de aprobacion
	@Query(value = "SELECT " +
			"sl.ID_LAYOUTS," +
			" sl.ID_PROTOTIPO," +
			" sl.LAYOUT_CAD," +
			" sl.LAYOUT_PDF,"
			+ "sl.FECHA_CARGA," +
			" sl.ID_ESTATUS," +
			" sl.ULTIMA_MODIFICACION," +
			" sl.COMENTARIOS," +
			"  '0' DESC_ESTATUS, " +
			"'' TIPO_SOLICITUD, "
			+ " sl.FLUJO_APROBACION," +
			" sl.ESTADO_APROBACION," +
			" sl.RECHAZO "
			+ "FROM SC_LAYOUTS sl " + "WHERE sl.ID_LAYOUTS = ?1", nativeQuery = true)
	public LayoutsModel findByIdLayout(long idLayout);


	//	@Query(value = "SELECT DISTINCT  sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF, "
//			+ "	sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION, se.ID_ESTATUS ,se.DESC_ESTATUS, "
//			+ "	'SCOPE' AS TIPO_SOLICITUD , '' COMENTARIOS, "
//			+ " sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO "
//			+ "	FROM SC_LAYOUTS sl "
//			+ "	INNER JOIN  SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS  "
//			+ "	INNER JOIN  SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO  "
//			+ "	INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO  "
//			+ "	INNER JOIN SC_ESTATUS se ON solc.ID_ESTATUS = se.ID_ESTATUS  "
//			+ "	WHERE solc.ID_ESTATUS IN (0,1,2)", nativeQuery = true)
//Query que trae una lista de solicitudes de la tabla layouts	
	@Query(value = "	SELECT DISTINCT  sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF, "
			+ "			sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION, sl.COMENTARIOS, "
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN  "
			+ "				 'LAYOUT' ELSE 'SCOPE' END AS TIPO_SOLICITUD,  "
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN  "
			+ "				 sl.ID_ESTATUS  ELSE solc.ID_ESTATUS END AS ID_ESTATUS, '0' DESC_ESTATUS,  "
			+ "			 sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO "
			+ "			FROM SC_LAYOUTS sl  "
			+ "			LEFT JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS  "
			+ "			INNER JOIN  SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO  "
			+ "			INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO  "
			+ "			INNER JOIN SC_ESTATUS se ON se.ID_ESTATUS = sl.ID_ESTATUS OR solc.ID_ESTATUS = se.ID_ESTATUS ", nativeQuery = true)
	public List<LayoutsModel> getSolicitudesAprobadores();
	//Query que trae la orden de los layouts solicitados por medio de su id
	@Query(value = "SELECT DISTINCT se.DESC_ESTATUS "
			+ " FROM SC_ORDERS_LAYOUTS_CATALOGS solc "
			+ "INNER JOIN SC_LAYOUTS sl ON sl.ID_LAYOUTS = solc.ID_LAYOUTS "
			+ "INNER JOIN SC_ESTATUS se ON se.ID_ESTATUS = solc.ID_ESTATUS "
			+ "WHERE sl.ID_LAYOUTS = ?1", nativeQuery = true)
	public String findEstatusSolicitud(long idLayout);
	//Query que trae una lista de los estatus aprobados de la tabla layout
	@Query(value = "SELECT DISTINCT  sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF , " + //
			"sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION, '' COMENTARIOS, solc.ID_ESTATUS, " + //
			" 'SCOPE'  " + //
			"AS TIPO_SOLICITUD, se.DESC_ESTATUS,  "
			+ " sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO " + //
			"FROM SC_LAYOUTS sl  " + //
			"INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc  " + //
			"ON solc.ID_LAYOUTS = sl.ID_LAYOUTS " + //
			"INNER JOIN  SC_PROTOTIPOS sp  " + //
			"ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO " + //
			"INNER JOIN SC_FORMATOS_NEGOCIO sfn  " + //
			"ON sfn.ID_FORMATO = sp.ID_FORMATO " + //
			"INNER JOIN SC_ESTATUS se  " + //
			"ON solc.ID_ESTATUS = se.ID_ESTATUS " + //
			"WHERE solc.ID_ESTATUS = 0", nativeQuery = true)
	public List<LayoutsModel> LayoutsEstatusAprobaciones();
	//Query que trae una lista de las solicitudes de compras
	@Query(value = "			SELECT DISTINCT  sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF, "
			+ "			sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION, sl.COMENTARIOS, "
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN  "
			+ "				 'LAYOUT' ELSE 'SCOPE' END AS TIPO_SOLICITUD,  "
			+ "			  CASE WHEN solc.ID_ESTATUS IS NULL THEN  "
			+ "				 sl.ID_ESTATUS  ELSE solc.ID_ESTATUS END AS ID_ESTATUS, '0' DESC_ESTATUS,  "
			+ "			 sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO "
			+ "			FROM SC_LAYOUTS sl  "
			+ "			LEFT JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS  "
			+ "			INNER JOIN  SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO  "
			+ "			INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO  "
			+ "			INNER JOIN SC_ESTATUS se ON se.ID_ESTATUS = sl.ID_ESTATUS OR solc.ID_ESTATUS = se.ID_ESTATUS "
			+ " WHERE solc.ID_ESTATUS = 1", nativeQuery = true)
	public List<LayoutsModel> getSolicitudesCompras();
	//Query que trae una lista de las solicitudes de catalogo de aprobadores de la tabla layout
	@Query(value = "SELECT DISTINCT  sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF,  "
			+ "	sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION, se.ID_ESTATUS ,se.DESC_ESTATUS,  "
			+ "	'SCOPE' AS TIPO_SOLICITUD , '' COMENTARIOS,  "
			+ " sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO  "
			+ "	FROM SC_LAYOUTS sl  "
			+ "	INNER JOIN  SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS   "
			+ "	INNER JOIN  SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO   "
			+ "	INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO   "
			+ "	INNER JOIN SC_ESTATUS se ON solc.ID_ESTATUS = se.ID_ESTATUS ", nativeQuery = true)
	public List<LayoutsModel> getSolicitudesAprobadoresCatalogos();


}
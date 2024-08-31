package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
// clase encargada de interactuar con la tabla Layout de nuestra base de datos
@Repository
public interface JpaLayoutRepository extends JpaRepository<LayoutsModel, Integer> {

	//query que trae el estatus de los layouts, ya sea aprobado, rechazado o en flujo de aprobacion
	@Query(value = "SELECT " +
			"sl.ID_LAYOUTS," +
			" sl.ID_PROTOTIPO," +
			" sl.LAYOUT_CAD,"+
			" sl.LAYOUT_PDF,"
			+ "sl.FECHA_CARGA," +
			" sl.ID_ESTATUS," +
			" sl.ULTIMA_MODIFICACION," +
			" sl.COMENTARIOS," +
			"  '0' DESC_ESTATUS, "
			+ " sl.FLUJO_APROBACION," +
			" sl.ESTADO_APROBACION," +
			" sl.RECHAZO," +
			" sl.TIPO_SOLICITUD,SL.USR_PROPIETARIO "
			+ "FROM SC_LAYOUTS sl " + "WHERE sl.ID_LAYOUTS = ?1", nativeQuery = true)
	public LayoutsModel findByIdLayout(long idLayout);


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
			+ " sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO, sl.USR_PROPIETARIO " + //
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

	@Modifying
	@Transactional
	@Query(value = "UPDATE  SC_LAYOUTS SET ID_ESTATUS = 0 ,RECHAZO = null   WHERE  ID_LAYOUTS=?1 ", nativeQuery = true)
	public void estatusPendienteAprobacion(long idLayout);



}

package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.SolicitudProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SolicitudesRepository extends JpaRepository<LayoutsModel, Integer>{

	String dateFormat = "dd/MM/yyyy - HH:mm:ss";

	String baseProjection = "SELECT LAY.ID_LAYOUTS idLayouts, LAY.ID_PROTOTIPO idPrototipo, LAY.LAYOUT_CAD layoutCad, LAY.LAYOUT_PDF layoutPdf, " +
			"			   FORMAT(LAY.FECHA_CARGA, '"+dateFormat+"') fechaCarga, EST.ID_ESTATUS idEstatus, EST.DESC_ESTATUS descEstatus, " +
			"			   FORMAT(LAY.ULTIMA_MODIFICACION, '"+dateFormat+"') ultimaModificacion, " +
			"              LAY.COMENTARIOS comentarios, LAY.FLUJO_APROBACION flujoAprobacion, LAY.ESTADO_APROBACION estadoAprobacion, " +
			"			   LAY.RECHAZO rechazo, LAY.TIPO_SOLICITUD tipoSolicitud ";

	String baseFrom = "FROM SC_LAYOUTS LAY " +
			"    			INNER JOIN SC_PROTOTIPOS PRO on LAY.ID_PROTOTIPO = PRO.ID_PROTOTIPO " +
			"    			INNER JOIN SC_FORMATOS_NEGOCIO FORNEG on PRO.ID_FORMATO = FORNEG.ID_FORMATO " +
			"    			INNER JOIN SC_ESTATUS EST on LAY.ID_ESTATUS = EST.ID_ESTATUS ";

	String baseCount = "SELECT COUNT(LAY.ID_LAYOUTS) ";

	String baseConditions =  " WHERE LAY.ID_ESTATUS IN :idEstatusList ";

	String tipoSolicitudCondition = "AND (:tipoSolicitud IS NULL OR LAY.TIPO_SOLICITUD = :tipoSolicitud) ";

	String negocioCondition = "AND (:idNegocio IS NULL OR FORNEG.ID_NEGOCIO = :idNegocio) ";

	String formatoNegocioCondition = "AND (:idFormatoNegocio IS NULL OR FORNEG.ID_FORMATO = :idFormatoNegocio) ";

	String idEstatusCondition = "AND (:idEstatus IS NULL OR LAY.ID_ESTATUS = :idEstatus) ";

	String fileNameCondition = "AND (:descSolicitud IS NULL OR (LAY.LAYOUT_CAD like %:descSolicitud% OR LAY.LAYOUT_PDF like %:descSolicitud%)) ";

	@Query(value = baseProjection + baseFrom + baseConditions + negocioCondition + formatoNegocioCondition + tipoSolicitudCondition + idEstatusCondition + fileNameCondition,
		   countQuery = baseCount + baseFrom + baseConditions + negocioCondition + formatoNegocioCondition + tipoSolicitudCondition + idEstatusCondition + fileNameCondition, nativeQuery = true)
	Page<SolicitudProjection> findAllByParams(List<Integer> idEstatusList,
											  		Integer idNegocio,
											  		Integer idFormatoNegocio,
													 String tipoSolicitud,
											  		Integer idEstatus,
													 String descSolicitud,
											  	   Pageable pageable);

//	@Query(value = baseProjection + baseFrom + baseConditions,
//		   countQuery = baseCount + baseFrom + baseConditions, nativeQuery = true)
//	Page<SolicitudProjection> findByIdEstatusIdEstatusIn(List<Integer> idEstatusList, Pageable pageable);
//
//	@Query(value = baseProjection + baseFrom + baseConditions + tipoSolicitudCondition,
//		   countQuery = baseCount + baseFrom + baseConditions + tipoSolicitudCondition, nativeQuery = true)
//	Page<SolicitudProjection> findByIdEstatusIdEstatusInAndTipoSolicitud(List<Integer> idEstatusList, String tipoSolicitud, Pageable pageable);
//
//	@Query(value = baseProjection + baseFrom + baseConditions + negocioCondition + formatoNegocioCondition,
//		   countQuery = baseCount + baseFrom + baseConditions + negocioCondition + formatoNegocioCondition, nativeQuery = true)
//	Page<SolicitudProjection> findByIdEstatusInAndIdNegocioAndIdFormatoNegocio(List<Integer> idEstatusList,
//																			   Integer idNegocio,
//																			   Integer idFormatoNegocio,
//																			   Pageable pageable);

}
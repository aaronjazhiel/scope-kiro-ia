package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;

@Repository
public interface JpaLayoutRepository extends JpaRepositoryImplementation<LayoutsModel, Integer> {
	
//	@Query("SELECT sl.ID_LAYOUTS, sl.ID_PROTOTIPO, sl.LAYOUT_CAD, sl.LAYOUT_PDF, "
//			+ "sl.FECHA_CARGA, se.DESC_ESTATUS, sl.ULTIMA_MODIFICACION, sl.COMENTARIOS "
//			+ "FROM SC_LAYOUTS sl  "
//			+ "JOIN FECTH SC_ESTATUS se ON se.ID_ESTATUS = sl.ID_ESTATUS  "
//			+ "WHERE sL.ID_PROTOTIPO = 0")
//	public List<LayoutsModelDTO> getLayouts(long idFormato);

}

package com.walmart.mx.isd.scope.core.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;

import java.util.List;
// clase encargada de interactuar con la tabla Grupos de nuestra base de datos
@Repository
public interface GruposRepository extends JpaRepository<GruposNegociosFormatosModel, Long>{
//query que trae una lista de los diferentes grupos de negocio	
 	@Query(value = "SELECT sfn.ID_FORMATO, sg.DESC_GRUPO, sn.DESC_NEGOCIO, sfn.DESC_FORMATO FROM SC_NEGOCIOS_GRUPOS sng "
			+ "INNER JOIN SC_GRUPOS sg ON sg .ID_GRUPO = sng.ID_GRUPO "
			+ "INNER JOIN SC_NEGOCIOS sn ON sn.ID_NEGOCIO = sng.ID_NEGOCIO "
			+ "INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_NEGOCIO = sn.ID_NEGOCIO  "
			+ " WHERE DESC_GRUPO IN (?1) ", nativeQuery = true)
	public List<GruposNegociosFormatosModel> findByDescGrupo(List<String> groups);
	

}

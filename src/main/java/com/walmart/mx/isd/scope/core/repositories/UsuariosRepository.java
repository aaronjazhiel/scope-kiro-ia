package com.walmart.mx.isd.scope.core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.ScUsuarios;
// clase encargada de interactuar con la tabla usuarios de nuestra base de datos
@Repository
public interface UsuariosRepository extends JpaRepository<ScUsuarios, Long>{
// query que trae la informacion del usuario		
	@Query(value = "SELECT sg.DESC_GRUPO  FROM SC_USUARIOS su INNER JOIN SC_GRUPOS sg "
			+ "ON su.ID_GRUPO = sg.ID_GRUPO WHERE USUARIO LIKE ?1%", nativeQuery = true)
	 public String findbyUsuario(String usuario);
	
	@Query(value = "SELECT * FROM SC_USUARIOS WHERE USUARIO LIKE ?1%", nativeQuery = true)
	 public ScUsuarios loadbyUsuario(String usuario);

}

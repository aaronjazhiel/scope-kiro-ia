package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;

@Repository
public interface HistorialComentarioRepository extends JpaRepository<ScHistorialComentario, Long>{
	
//	@Query(value ="SELECT SHC.ID_HISTORIAL,shc.ID_ORDER, shc.FECHA_COMENTARIO ,shc.COMENTARIOS, "
//			+ "shc.USUARIO, solc.ESTADO_APROBACION, solc.FLUJO_APROBACION   "
//			+ "FROM SC_HISTORIAL_COMENTARIO shc  "
//			+ "INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_ORDER = shc.ID_ORDER  "
//			+ "WHERE solc.ID_ORDER = ?1", nativeQuery = true)
//	public List<ScHistorialComentario> findByOrderWithComments(Long idFormato);
	
	
	@Query(value ="SELECT SHC.ID_HISTORIAL,shc.ID_ORDER, shc.FECHA_COMENTARIO ,shc.COMENTARIOS, "
	+ "shc.USUARIO "
	+ "FROM SC_HISTORIAL_COMENTARIO shc  "
	+ "INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_ORDER = shc.ID_ORDER  "
	+ "WHERE solc.ID_ORDER = ?1", nativeQuery = true)
	public List<ScHistorialComentario> findByIdOrder(Long idOrder);

}

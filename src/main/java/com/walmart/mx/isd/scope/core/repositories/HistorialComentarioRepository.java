package com.walmart.mx.isd.scope.core.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
// clase encargada de interactuar con la tabla HistorialComentario de nuestra base de datos
@Repository
public interface HistorialComentarioRepository extends JpaRepository<ScHistorialComentario, Long>{
	
//	@Query(value ="SELECT SHC.ID_HISTORIAL,shc.ID_ORDER, shc.FECHA_COMENTARIO ,shc.COMENTARIOS, "
//			+ "shc.USUARIO, solc.ESTADO_APROBACION, solc.FLUJO_APROBACION   "
//			+ "FROM SC_HISTORIAL_COMENTARIO shc  "
//			+ "INNER JOIN SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_ORDER = shc.ID_ORDER  "
//			+ "WHERE solc.ID_ORDER = ?1", nativeQuery = true)
//	public List<ScHistorialComentario> findByOrderWithComments(Long idFormato);
	
//query que trar el comentario del leyout solicitado	
	@Query(value ="SELECT SHC.ID_HISTORIAL,shc.ID_LAYOUTS, shc.FECHA_COMENTARIO ,shc.COMENTARIOS, "
	+ "shc.USUARIO, shc.PERFIL_VALIDACION,shc.TIPO_SOLICITUD "
	+ "FROM SC_HISTORIAL_COMENTARIO shc  "
	+ "INNER JOIN SC_LAYOUTS solc ON solc.ID_LAYOUTS = shc.ID_LAYOUTS  "
	+ "WHERE solc.ID_LAYOUTS  = ?1", nativeQuery = true)
	public List<ScHistorialComentario> findByIdOrder(Long idOrder);

}

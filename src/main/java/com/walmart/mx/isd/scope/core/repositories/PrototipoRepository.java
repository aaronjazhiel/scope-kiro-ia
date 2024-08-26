package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
// clase encargada de interactuar con la tabla prototipo de nuestra base de datos
@Repository
public interface PrototipoRepository extends JpaRepository<PrototipoModelo, Long> {
	//peticion que trae una lista de prototipos con base en su id formato
	List<PrototipoModelo> findByIdFormato(long idFormato);
	Page<PrototipoModelo> findAllByEstatus(Integer estatus, Pageable pageable);
	PrototipoModelo findByIdPrototipo(long id);

	@Query("SELECT p FROM PrototipoModelo p INNER JOIN p.FormatoNegocioModel s WHERE s.descFormato = :attributeValue")
	Page<PrototipoModelo> findBySecondaryEntityAttribute(@Param("attributeValue") String attributeValue, Pageable pageable);

	Page<PrototipoModelo> findByIdPrototipo(Long id,Pageable pageable);
	Page<PrototipoModelo> findByDescPrototipo(String descPrototipo,Pageable pageable);


}
package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.PrototiposProjection;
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
	List<PrototipoModelo> findByIdFormatoAndEstatus(long idFormato,Integer estatus);
	List<PrototipoModelo> findAllByEstatus(Integer estatus);


	Page<PrototipoModelo> findAllByEstatusIn(List<Integer> estatus, Pageable pageable);
	PrototipoModelo findByIdPrototipo(long id);

	@Query("SELECT p FROM PrototipoModelo p INNER JOIN p.FormatoNegocioModel s WHERE s.descFormato = :attributeValue  and p.estatus  IN :estatus")
	Page<PrototipoModelo> findBySecondaryEntityAttribute(@Param("attributeValue") String attributeValue,@Param("estatus") List<Integer> estatus, Pageable pageable);

	Page<PrototipoModelo> findByIdPrototipoAndEstatusIn(Long id,List <Integer> estatus,Pageable pageable);
	Page<PrototipoModelo> findByDescPrototipoAndEstatusIn(String descPrototipo,List<Integer> estatus,Pageable pageable);

	@Query(value = "select DESC_NEGOCIO from SC_NEGOCIOS where ID_NEGOCIO =(select ID_NEGOCIO from  SC_FORMATOS_NEGOCIO where ID_FORMATO =(select ID_FORMATO from SC_PROTOTIPOS where ID_PROTOTIPO =:idPrototipo)) ", nativeQuery = true)
	String findidNegocioByPrototipo(@Param("idPrototipo") Integer IdPrototipo);

	Page<PrototipoModelo> findByIdFormatoInAndEstatusIn(List<Long>idFormatos,List<Integer> estatus,Pageable pageable);

	@Query(value = "SELECT p.ID_PROTOTIPO idPrototipo, p.DESC_PROTOTIPO descPrototipo " +
			"FROM SC_PROTOTIPOS p WHERE p.DESC_PROTOTIPO = :descPrototipo", nativeQuery = true)
	PrototiposProjection findByDescPrototipo(@Param("descPrototipo") String descPrototipo);

}
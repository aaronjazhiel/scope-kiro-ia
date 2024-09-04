package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ViewscEquiposPrincipalModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ViewScEquiposPrincipalRepository extends JpaRepository<ViewscEquiposPrincipalModel, Long> {

	@Query("SELECT p FROM ViewscEquiposPrincipalModel p  WHERE p.estatus=1 AND p.idPrototipo = :idPrototipo AND (:descCatalogo IS NULL OR ( CONCAT(p.idCatalogo+'')  like %:descCatalogo% OR p.equipo like %:descCatalogo% )) ")
	Page<ViewscEquiposPrincipalModel> findAllByIdCatalogoLikeOrEquipoAndIdPrototipo(String descCatalogo, Integer idPrototipo, Pageable pageable);

}








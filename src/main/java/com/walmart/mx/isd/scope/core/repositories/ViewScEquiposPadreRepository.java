package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.SolicitudProjection;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposPadreModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ViewScEquiposPadreRepository extends JpaRepository<ViewscEquiposPadreModel, Long> {

	@Query("SELECT p FROM ViewscEquiposPadreModel p  WHERE p.estatus=1 AND p.idPrototipo = :idPrototipo AND (:descCatalogo IS NULL OR ( CONCAT(p.idCatalogo+'')  like %:descCatalogo% OR p.equipo like %:descCatalogo% )) ")
	Page<ViewscEquiposPadreModel> findAllByIdCatalogoLikeOrEquipoAndIdPrototipo(String descCatalogo, Integer idPrototipo, Pageable pageable);

}








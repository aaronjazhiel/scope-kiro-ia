package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

// clase encargada de interactuar con la tabla catalogos de nuestra base de datos
@Repository
public interface CatalogosAdministracionRepository extends JpaRepository<ScCatalogosAdministracionModel, Long>{
    Page<ScCatalogosAdministracionModel> findAllByEstatus(Integer estatus, Pageable page);
    ScCatalogosAdministracionModel findByIdCatalogo(Long id);


    @Query("SELECT p FROM ScCatalogosAdministracionModel p INNER JOIN p.prototipoModelo s WHERE s.descPrototipo = :attributeValue")
    Page<ScCatalogosAdministracionModel> findBySecondaryEntityAttribute(@Param("attributeValue") String attributeValue,Pageable pageable);

    @Query("SELECT p FROM ScCatalogosAdministracionModel p INNER JOIN p.prototipoModelo s WHERE p.tipo = :attributeValue")
    Page<ScCatalogosAdministracionModel> findBySecondaryTipo(@Param("attributeValue") String attributeValue,Pageable pageable);

    @Query("SELECT p FROM ScCatalogosAdministracionModel p INNER JOIN p.prototipoModelo s WHERE p.tipo = :attributeTipo and s.descPrototipo = :attributeNombre")
    Page<ScCatalogosAdministracionModel> findBySecondaryAll(@Param("attributeNombre") String attributeNombre,@Param("attributeTipo") String attributeTipo ,Pageable pageable);

}

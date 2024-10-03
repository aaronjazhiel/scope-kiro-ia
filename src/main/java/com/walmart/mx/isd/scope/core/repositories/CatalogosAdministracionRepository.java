package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

// clase encargada de interactuar con la tabla catalogos de nuestra base de datos
@Repository
public interface CatalogosAdministracionRepository extends JpaRepository<ScCatalogosAdministracionModel, Long>{
    Page<ScCatalogosAdministracionModel> findAllByEstatusNot(Integer estatus, Pageable page);
    ScCatalogosAdministracionModel findByIdCatalogo(Long id);


    @Query("SELECT p FROM ScCatalogosAdministracionModel p INNER JOIN p.prototipoModelo s WHERE s.descPrototipo = :attributeValue and p.estatus NOT IN :estatus ")
    Page<ScCatalogosAdministracionModel> findBySecondaryEntityAttribute(@Param("attributeValue") String attributeValue,@Param("estatus") Integer estatus,Pageable pageable);

    @Query("SELECT p FROM ScCatalogosAdministracionModel p INNER JOIN p.prototipoModelo s WHERE p.tipo = :attributeValue and p.estatus NOT IN :estatus ")
    Page<ScCatalogosAdministracionModel> findBySecondaryTipo(@Param("attributeValue") String attributeValue,@Param("estatus") Integer estatus,Pageable pageable);

    @Query("SELECT p FROM ScCatalogosAdministracionModel p INNER JOIN p.prototipoModelo s WHERE p.tipo = :attributeTipo and s.descPrototipo = :attributeNombre and p.estatus NOT IN :estatus ")
    Page<ScCatalogosAdministracionModel> findBySecondaryAll(@Param("attributeNombre") String attributeNombre,@Param("attributeTipo") String attributeTipo,@Param("estatus") Integer estatus,Pageable pageable);

    ScCatalogosAdministracionModel findByIdCatalogo(long id);
    ScCatalogosAdministracionModel findByIdCatalogoAndIdPrincipal(long id,Integer idPrincipal);
    List<ScCatalogosAdministracionModel> findAllByIdPrototipo(long id);


    @Query("SELECT p FROM ScCatalogosAdministracionModel p  WHERE  p.estatus NOT IN :estatus AND (:descCatalogo IS NULL OR " +
            "(CONCAT(p.idCatalogo, '') LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.equipo LIKE CONCAT('%', :descCatalogo, '%')OR CONCAT(p.tipo, '') LIKE CONCAT('%', :descCatalogo, '%'))" +
            "OR p.ubicacion LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.imagenConfiguracion  LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.opcion  LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.modeloNumeroParte  LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.responsableIt  LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.proveedor  LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.proveedor  LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR p.descripcion  LIKE CONCAT('%', :descCatalogo, '%') " +
            "OR CONCAT(p.cantidadDispositivo, '') LIKE CONCAT('%', :descCatalogo, '%')" +
            "OR CONCAT(p.idTipo, '') LIKE CONCAT('%', :descCatalogo, '%'))" +
            "OR CONCAT(p.estatus, '') LIKE CONCAT('%', :descCatalogo, '%')" +
            "OR CONCAT(p.idPrincipal, '') LIKE CONCAT('%', :descCatalogo, '%') ")
    Page<ScCatalogosAdministracionModel> findByDescCatalog(@Param("descCatalogo") String descCatalogo,@Param("estatus") Integer estatus,Pageable pageable);
}



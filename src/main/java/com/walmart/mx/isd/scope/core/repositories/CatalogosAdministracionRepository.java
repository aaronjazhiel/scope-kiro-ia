package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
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
    ScCatalogosAdministracionModel findByIdCatalogoAndIdPrincipal(long id,Integer idPrincipal);

    @Query("SELECT p FROM ScCatalogosAdministracionModel p  INNER JOIN p.prototipoModelo s " +
            "WHERE p.estatus NOT IN :estatus " +
            "AND (:descPrototipo IS NULL OR (s.descPrototipo  = :descPrototipo))"+
            "AND (:attributeTipo IS NULL OR (p.tipo = :attributeTipo )) " +
            "AND (:descCatalogo IS NULL OR (p.responsableIt  LIKE %:descCatalogo% " +
            "OR p.proveedor  LIKE %:descCatalogo%" +
            " OR  CONCAT(p.idCatalogo, '') LIKE %:descCatalogo%" +
            " OR CONCAT(p.idPrincipal, '') LIKE %:descCatalogo% " +
            "OR p.descripcion  LIKE %:descCatalogo% " +
            "OR CONCAT(p.cantidadDispositivo, '') LIKE %:descCatalogo% " +
            "OR CONCAT(p.idTipo, '') LIKE %:descCatalogo% " +
            "OR CONCAT(p.estatus, '') LIKE %:descCatalogo%" +
            " OR CONCAT(p.idPrincipal, '') LIKE %:descCatalogo% " +
            "OR p.modeloNumeroParte  LIKE %:descCatalogo% OR p.opcion  LIKE %:descCatalogo% " +
            "OR p.imagenConfiguracion  LIKE %:descCatalogo% OR p.ubicacion LIKE %:descCatalogo% OR CONCAT(p.tipo, '') LIKE %:descCatalogo% OR p.equipo LIKE %:descCatalogo%))")
    Page<ScCatalogosAdministracionModel> findBySecondaryAll(@Param("descPrototipo") String descPrototipo,@Param("attributeTipo") String attributeTipo,@Param("estatus") Integer estatus,@Param("descCatalogo") String descCatalogo,Pageable pageable);

}



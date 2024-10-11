package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.EquiposProjection;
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

    String baseProjection = "SELECT p.ID_CATALOGO idCatalogo, p.ID_PROTOTIPO idPrototipo, p.EQUIPO, p.TIPO, p.UBICACION, " +
            "p.MODELO_NUMERO_PARTE modeloNumeroParte, p.RESPONSABLE_TI responsableIt, p.PROVEEDOR, p.DESCRIPCION, " +
            "p.CANTIDAD_DISPOSITIVO cantidadDispositivo, p.ID_TIPO idTipo, p.IMAGEN_CONFIGURACION imagenConfiguracion," +
            "p.OPCION, p.ESTATUS, o.DESC_PROTOTIPO descPrototipo ";

    String countProjection = "SELECT COUNT(p.ID_CATALOGO) ";

    String fromClause = "FROM SC_CATALOGOS p INNER JOIN SC_PROTOTIPOS o ON (p.ID_PROTOTIPO = o.ID_PROTOTIPO) ";

    String whereClause = "WHERE p.ESTATUS <> :estatus " +
            "AND (:idPrototipo is NULL OR p.ID_PROTOTIPO = :idPrototipo) " +
            "AND (:tipo is NULL OR p.TIPO = :tipo) " +
            "AND (:descCatalogo IS NULL " +
            "OR (p.RESPONSABLE_TI LIKE %:descCatalogo% " +
            "OR p.PROVEEDOR  LIKE %:descCatalogo% " +
            "OR p.DESCRIPCION LIKE %:descCatalogo% " +
            "OR p.MODELO_NUMERO_PARTE LIKE %:descCatalogo% " +
            "OR p.UBICACION LIKE %:descCatalogo% " +
            "OR p.TIPO LIKE %:descCatalogo% " +
            "OR p.EQUIPO LIKE %:descCatalogo%))";

    Page<ScCatalogosAdministracionModel> findAllByEstatusNot(Integer estatus, Pageable page);
    ScCatalogosAdministracionModel findByIdCatalogo(Long id);
    ScCatalogosAdministracionModel findByIdCatalogoAndIdPrincipal(long id,Integer idPrincipal);
    List<ScCatalogosAdministracionModel> findAllByIdPrototipoAndEstatusNot(Long idprototipo , Integer estatus);

    @Query(value = baseProjection + fromClause + whereClause,
           countQuery = countProjection + fromClause + whereClause,
           nativeQuery = true)
    Page<EquiposProjection> findBySecondaryAll(@Param("idPrototipo") Long idPrototipo,
                                               @Param("estatus") Integer estatus,
                                               @Param("descCatalogo") String descCatalogo,
                                               @Param("tipo") String tipo,
                                               Pageable pageable);

}
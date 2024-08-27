package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.FormatoNegocioModel;
import com.walmart.mx.isd.scope.core.model.FormatosNegocioProjection;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormatosNegocioRepository extends JpaRepository<FormatoNegocioModel, Integer>{

    @Query(value = "SELECT FORNEG.ID_FORMATO idFormato, FORNEG.DESC_FORMATO descFormato, NEG.ID_NEGOCIO idNegocio, NEG.DESC_NEGOCIO descNegocio " +
            "       FROM SC_FORMATOS_NEGOCIO FORNEG " +
            "           INNER JOIN SC_NEGOCIOS NEG ON FORNEG.ID_NEGOCIO = NEG.ID_NEGOCIO " +
            "       WHERE FORNEG.ID_FORMATO = :idFormato AND NEG.DESC_NEGOCIO = :descNegocio", nativeQuery = true)
    List<FormatosNegocioProjection> findByIdFormatoAndDescNegocio(Integer idFormato, String descNegocio);

    Page<FormatoNegocioModel> findAllByEstatusNot(Integer estatus, Pageable pageable);

    FormatoNegocioModel findByIdFormato(Integer id);

    @Query("SELECT p FROM FormatoNegocioModel p INNER JOIN p.negocioModel s WHERE s.descNegocio = :attributeNombre and p.estatus NOT IN :estatus ")
    Page<FormatoNegocioModel> findByNombreNecio(@Param("attributeNombre") String descNegocio ,@Param("estatus") Integer estatus , Pageable pageable);


    Page<FormatoNegocioModel> findAllByEstatusIn(List<Integer> estatus, Pageable pageable);




}
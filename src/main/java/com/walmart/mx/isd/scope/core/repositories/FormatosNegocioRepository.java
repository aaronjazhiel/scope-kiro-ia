package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.FormatoNegocioModel;
import com.walmart.mx.isd.scope.core.model.FormatosNegocioProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormatosNegocioRepository extends JpaRepository<FormatoNegocioModel, Integer>{

    @Query(value = "SELECT FORNEG.ID_FORMATO idFormato, FORNEG.DESC_FORMATO descFormato, NEG.ID_NEGOCIO idNegocio, NEG.DESC_NEGOCIO descNegocio " +
            "       FROM SC_FORMATOS_NEGOCIO FORNEG " +
            "           INNER JOIN SC_NEGOCIOS NEG ON FORNEG.ID_NEGOCIO = NEG.ID_NEGOCIO " +
            "       WHERE FORNEG.ID_FORMATO = :idFormato AND NEG.DESC_NEGOCIO = :descNegocio", nativeQuery = true)
    List<FormatosNegocioProjection> findByIdFormatoAndDescNegocio(Integer idFormato, String descNegocio);

    Page<FormatoNegocioModel> findAllByEstatus(Integer estatus, Pageable pageable);

    FormatoNegocioModel findByIdFormato(Integer id);

}
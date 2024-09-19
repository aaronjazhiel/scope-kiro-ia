package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboModel;
import com.walmart.mx.isd.scope.core.model.ComboProjecion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ComboRepository extends JpaRepository<ComboModel, Long>{
    ComboModel findByIdCombo(Integer id);

    @Query("SELECT e.nombreCombo as nombreCombo ,e.idCombo as idCombo ,e.estatus as estatus ,fe.idFormato as idFormatoNegocio ,fe.descFormato as nombreFormato, sc.idComboFormato as idComboFormato, COUNT(es) as cantidad  FROM ComboModel e " +
            "INNER JOIN ComboEquipoModel es on e.idCombo=es.idCombo " +
            "INNER JOIN ComboNegocioModel  sc ON e.idCombo=sc.idCombo "+
            "INNER  join  FormatoNegocioModel  fe ON sc.idformatoNegocio=fe.idFormato "+
            "WHERE e.estatus NOT IN (:estatus)  " +
            "GROUP BY e.idCombo,e.estatus,e.nombreCombo,fe.idFormato,fe.descFormato,sc.idComboFormato")
    Page<ComboProjecion> findAllWithCountOfRelatedEntities(@Param("estatus") Integer estatus, Pageable pageable);


}


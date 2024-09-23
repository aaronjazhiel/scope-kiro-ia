package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboEquipoProjection;
import com.walmart.mx.isd.scope.core.model.ComboModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComboRepository extends JpaRepository<ComboModel, Long>{
    ComboModel findByIdCombo(Integer id);

    Page<ComboModel> findAllByEstatusIn(@Param("estatus") List<Integer> estatus, Pageable pageable);

    @Query("SELECT  COUNT(es) as cantidad  FROM ComboModel e " +
            "LEFT JOIN ComboEquipoModel es on e.idCombo=es.idCombo " +
            "WHERE e.idCombo=:idCombo and e.estatus IN (:estatus)")
    Integer findCount(@Param("idCombo") Integer idCombo,@Param("estatus") List<Integer> estatus);


    @Query(value = "select c.ID_CATALOGO idCatalogo,c.EQUIPO,c.UBICACION,c.IMAGEN_CONFIGURACION imagenConfiguracion,c.MODELO_NUMERO_PARTE modelo ,c.PROVEEDOR,c.TIPO,c.RESPONSABLE_TI responsable ,C.CANTIDAD_DISPOSITIVO cantidad ,       p.ID_COMBO idCombo,p.ID_COMBO_EQUIPO idComboEquipo,c.ID_PROTOTIPO  from SC_CATALOGOS c  " +
            "   inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where c.ESTATUS  NOT IN (2) and p.ID_COMBO =:idCombo", nativeQuery = true)
    List<ComboEquipoProjection> findBySecondaryAll(@Param("idCombo") Integer idCombo);


    @Query(value = "select c.ID_CATALOGO idCatalogo,c.EQUIPO,c.UBICACION,c.IMAGEN_CONFIGURACION imagenConfiguracion,c.MODELO_NUMERO_PARTE modelo ,c.PROVEEDOR,c.TIPO,c.RESPONSABLE_TI responsable ,C.CANTIDAD_DISPOSITIVO cantidad ,       p.ID_COMBO idCombo,p.ID_COMBO_EQUIPO idComboEquipo ,c.ID_PROTOTIPO from SC_CATALOGOS c  " +
            "   inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where c.ESTATUS  NOT IN (2) and p.ID_COMBO =:idCombo and c.ID_PROTOTIPO=:idPrototipo", nativeQuery = true)
    List<ComboEquipoProjection> findBySecondaryAllByIdProtipo(@Param("idCombo") Integer idCombo,@Param("idPrototipo") Integer idPrototipo);

    ComboModel findByNombreCombo(String combo);
}
package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboCabecera;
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



    @Query(value = " select com.NOMBRE_COMBO , STRING_AGG(  c.RESPONSABLE_TI, ',') WITHIN GROUP (ORDER BY c.RESPONSABLE_TI) responsable  , COUNT(p.ID_COMBO_EQUIPO) AS cantidad ,com.ID_COMBO idCombo   from SC_CATALOGOS c" +
            "  inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO inner join  SC_COMBOS com  on p.ID_COMBO=com.ID_COMBO  where c.ESTATUS  IN (:estatus)  and p.ID_COMBO=:idCombo  group by p.ID_COMBO,com.NOMBRE_COMBO,com.ID_COMBO;", nativeQuery = true)
    ComboCabecera findProjeccionCabecera(@Param("idCombo") Integer idCombo,@Param("estatus") List<Integer> estatus);


    @Query(value = "select com.NOMBRE_COMBO , STRING_AGG(  c.RESPONSABLE_TI, ',') WITHIN GROUP (ORDER BY c.RESPONSABLE_TI) responsable  , COUNT(p.ID_COMBO_EQUIPO) AS cantidad ,com.ID_COMBO idCombo    from SC_CATALOGOS c" +
            "  inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO inner join  SC_COMBOS com  on p.ID_COMBO=com.ID_COMBO " +
            " where c.ESTATUS  IN (:estatus)  and p.ID_COMBO=:idCombo and c.ID_PROTOTIPO=:idPrototipo group by p.ID_COMBO,com.NOMBRE_COMBO,com.ID_COMBO", nativeQuery = true)
    ComboCabecera findProjeccionCabeceraPrototipo(@Param("idCombo") Integer idCombo,@Param("idPrototipo") Integer idPrototipo,@Param("estatus") List<Integer> estatus);


    Page<ComboModel> findAllByEstatusIn(@Param("estatus") List<Integer> estatus, Pageable pageable);




    @Query("SELECT  COUNT(es) as cantidad  FROM ComboModel e " +
            "LEFT JOIN ComboEquipoModel es on e.idCombo=es.idCombo " +
            "WHERE e.idCombo=:idCombo and e.estatus IN (:estatus)")
    Integer findCount(@Param("idCombo") Integer idCombo,@Param("estatus") List<Integer> estatus);


    @Query(value = "select c.ID_CATALOGO idCatalogo,c.EQUIPO,c.UBICACION,c.IMAGEN_CONFIGURACION imagenConfiguracion,c.MODELO_NUMERO_PARTE modelo ,c.PROVEEDOR,c.TIPO,c.RESPONSABLE_TI responsable ,C.CANTIDAD_DISPOSITIVO cantidad ,       p.ID_COMBO idCombo,p.ID_COMBO_EQUIPO idComboEquipo,c.ID_PROTOTIPO idPrototipo,c.ESTATUS estatus  from SC_CATALOGOS c  " +
            "   inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where c.ESTATUS  IN (:estatus) and p.ID_COMBO =:idCombo", nativeQuery = true)
    List<ComboEquipoProjection> findBySecondaryAll(@Param("idCombo") Integer idCombo,@Param("estatus") List<Integer> estatus);


    @Query(value = "select c.ID_CATALOGO idCatalogo,c.EQUIPO,c.UBICACION,c.IMAGEN_CONFIGURACION imagenConfiguracion,c.MODELO_NUMERO_PARTE modelo ,c.PROVEEDOR,c.TIPO,c.RESPONSABLE_TI responsable ,C.CANTIDAD_DISPOSITIVO cantidad ,       p.ID_COMBO idCombo,p.ID_COMBO_EQUIPO idComboEquipo ,c.ID_PROTOTIPO idPrototipo,c.ESTATUS estatus  from SC_CATALOGOS c  " +
            "   inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where c.ESTATUS  IN (:estatus) and p.ID_COMBO =:idCombo and c.ID_PROTOTIPO=:idPrototipo", nativeQuery = true)
    List<ComboEquipoProjection> findBySecondaryAllByIdProtipo(@Param("idCombo") Integer idCombo,@Param("idPrototipo") Integer idPrototipo,@Param("estatus") List<Integer> estatus);

    ComboModel findByNombreCombo(String combo);
}
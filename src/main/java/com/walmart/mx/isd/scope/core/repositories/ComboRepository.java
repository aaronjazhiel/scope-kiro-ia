package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.Cabecera;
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
            "  inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO inner join  SC_COMBOS com  on p.ID_COMBO=com.ID_COMBO " +
            " where c.ESTATUS  IN (:estatus)  and p.ID_COMBO=:idCombo " +
            "AND (:idPrototipo IS NULL OR (c.ID_PROTOTIPO = :idPrototipo)) " +
            "AND (:combo IS NULL OR (c.RESPONSABLE_TI like %:combo% OR com.NOMBRE_COMBO like %:combo%))" +
            " group by p.ID_COMBO,com.NOMBRE_COMBO,com.ID_COMBO", nativeQuery = true)
    ComboCabecera findProjeccionCabeceraPrototipo(@Param("idCombo") Integer idCombo,@Param("idPrototipo") Integer idPrototipo,@Param("estatus") List<Integer> estatus,@Param("combo") String combo);


/*
    @Query("SELECT e FROM ComboModel e "+
            "WHERE e.estatus IN (:estatus)"+
            "AND (:combo IS NULL OR (e.nombreCombo like %:combo%)) ")
    Page<ComboModel> findAllByEstatusInCombo(@Param("estatus") List<Integer> estatus, Pageable pageable,@Param("combo") String combo);


 */


   /* @Query(value ="select distinct (co.id_Combo) ,from SC_COMBOS  co inner join SC_COMBO_EQUIPO ce  ON co.ID_COMBO =ce.ID_COMBO" +
            "   inner join SC_CATALOGOS SC on ce.ID_EQUIPO = SC.ID_CATALOGO where  ID_PROTOTIPO = 0" +
            "AND (:combo IS NULL OR (e.NOMBRE_COMBO C like %:combo%)))", nativeQuery = true)
    List<ComboCabecera> findAllByEstatusInCombo(@Param("estatus") List<Integer> estatus, Pageable pageable,@Param("combo") String combo);

    */

    @Query(value ="select distinct  scc.ID_COMBO idCombo ,NOMBRE_COMBO nombreCombo, ID_PROTOTIPO idPrototpo ,count(ID_EQUIPO) cantidad " +
            "            from SC_COMBOS scc " +
            "left join SC_COMBO_EQUIPO scce  ON scc.ID_COMBO =scce.ID_COMBO " +
            "left join SC_CATALOGOS sc on ID_EQUIPO = ID_CATALOGO" +
            " where  ID_PROTOTIPO = :idPrototipo  " +
            "AND :idPrototipo IS NULL OR (sc.ID_PROTOTIPO =:idPrototipo) "+
            "and scc.ESTATUS in (:estatus) " +
            "AND :combo IS NULL OR (scc.NOMBRE_COMBO  like %:combo%) "+
            "group by scc.ID_COMBO,NOMBRE_COMBO,ID_PROTOTIPO having count(ID_EQUIPO)>0", nativeQuery = true)
    List<Cabecera> findAllByEstatusInCombo(@Param("estatus") List<Integer> estatus,@Param("idPrototipo") Integer idPrototipo,@Param("combo") String combo);



    Page<ComboModel> findAllByEstatusIn(@Param("estatus") List<Integer> estatus, Pageable pageable);




    @Query("SELECT  COUNT(es) as cantidad  FROM ComboModel e " +
            "LEFT JOIN ComboEquipoModel es on e.idCombo=es.idCombo " +
            "WHERE e.idCombo=:idCombo and e.estatus IN (:estatus)")
    Integer findCount(@Param("idCombo") Integer idCombo,@Param("estatus") List<Integer> estatus);


    @Query(value = "select c.ID_CATALOGO idCatalogo,c.EQUIPO,c.UBICACION,c.IMAGEN_CONFIGURACION imagenConfiguracion,c.MODELO_NUMERO_PARTE modeloNumeroParte ,c.PROVEEDOR,c.TIPO, sc.DESC_PROTOTIPO descPrototipo," +
            "c.RESPONSABLE_TI responsableIt ,C.CANTIDAD_DISPOSITIVO cantidadDispositivo ,c.TIPO tipo ,c.ID_TIPO idTipo , c.DESCRIPCION descripcion ,c.OPCION opcion ,c.ID_PROTOTIPO,\n" +
            "p.ID_COMBO idCombo,p.ID_COMBO_EQUIPO idComboEquipo ,\n" +
            "c.ID_PROTOTIPO idPrototipo,c.ESTATUS estatus  from SC_CATALOGOS c\n" +
            " inner join SC_PROTOTIPOS sc  on sc.ID_PROTOTIPO = c.ID_PROTOTIPO\n" +
            "   inner join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where c.ESTATUS  IN (:estatus) and p.ID_COMBO =:idCombo " +
            "AND (:idPrototipo IS NULL OR (c.ID_PROTOTIPO = :idPrototipo))" +
            "AND c.RESPONSABLE_TI in (:combo) " , nativeQuery = true)
    List<ComboEquipoProjection> findBySecondaryAllByIdProtipo(@Param("idCombo") Integer idCombo,@Param("idPrototipo") Integer idPrototipo,@Param("estatus") List<Integer> estatus,@Param("combo") List<String> combo);

    ComboModel findByNombreCombo(String combo);

    @Query(value = " select  pr.ID_LAYOUTS ,sc.NOMBRE_COMBO nombreCombo,COUNT(SOLC.ID_ORDER_COMBO) cantidad,pr.ID_COMBO,   STRING_AGG(  s.RESPONSABLE_TI, ',') WITHIN GROUP (ORDER BY s.RESPONSABLE_TI) responsable from SC_ORDER_LAYOUTS_COMBO  pr\n" +
            "inner join SC_ORDERS_LAYOUTS_CATALOGS SOLC on pr.ID_ORDER_COMBO = SOLC.ID_ORDER_COMBO  left join  SC_COMBOS SC on pr.ID_COMBO = SC.ID_COMBO  inner join SC_CATALOGOS S on S.ID_CATALOGO = SOLC.ID_CATALOGO  " +
            "where pr.ID_LAYOUTS=:idLayouts and pr.ID_COMBO = :idCombo  and s.ID_PROTOTIPO =:idPrototipo " +
            "AND (:combo IS NULL OR (s.RESPONSABLE_TI like %:combo% OR sc.NOMBRE_COMBO like %:combo%))"+
            "group by  pr.ID_LAYOUTS,pr.ID_COMBO,sc.NOMBRE_COMBO, pr.ID_LAYOUTS, pr.ID_COMBO", nativeQuery = true)
    ComboCabecera findProjeccionCabeceraLayout(@Param("idCombo") Integer idCombo,@Param("idLayouts") Integer idLayouts,@Param("idPrototipo") Integer idPrototipo,@Param("combo") String combo);
}
package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboMaestro;
import com.walmart.mx.isd.scope.core.model.ComboCabecera;
import com.walmart.mx.isd.scope.core.model.DevicesByComboProjection;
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

    ComboModel findByNombreCombo(String combo);

    String ACTIVE_COMBOS_AND_DEVICES_CLAUSE = "select distinct scc.ID_COMBO idCombo, scc.NOMBRE_COMBO nombreCombo, " +
            "                                                  sc.ID_PROTOTIPO idPrototipo, count(DISTINCT ID_EQUIPO) cantidad " +
            "      from SC_COMBOS scc " +
            "           left join SC_COMBO_EQUIPO scce ON scc.ID_COMBO = scce.ID_COMBO " +
            "           left join SC_CATALOGOS sc on ID_EQUIPO = ID_CATALOGO " +
            "where sc.ID_PROTOTIPO = :idPrototipo "+
            "   and scc.ESTATUS = 1 " +
            "   and sc.ESTATUS = 1 " +
            "   and (:combo IS NULL OR (scc.NOMBRE_COMBO like %:combo% OR sc.RESPONSABLE_TI like %:combo%)) "+
            "group by scc.ID_COMBO, scc.NOMBRE_COMBO, sc.ID_PROTOTIPO " +
            "having count(ID_EQUIPO) > 0";

    String ASSIGNED_COMBOS_TO_SCOPE_CLAUSE = "select SOLC.ID_ORDER_COMBO idOrderCombo, pr.ID_COMBO idCombo, sc.NOMBRE_COMBO nombreCombo,solco.CANTIDAD " +
            "from SC_ORDER_LAYOUTS_COMBO pr " +
            "         inner join SC_ORDERS_LAYOUTS_CATALOGS SOLC on pr.ID_ORDER_COMBO = SOLC.ID_ORDER_COMBO " +
            "         inner join SC_ORDER_LAYOUTS_COMBO SOLCO on SOLCO.ID_ORDER_COMBO = SOLC.ID_ORDER_COMBO " +
            "         inner join SC_COMBOS SC on pr.ID_COMBO = SC.ID_COMBO " +
            "         inner join SC_CATALOGOS S on S.ID_CATALOGO = SOLC.ID_CATALOGO " +
            "where pr.ID_LAYOUTS = :idLayout and SOLC.ESTATUS = 0" +
            "AND (:combo IS NULL OR (s.RESPONSABLE_TI like %:combo% OR sc.NOMBRE_COMBO like %:combo%)) " +
            "group by SOLC.ID_ORDER_COMBO, pr.ID_COMBO, sc.NOMBRE_COMBO ,solco.CANTIDAD ";

    @Query(value = ACTIVE_COMBOS_AND_DEVICES_CLAUSE, countQuery = "SELECT COUNT(x.idCombo) FROM ("+ACTIVE_COMBOS_AND_DEVICES_CLAUSE+") x", nativeQuery = true)
    Page<ComboMaestro> findAllActiveCombosAndCountDevicesByCriteria(@Param("idPrototipo") Integer idPrototipo, @Param("combo") String combo, Pageable pageable);

    @Query(value = "select c.ID_CATALOGO idCatalogo, c.EQUIPO, c.UBICACION, c.IMAGEN_CONFIGURACION imagenConfiguracion, c.MODELO_NUMERO_PARTE modeloNumeroParte, c.PROVEEDOR, " +
            "       c.RESPONSABLE_TI responsableIt, C.CANTIDAD_DISPOSITIVO cantidadDispositivo, c.TIPO, c.ID_TIPO idTipo, c.DESCRIPCION, c.OPCION, p.ID_COMBO idCombo " +
            "from SC_CATALOGOS c " +
            "       inner join SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO " +
            "where c.ESTATUS = 1 " +
            "       and p.ID_COMBO in :idComboList " +
            "       AND c.ID_PROTOTIPO = :idPrototipo" , nativeQuery = true)
    List<DevicesByComboProjection> findAllActiveDevicesByIdComboListAndIdPrototipo(@Param("idComboList") List<Integer> idComboList, @Param("idPrototipo") Integer idPrototipo);

    @Query(value = ASSIGNED_COMBOS_TO_SCOPE_CLAUSE, countQuery = "SELECT COUNT(x.idCombo) FROM ("+ASSIGNED_COMBOS_TO_SCOPE_CLAUSE+") x", nativeQuery = true)
    Page<ComboCabecera> findCombosAssignedToScopeByIdLayoutAndDesc(@Param("idLayout") Integer idLayout, @Param("combo") String combo, Pageable pageable);

    Page<ComboModel> findAllByEstatusIn(@Param("estatus") List<Integer> estatus, Pageable pageable);

    @Query("SELECT  COUNT(es) as cantidad  FROM ComboModel e " +
            "LEFT JOIN ComboEquipoModel es on e.idCombo=es.idCombo " +
            "WHERE e.idCombo=:idCombo and e.estatus IN (:estatus)")
    Integer findCount(@Param("idCombo") Integer idCombo,@Param("estatus") List<Integer> estatus);

}
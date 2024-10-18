package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboEquipoModel;
import com.walmart.mx.isd.scope.core.model.DevicesByComboProjection;
import com.walmart.mx.isd.scope.core.model.DevicesCountProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComboEquipoRepository extends JpaRepository<ComboEquipoModel, Long>{
    ComboEquipoModel findByIdComboEquipo(Integer Id);

    @Query(value = "select c.ID_CATALOGO idCatalogo," +
            "c.EQUIPO," +
            "c.UBICACION," +
            "c.IMAGEN_CONFIGURACION imagenConfiguracion," +
            "c.ID_TIPO idTipo," +
            "c.ESTATUS," +
            "c.OPCION," +
            "c.MODELO_NUMERO_PARTE modeloNumeroParte ," +
            "c.PROVEEDOR," +
            "c.DESCRIPCION," +
            "c.TIPO," +
            "c.RESPONSABLE_TI responsableIt ," +
            "c.CANTIDAD_DISPOSITIVO cantidadDispositivo ,   " +
            "p.ID_COMBO idCombo," +
            "sc.DESC_PROTOTIPO descPrototipo," +
            "p.ID_COMBO_EQUIPO idComboEquipo ," +
            "c.ID_PROTOTIPO as idPrototipo from SC_CATALOGOS c  " +
            "inner join SC_PROTOTIPOS sc on  sc.ID_PROTOTIPO =c.ID_PROTOTIPO  " +
            "left join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where p.ID_COMBO=:idCombo AND c.ESTATUS  != (2) ", nativeQuery = true,countQuery = "select COUNT(c.ID_CATALOGO)  from SC_CATALOGOS c  " +
            "inner join SC_PROTOTIPOS sc on  sc.ID_PROTOTIPO =c.ID_PROTOTIPO  " +
            "left join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where p.ID_COMBO=:idCombo AND c.ESTATUS  != (2)")
    Page<DevicesByComboProjection> findBySecondaryAll(@Param("idCombo") Integer idCombo, Pageable pageable);

    @Query(value = "select e.ID_EQUIPO idEquipo, c.CANTIDAD_DISPOSITIVO cantidadDispositivo,e.ID_COMBO idCombo from SC_COMBO_EQUIPO e " +
            "           INNER JOIN SC_CATALOGOS c on e.ID_EQUIPO=ID_CATALOGO " +
            "       where e.ID_COMBO in (:idCombo) " +
            "           AND c.ID_PROTOTIPO=:idPrototipo " +
            "           AND c.ESTATUS =1", nativeQuery = true)
    List<DevicesCountProjection> findAllByIdComboInAndIdPrototipo(@Param("idCombo") List<Integer >idCombo , @Param("idPrototipo") Integer idPrototipo);

    List<ComboEquipoModel> findAllByIdCombo(@Param("idCombo") Integer idCombo);


}

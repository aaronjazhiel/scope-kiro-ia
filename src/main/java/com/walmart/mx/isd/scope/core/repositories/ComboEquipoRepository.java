package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ComboEquipoModel;
import com.walmart.mx.isd.scope.core.model.ComboEquipoProjection;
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
            "c.MODELO_NUMERO_PARTE modelo ," +
            "c.PROVEEDOR," +
            "c.TIPO," +
            "c.RESPONSABLE_TI responsable ," +
            "c.CANTIDAD_DISPOSITIVO cantidad ,   " +
            "p.ID_COMBO idCombo," +
            "p.ID_COMBO_EQUIPO idComboEquipo ," +
            "c.ID_PROTOTIPO as idPrototipo from SC_CATALOGOS c   " +
            "left join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where p.ID_COMBO=:idCombo AND c.ESTATUS  != (2) ", nativeQuery = true,countQuery = "select COUNT(c.ID_CATALOGO) " +
            "from SC_CATALOGOS c " +
            "left join  SC_COMBO_EQUIPO p on p.ID_EQUIPO = c.ID_CATALOGO where p.ID_COMBO=:idCombo AND c.ESTATUS  != (2) ")
    Page<ComboEquipoProjection> findBySecondaryAll(@Param("idCombo") Integer idCombo, Pageable pageable);



    @Query(value = "select * from SC_COMBO_EQUIPO e INNER  JOIN SC_CATALOGOS c   on  e.ID_EQUIPO=ID_CATALOGO where e.ID_COMBO=:idCombo AND c.ID_PROTOTIPO=:idPrototipo AND c.ESTATUS =1", nativeQuery = true)
//    @Query(value = "select  e from ComboEquipoModel   e inner join  ScCatalogosModel p on e.idEquipo = p.idCatalogo where e.idCombo=:idCombo AND p.idPrototipo=:idPrototipo ")
    List<ComboEquipoModel> findAllByIdComboAndIdPtotipo(@Param("idCombo") Integer idCombo,@Param("idPrototipo") Integer idPrototipo);


    List<ComboEquipoModel> findAllByIdCombo(@Param("idCombo") Integer idCombo);


}

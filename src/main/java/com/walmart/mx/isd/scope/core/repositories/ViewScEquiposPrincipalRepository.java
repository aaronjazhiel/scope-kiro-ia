package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ViewscEquiposPrincipalModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ViewScEquiposPrincipalRepository extends JpaRepository<ViewscEquiposPrincipalModel, Long> {

	//@Query("SELECT p FROM ViewscEquiposPrincipalModel p  WHERE p.estatus=1 AND p.idPrototipo = :idPrototipo AND (:descCatalogo IS NULL OR ( CONCAT(p.idCatalogo+''  like %:descCatalogo% OR p.equipo like %:descCatalogo% )) ")
	//Page<ViewscEquiposPrincipalModel> findAllByIdCatalogoLikeOrEquipoAndIdPrototipo(String descCatalogo, Integer idPrototipo, Pageable pageable);//



	@Query("SELECT p FROM ViewscEquiposPrincipalModel p " +
			"WHERE p.estatus = 1 " +
			"AND p.idPrototipo = :idPrototipo " +
			"AND (:descCatalogo IS NULL OR " +
			"(CONCAT(p.idCatalogo, '') LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.equipo LIKE CONCAT('%', :descCatalogo, '%')OR CONCAT(p.tipo, '') LIKE CONCAT('%', :descCatalogo, '%'))" +
			"OR p.ubicacion LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.imagenConfiguracion  LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.opcion  LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.modeloNumeroParte  LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.responsableIt  LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.proveedor  LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.proveedor  LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR p.descripcion  LIKE CONCAT('%', :descCatalogo, '%') " +
			"OR CONCAT(p.cantidadDispositivo, '') LIKE CONCAT('%', :descCatalogo, '%')" +
			"OR CONCAT(p.idTipo, '') LIKE CONCAT('%', :descCatalogo, '%'))" +
			"OR CONCAT(p.estatus, '') LIKE CONCAT('%', :descCatalogo, '%')" +
			"OR CONCAT(p.idPrincipal, '') LIKE CONCAT('%', :descCatalogo, '%')")
	Page<ViewscEquiposPrincipalModel> findAllByIdCatalogoLikeOrEquipoAndIdPrototipo(String descCatalogo, Integer idPrototipo, Pageable pageable);



}








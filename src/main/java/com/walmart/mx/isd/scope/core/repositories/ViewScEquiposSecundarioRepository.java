package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ViewscEquiposPrincipalModel;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposSecundarioModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ViewScEquiposSecundarioRepository extends JpaRepository<ViewscEquiposSecundarioModel, Long> {

	@Query("SELECT p FROM ViewscEquiposSecundarioModel p  WHERE p.estatus=1 AND p.idPrototipo = :idPrototipo AND p.idprincipal=:idPrincipal ")
	Page<ViewscEquiposSecundarioModel> findAllByCatalogSecundario(Integer idPrincipal, Integer idPrototipo, Pageable pageable);

}








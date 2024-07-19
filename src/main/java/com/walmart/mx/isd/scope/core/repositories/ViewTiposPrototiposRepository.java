package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ViewTiposPrototiposRepository extends JpaRepository<ViewTipoPrototipoModel, Long>{
    @Query(value="SELECT ID_TIPO,ID_PROTOTIPO,NOMBRE FROM SC_TIPO_PROTOTIPO  WHERE  ID_PROTOTIPO = :idPrototipo",nativeQuery = true)
    Page<ViewTipoPrototipoModel> findByIdPrototipo(@Param("idPrototipo") Integer idPrototipo, Pageable pageable);

}



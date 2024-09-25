package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsComboCatalogsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersLayoutsComboCatalogsRepository extends JpaRepository<OrdersLayoutsComboCatalogsModel, Long>{
    OrdersLayoutsComboCatalogsModel findByIdLayouts(Long idLAyaouts);

}
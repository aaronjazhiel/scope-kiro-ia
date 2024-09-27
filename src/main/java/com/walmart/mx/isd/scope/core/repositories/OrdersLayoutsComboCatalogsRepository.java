package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsComboCatalogsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdersLayoutsComboCatalogsRepository extends JpaRepository<OrdersLayoutsComboCatalogsModel, Long>{
    List<OrdersLayoutsComboCatalogsModel> findByIdLayouts(Long idLAyaouts);
    OrdersLayoutsComboCatalogsModel findByIdLayoutsAndIdCombo(Long idLAyaouts,Integer idCombo);

}
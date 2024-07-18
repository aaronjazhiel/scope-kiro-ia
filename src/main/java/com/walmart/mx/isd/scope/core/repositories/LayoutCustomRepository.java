package com.walmart.mx.isd.scope.core.repositories;

import com.walmart.mx.isd.scope.core.dto.LayoutsRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class LayoutCustomRepository {
    @Autowired
    private EntityManager entityManager;
    @Autowired
    Utileria utileria;

    private  String fromClause ;


    public String getFromClause (LayoutsRequest request){

        String CJoin1=" LEFT JOIN ";
        String CJoin4=" INNER JOIN SC_ESTATUS se ON se.ID_ESTATUS = sl.ID_ESTATUS OR solc.ID_ESTATUS = se.ID_ESTATUS ";

        if (request.getProbadoresCatalogo()!=null&&request.getProbadoresCatalogo().booleanValue()==true){
            CJoin1=" INNER JOIN ";
            CJoin4=" INNER JOIN SC_ESTATUS se ON solc.ID_ESTATUS = se.ID_ESTATUS ";
        }

        String fromClause = " FROM SC_LAYOUTS sl " +
                CJoin1+" SC_ORDERS_LAYOUTS_CATALOGS solc ON solc.ID_LAYOUTS = sl.ID_LAYOUTS "+
                "    INNER JOIN  SC_PROTOTIPOS sp ON sl.ID_PROTOTIPO = sp.ID_PROTOTIPO " +
                "    INNER JOIN SC_FORMATOS_NEGOCIO sfn ON sfn.ID_FORMATO = sp.ID_FORMATO " +
                CJoin4;


        return fromClause;
    }
    public enum ORDER_FIELD{
        COMENTARIOS("sl.COMENTARIOS"),
        ULTIMA_MODIFICACION("sl.ULTIMA_MODIFICACION"),
        FECHA_CARGA("UPPER(sl.FECHA_CARGA)"),
        LAYOUT_PDF("sl.LAYOUT_PDF"),
        LAYOUT_CAD("sl.LAYOUT_CAD"),
        ID_PROTOTIPO("UPPER(sl.ID_PROTOTIPO)"),
        ID_LAYOUTS("sl.ID_LAYOUTS"),
        TIPO_SOLICITUD("TIPO_SOLICITUD"),
        ID_ESTATUS("se.ID_ESTATUS"),
        DESC_ESTATUS("DESC_ESTATUS"),
        ESTADO_APROBACION("sl.ESTADO_APROBACION"),
        RECHAZO("UPPER(sl.RECHAZO)"),
        ID_FORMATO("sfn.ID_FORMATO");

        private String columnName;

        public String getColumnName() {
            return this.columnName;
        }

        ORDER_FIELD(String columnName){
            this.columnName = columnName;
        }

        public static ORDER_FIELD getOrderFieldFromRef(String ref){
            Optional<ORDER_FIELD> optOF = Arrays.stream(ORDER_FIELD.values()).filter(x -> x.toString().replace("_","").equals(ref.toUpperCase())).findFirst();
            return optOF.isPresent() ? optOF.get() : null;
        }
    }

    private String getConditionsFromExample(LayoutsRequest request){
        String result = "";
        List<String> conditions = new ArrayList<>();
        if(utileria.isGreaterThanZero(request.getIdFormato())){
            conditions.add(ORDER_FIELD.ID_FORMATO.getColumnName() + " = :idFormato");
        }
        if(utileria.isGreaterThanZero(request.getIdLayouts())){
            conditions.add(ORDER_FIELD.ID_LAYOUTS.getColumnName() + " = :layoutsID");
        }
        if(utileria.isGreaterThanZero(request.getEstado())){
            conditions.add(ORDER_FIELD.ID_ESTATUS.getColumnName() + " = :idEstatus");
        }


        if(!conditions.isEmpty()){
            result += " WHERE " +  conditions.stream().collect(Collectors.joining(" AND "));
        }

        return result;
    }
    private Query setParametersFromExample(LayoutsRequest request, Query query){
        if(utileria.isGreaterThanZero(request.getIdFormato())){
            query.setParameter("idFormato", request.getIdFormato());
        }
        if(utileria.isGreaterThanZero(request.getIdLayouts())){
            query.setParameter("contractNum", request.getIdLayouts());
        }

        if(utileria.isGreaterThanZero(request.getEstado())){
            query.setParameter("idEstatus", request.getEstado());
        }

        return query;
    }

    public List<LayoutsModel> findAllByExample(LayoutsRequest request, PageParams pageParams) throws Exception {
        fromClause =this.getFromClause(request);

        ORDER_FIELD orderField = ORDER_FIELD.ID_LAYOUTS;
//        if (utileria.isNotBlankString(pageParams.getSort())){
//            orderField = ORDER_FIELD.getOrderFieldFromRef(pageParams.getSort());
//            if(orderField == null){
//                throw new Exception("Campo de ordenamiento invalido");
//            }
//        }else{
//            orderField = ORDER_FIELD.ID_LAYOUTS;
//        }

        Sort.Direction sortDir = Sort.Direction.DESC;
//        if (pageParams.getSortDir() == null){
//            sortDir = Sort.Direction.DESC;
//        }else{
//            sortDir = pageParams.getSortDir();
//        }

        String condicion ="sl.COMENTARIOS, CASE WHEN solc.ID_ESTATUS IS NULL THEN 'LAYOUT' ELSE 'SCOPE' END AS TIPO_SOLICITUD, " +
                "CASE WHEN solc.ID_ESTATUS IS NULL THEN sl.ID_ESTATUS  ELSE solc.ID_ESTATUS END AS ID_ESTATUS, '0' DESC_ESTATUS, ";

        if(request.getEstado()!=null&&request.getEstado()==0){
            condicion="'' COMENTARIOS, solc.ID_ESTATUS,  'SCOPE'  AS TIPO_SOLICITUD, se.DESC_ESTATUS,";
        }

        if(request.getProbadoresCatalogo()!=null&&request.getProbadoresCatalogo().booleanValue()==true){
            condicion=" se.ID_ESTATUS ,se.DESC_ESTATUS,  'SCOPE' AS TIPO_SOLICITUD , '' COMENTARIOS,  ";
        }

        String queryClause = "SELECT DISTINCT  sl.ID_LAYOUTS,sl.ID_PROTOTIPO ,sl.LAYOUT_CAD, " +
                " sl.LAYOUT_PDF,sl.FECHA_CARGA, sl.ULTIMA_MODIFICACION," +condicion+" sl.FLUJO_APROBACION, sl.ESTADO_APROBACION, sl.RECHAZO " + fromClause + this.getConditionsFromExample(request) +
                " ORDER BY " + orderField.getColumnName() + " " + sortDir.name() ;

        System.out.println("queryClause   todo  :"+queryClause);
        Query query = entityManager.createNativeQuery(queryClause, LayoutsModel.class);
        query = this.setParametersFromExample(request, query);
        List response = query.setFirstResult(pageParams.getPageNumber() * pageParams.getPageSize())
                .setMaxResults(pageParams.getPageSize())
                .getResultList();

        return response;
    }

    public  Integer countAllByExample(LayoutsRequest request){
        fromClause =this.getFromClause(request);

        String conditions = this.getConditionsFromExample(request);
        String queryClause = "SELECT count( DISTINCT(" + ORDER_FIELD.ID_LAYOUTS.getColumnName() + ")) " + fromClause + conditions;

        System.out.println("queryClause"+queryClause);
        Query query = entityManager.createNativeQuery(queryClause);
        query = this.setParametersFromExample(request, query);

        return (Integer) query.getSingleResult();
    }

}

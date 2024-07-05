package com.walmart.mx.isd.scope.core.dto;

public enum
LayoutSortColumn {
        ID_LAYOUTS("ID_LAYOUTS", "idLayouts"),
        ID_PROTOTIPO("ID_PROTOTIPO", "idPrototipo"),
        LAYOUT_CAD("LAYOUT_CAD", "layoutCad"),
        LAYOUT_PDF("LAYOUT_PDF", "layoutPdf"),
        FECHA_CARGA("FECHA_CARGA", "fechaCarga"),
        ULTIMA_MODIFICACION("ULTIMA_MODIFICACION", "ultimaModificacion"),
        COMENTARIOS("COMENTARIOS", "comentarios"),
        FLUJO_APROBACION("FLUJO_APROBACION", "flujoAprobacion"),
        ESTADO_APROBACION("ESTADO_APROBACION", "estadoAprobacion"),
        RECHAZO("RECHAZO", "rechazo");

        private final String dbColumn;
        private final String sortColumn;

        LayoutSortColumn(String dbColumn, String sortColumn) {
            this.dbColumn = dbColumn;
            this.sortColumn = sortColumn;
        }

        public String getDbColumn() {
            return dbColumn;
        }

        public String getSortColumn() {
            return sortColumn;
        }

        public static LayoutSortColumn fromSortColumn(String sortColumn) {
            for (LayoutSortColumn column : LayoutSortColumn.values()) {
                if (column.getSortColumn().equalsIgnoreCase(sortColumn)) {
                    return column;
                }
            }
            throw new IllegalArgumentException("No enum constant for sort column: " + sortColumn);
        }
    }




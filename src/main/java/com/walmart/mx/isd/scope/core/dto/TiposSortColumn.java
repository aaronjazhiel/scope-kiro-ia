package com.walmart.mx.isd.scope.core.dto;

public enum TiposSortColumn {
    idTipo("ID_TIPO", "idTipo"),
    idPrototipo("ID_PROTOTIPO", "idPrototipo"),
    nombre("NOMBRE", "nombre");

    private final String dbColumn;
    private final String sortColumn;

    TiposSortColumn(String dbColumn, String sortColumn) {
        this.dbColumn = dbColumn;
        this.sortColumn = sortColumn;
    }

    public String getDbColumn() {
        return dbColumn;
    }

    public String getSortColumn() {
        return sortColumn;
    }

    public static TiposSortColumn fromSortColumn(String sortColumn) {
        for (TiposSortColumn column : TiposSortColumn.values()) {
            if (column.getSortColumn().equalsIgnoreCase(sortColumn)) {
                return column;
            }
        }
        throw new IllegalArgumentException("No enum constant for sort column: " + sortColumn);
    }
    }


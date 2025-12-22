package com.data.data.pojos.bodega;

import java.time.LocalDate;

public interface AjusteStockListView {
    // idtrans (BIGINT) -> Long
    Long getIdTrans();

    // nrodocum (INTEGER) -> Integer
    Integer getNroDocum();

    // fechamovimiento (DATE) -> LocalDate
    LocalDate getFechaMovimiento();
}

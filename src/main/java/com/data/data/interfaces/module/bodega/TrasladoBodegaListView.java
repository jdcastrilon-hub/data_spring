package com.data.data.interfaces.module.bodega;

import java.time.LocalDate;

public interface TrasladoBodegaListView {
    // idtrans (BIGINT) -> Long
    Long getIdTrans();

    // nrodocum (INTEGER) -> Integer
    Integer getNroDocum();

    // fechamovimiento (DATE) -> LocalDate
    LocalDate getFechaMovimiento();
}

package com.data.data.controller.module.bodega;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.model.reports.InventarioxBodega;
import com.data.data.pojos.bodega.EmpresaxNegocioxSucursalesxBodegas;
import com.data.data.service.module.bodega.InventarioStock;
import com.data.data.service.reportes.Ireporte_InventarioxBodega;

@RestController
@RequestMapping("/api/bodega/reporteinventario/")
@CrossOrigin(origins = "http://localhost:4200")
public class ReporteInventarioController {

    @Autowired
    private InventarioStock servicio;

    @Autowired
    private Ireporte_InventarioxBodega serviceReporte;

    @GetMapping("filtroEmpresa")
    public List<EmpresaxNegocioxSucursalesxBodegas> filtroEmpresaxnegocios() {
        return servicio.FiltroEmpresa();
    }

    @GetMapping("/inventarioBodegaPage")
    public Page<InventarioxBodega> ListPage(Pageable pageable) {
        System.out.println("page " + pageable.getPageSize());
        return servicio.getDatosInventarioxBodegasPage(pageable);
    }

    @GetMapping("/inventarioBodegaPDFBase")
    public List<InventarioxBodega> getInventarioReportePage() {
        return servicio.getDatosInventarioxBodegas();
    }

    @GetMapping("/inventarioBodegaPDF")
    public ResponseEntity<byte[]> getInventarioReportePDF() {
        try {
            byte[] reportBytes = serviceReporte.exportarReporte("pdf");

            return ResponseEntity.ok()
                    // .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;
                    // filename=inventario.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(reportBytes);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}

package com.data.data.service.reportes;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

// Spring Framework Imports
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.data.model.reports.InventarioxBodega;
import com.data.data.service.module.bodega.InventarioStockImpl;

// JasperReports Imports
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.json.data.JsonDataSource;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class Ireporte_InventarioxBodega {

    @Value("classpath:reports/InventarioxBodega.jrxml")
    private Resource reportResource;

    @Autowired
    private InventarioStockImpl inventarioService;

    @Autowired
    private ObjectMapper objectMapper;

    public byte[] exportarReporte(String format) {
        try {
            System.out.println("exportarReporte");
            // 1. Obtener los datos directamente del servicio (List<ItemReporteDTO>)
            List<InventarioxBodega> datosReporte = inventarioService.getDatosInventarioxBodegas();
            for (InventarioxBodega inventarioxBodega : datosReporte) {
                System.out.println(inventarioxBodega.toString());
            }
            // 2. Compilación del reporte
            JasperReport jasperReport = JasperCompileManager.compileReport(reportResource.getInputStream());

            // 3. Crear el Data Source: Usar JRBeanCollectionDataSource
            // ¡Este objeto acepta directamente tu lista de DTOs!
            String jsonString = objectMapper.writeValueAsString(datosReporte);
            System.out.println("Json");
            System.out.println(jsonString);
            // JRDataSource dataSource = new JRBeanCollectionDataSource(datosReporte);

            ByteArrayInputStream jsonStream = new ByteArrayInputStream(jsonString.getBytes(StandardCharsets.UTF_8));

            JsonDataSource dataSource = new JsonDataSource(jsonStream);
            // 4. Parámetros (si hay)
            // Map<String, Object> parameters = new HashMap<>();
            // parameters.put("titulo", "Reporte de Inventario Semanal");
            //System.out.println("0");
            // 5. Llenado (Filling)
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, dataSource);
            System.out.println("1");
            if ("pdf".equalsIgnoreCase(format)) {
                System.out.println("2");
                return JasperExportManager.exportReportToPdf(jasperPrint);
            }
            return null;
        } catch (Exception ex) {
            System.out.println("Error " + ex.toString());
            return null;
        }
    }

}

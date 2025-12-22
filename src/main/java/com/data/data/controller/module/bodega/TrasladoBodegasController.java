package com.data.data.controller.module.bodega;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.interfaces.module.bodega.TrasladoBodegaListView;
import com.data.data.service.module.bodega.TrasladoBodegaService;

@RestController
@RequestMapping("/api/bodega/trasladobodegas/")
@CrossOrigin(origins = "http://localhost:4200")
public class TrasladoBodegasController {

    @Autowired
    private TrasladoBodegaService servicio;

    @GetMapping("pagenation")
    public Page<TrasladoBodegaListView> ListPage(Pageable pageable) {
        return servicio.listaPaginacion(pageable);
    }

}

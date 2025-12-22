package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.interfaces.module.bodega.TrasladoBodegaListView;
import com.data.data.model.module.bodega.TrasladoBodega;
import com.data.data.model.module.bodega.TrasladoBodegaDetalle;
import com.data.data.repository.module.bodega.TrasladoBodegaRepository;
import com.data.data.service.core.EmpresaServiceImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class TrasladoBodegaServiceImpl implements TrasladoBodegaService {

    @Autowired
    private TrasladoBodegaRepository servicio;

    @Autowired
    private EmpresaServiceImpl servicioEmpresa;

    @PersistenceContext
    private EntityManager entityManager; // Inyección de EntityManager

    @Override
    public List<TrasladoBodega> findAll() {
        return (List<TrasladoBodega>) servicio.findAll();
    }

    @Override
    @Transactional
    public TrasladoBodega save(TrasladoBodega objecto) {
        // Numerador (id_nrodocum_ajustestock) actualizar.
        Integer Nrodocum;
        Nrodocum = servicioEmpresa.NumeradorNextReal("id_nrodocum_trasladobodega").getNext_value().intValue();
        objecto.setNroDocum(Nrodocum);

        if (objecto.getDetalles() != null) {
            for (TrasladoBodegaDetalle detalle : objecto.getDetalles()) {
                detalle.setCabecera(objecto);
            }
        }
        TrasladoBodega objecto_nuevo = this.servicio.save(objecto);

        // Obtener el ID generado
        //Integer idTransGenerado = objecto_nuevo.getIdTrans();
        //this.llamarStoredProcedure(idTransGenerado);
        return objecto_nuevo;
    }

    @Override
    public void deleteById(Integer Id_trans) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<TrasladoBodega> findById(Integer Id_trans) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public Page<TrasladoBodegaListView> listaPaginacion(Pageable pageable) {
        return  servicio.findAllPage(pageable);
    }

}

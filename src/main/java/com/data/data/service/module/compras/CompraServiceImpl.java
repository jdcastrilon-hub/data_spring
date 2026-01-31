package com.data.data.service.module.compras;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.compras.Compra;
import com.data.data.model.module.compras.CompraDetalle;
import com.data.data.repository.module.compras.CompraRepository;
import com.data.data.service.core.EmpresaServiceImpl;

@Service
public class CompraServiceImpl implements CompraService {

    @Autowired
    private CompraRepository servicio;

    @Autowired
    private EmpresaServiceImpl servicioEmpresa;

    @Override
    public List<Compra> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    @Transactional
    public Compra save(Compra objecto) {
        // Numerador (id_nrodocum_ajustestock) actualizar.
        Integer Nrodocum;
        Nrodocum = servicioEmpresa.NumeradorNextReal("id_nrodocum_compra").getNext_value().intValue();
        objecto.setNroDocum(Nrodocum);

        if (objecto.getDetalles() != null) {
            for (CompraDetalle detalle : objecto.getDetalles()) {
                detalle.setCabecera(objecto);
            }
        }
        Compra objecto_nuevo = this.servicio.save(objecto);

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
    public Optional<Compra> findById(Integer Id_trans) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

}

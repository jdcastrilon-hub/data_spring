package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.interfaces.module.bodega.AjusteStockListArticulos;
import com.data.data.model.module.bodega.AjusteStock;
import com.data.data.model.module.bodega.AjusteStockDetalle;
import com.data.data.pojos.bodega.AjusteStockListView;
import com.data.data.repository.module.bodega.AjusteStockRepository;
import com.data.data.service.core.EmpresaServiceImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class AjusteStockServiceImpl implements AjusteStockService {

    @Autowired
    private AjusteStockRepository servicio;

    @Autowired
    private EmpresaServiceImpl servicioEmpresa;

    @PersistenceContext
    private EntityManager entityManager; // Inyección de EntityManager

    @Override
    public List<AjusteStock> findAll() {
        return (List<AjusteStock>) servicio.findAll();
    }

    @Override
    @Transactional
    public AjusteStock save(AjusteStock objecto) {
        // Numerador (id_nrodocum_ajustestock) actualizar.
        Integer Nrodocum;
        Nrodocum=servicioEmpresa.NumeradorNextReal("id_nrodocum_ajustestock").getNext_value().intValue();
        objecto.setNroDocum(Nrodocum);
        
        if (objecto.getDetalles() != null) {
            for (AjusteStockDetalle detalle : objecto.getDetalles()) {
                detalle.setCabecera(objecto);
            }
        }
        AjusteStock objecto_nuevo = this.servicio.save(objecto);

        // Obtener el ID generado
        Integer idTransGenerado = objecto_nuevo.getIdTrans();
        this.llamarStoredProcedure(idTransGenerado);
        return objecto_nuevo;
    }

    @Override
    public void deleteById(Integer Id_trans) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<AjusteStock> findById(Integer Id_trans) {
         return this.servicio.findById(Id_trans);
    }

    private void llamarStoredProcedure(Integer idTrans) {
        // La sentencia CALL de PostgreSQL. 'N' es la operación de Nuevo.
        String sql = "CALL public.sp_stock_impacto_AjusteStock(:operacion, :parm_trans)";

        // Creación y ejecución de la Native Query
        entityManager.createNativeQuery(sql)
                .setParameter("operacion", "N")
                .setParameter("parm_trans", idTrans)
                .executeUpdate();
    }

    @Override
    public List<AjusteStockListView> listaPaginacion() {
        return (List<AjusteStockListView>) servicio.findPaginacion();
    }

    @Override
    public List<AjusteStockListArticulos> findArticulosById(Integer Id_trans) {
        return servicio.findArticulosById(Id_trans);
    }

}

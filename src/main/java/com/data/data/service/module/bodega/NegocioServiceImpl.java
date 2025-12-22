package com.data.data.service.module.bodega;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.bodega.Categorias;
import com.data.data.model.module.bodega.Negocios;
import com.data.data.pojos.bodega.NegocioXCategorias;
import com.data.data.repository.core.NegocioRepository;
import com.data.data.repository.module.bodega.CategoriaRepository;

@Service
public class NegocioServiceImpl implements NegocioService {

    @Autowired
    private NegocioRepository servicio;

    @Autowired
    private CategoriaRepository servicioCategoria;

    @Override
    public List<Negocios> findAll() {
        return (List<Negocios>) servicio.findAll();
    }

    @Override
    @Transactional
    public Negocios save(Negocios objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer id) {
        this.servicio.deleteById(id);
    }

    @Override
    public Optional<Negocios> findById(Integer id) {
        return this.servicio.findById(id);
    }

    @Override
    public List<NegocioXCategorias> negocioxCategorias() {
        List<NegocioXCategorias> listNegocios = new ArrayList<>();
        List<Negocios> negocios = new ArrayList<>();
        // paso 1. cargar todos los negocios del sistema.
        negocios = (List<Negocios>) servicio.findAll();

        for (Negocios negocios2 : negocios) {
            NegocioXCategorias objecto=new NegocioXCategorias();
            objecto.setIdEmpresa(negocios2.getIdEmpresa());
            objecto.setIdNegocio(negocios2.getId());
            objecto.setNegocio(negocios2.getNegocio());
            objecto.setNombreNegocio(negocios2.getNombreNegocio());
            //Carga de categorias x empresa
            List<Categorias> list_categorias=servicioCategoria.findAllxEmpresa(negocios2.getIdEmpresa());
            objecto.setListCategorias(list_categorias);
            listNegocios.add(objecto);
        }

        return listNegocios;
    }

    @Override
    public List<Negocios> findByidEmpresa(Integer idEmpresa) {
        return (List<Negocios>) servicio.findByIdEmpresa(idEmpresa);
    }

}

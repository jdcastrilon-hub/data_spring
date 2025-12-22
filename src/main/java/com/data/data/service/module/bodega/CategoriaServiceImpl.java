package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.bodega.Categorias;
import com.data.data.model.module.bodega.SubCategorias;
import com.data.data.pojos.bodega.CategoriaListView;
import com.data.data.repository.module.bodega.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository servicio;

    // Lista de todas las categorias
    @Override
    public List<Categorias> findAll() {
        return (List<Categorias>) servicio.findAll();
    }

    @Override
    @Transactional
    public Categorias save(Categorias objecto) {
        for (SubCategorias sub : objecto.getSubCategorias()) {
            sub.setCategoria(objecto);
        }
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteBycod_Categoria(Integer id_categoria) {
        this.servicio.deleteById(id_categoria);
    }

    @Override
    public Optional<Categorias> findByCategoria(Integer id_categoria) {
        return this.servicio.findById(id_categoria);
    }

    @Override
    public List<Categorias> findAllxEmpresa(Integer codEmp) {
        return (List<Categorias>) servicio.findAllxEmpresa(codEmp);
    }

    @Override
    public Page<CategoriaListView> findAllPage(Pageable pageable) {
        return (Page<CategoriaListView>) servicio.findAllPage(pageable);
    }

}

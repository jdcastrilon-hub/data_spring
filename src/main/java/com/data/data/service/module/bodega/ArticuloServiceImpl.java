package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.bodega.ArticuloDTO;
import com.data.data.model.module.bodega.Articulos;
import com.data.data.pojos.bodega.ArticuloSearch;
import com.data.data.repository.module.bodega.ArticuloRepository;

@Service
public class ArticuloServiceImpl implements ArticuloService {

    @Autowired
    private ArticuloRepository servicio;

    @Override
    public List<Articulos> findAll() {
        return (List<Articulos>) servicio.findAll();
    }

    @Override
    public List<Articulos> findAllTop100() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllTop100'");
    }

    @Override
    @Transactional
    public Articulos save(Articulos objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteByIdArticulo(Integer IdArticulo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteByIdArticulo'");
    }

    @Override
    public Optional<Articulos> findByArticulo(Integer IdArticulo) {
        System.out.println("llave " + IdArticulo);
        return this.servicio.findById(IdArticulo);
    }

    public Optional<ArticuloDTO> getEdition(Integer articuloId) {
        Optional<Articulos> objectoArticulo = this.servicio.findById(articuloId);
        /* <Categorias> objectoCategoria = this.servicioCategoria.findById(objectoArticulo.get().getCategoriaId());
        List<Categorias> listCategorias = this.servicioCategoria.findAllxEmpresa(objectoArticulo.get().getCodEmp());

        SubCategorias objectoSubCategoria = objectoCategoria.get().getSubCategorias().stream()
                .filter(x -> x.getId() == objectoArticulo.get().getSubCategoriaId())
                .findFirst()
                .orElse(null);
        */
        ArticuloDTO objectoArticuloDTO = new ArticuloDTO();
        objectoArticuloDTO.setId(objectoArticulo.get().getIdCosteo());
        //objectoArticuloDTO.setObjCategoria(objectoCategoria.get());
        //objectoArticuloDTO.setListCategorias(listCategorias);
        //objectoArticuloDTO.setSubCategoria(objectoSubCategoria);

        return Optional.of(objectoArticuloDTO);
    }

    @Override
    public List<ArticuloSearch> findArticulosByQuery(String query) {
       return (List<ArticuloSearch>) servicio.findArticulosByQuery(query);
    }

}

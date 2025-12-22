package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import com.data.data.model.module.bodega.Negocios;
import com.data.data.pojos.bodega.NegocioXCategorias;

public interface NegocioService {

   // Lista Completa
   List<Negocios> findAll();

   // Guardar y editar
   Negocios save(Negocios objecto);

   // Eliminar por llaves
   void deleteById(Integer id);

   // Buscar por llaves
   Optional<Negocios> findById(Integer id);

   // Lista Negocios x Categorias
   List<NegocioXCategorias> negocioxCategorias();

   // Lista Negociod x Empresa
   List<Negocios> findByidEmpresa(Integer idEmpresa);
}

package com.data.data.service.core;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;

import com.data.data.model.core.Usuarios;

public interface UsuarioService {

    //Lista Completa
    List<Usuarios> findAll();

    //Lista ordenada de mayor a menor , con top 100
    List<Usuarios> findAllTop100();

    //Guardar y editar registros
    Usuarios save (Usuarios objecto);

    //Buscar Categoria por llaves
    Optional<Usuarios> findByID(String usuario);   

    //Elimninar Categoria
    void deleteByUsurio(String usuario);

    //Buscar Categoria por codigo o nombre
    List<Usuarios> findAlllike(String usuario);

    //login
    Usuarios login (String usuario,String clave);

    //login JWT
    UserDetails loadUserByUsername(String username);
}

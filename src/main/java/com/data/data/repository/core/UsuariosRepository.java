package com.data.data.repository.core;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.data.data.model.core.Usuarios;

@Repository
public interface UsuariosRepository extends  JpaRepository<Usuarios,String>{
    
     @Query("SELECT a FROM Usuarios a ORDER BY a.fechaMod DESC limit 100")
    List<Usuarios> findAllTop100();

    @Query("SELECT a FROM Usuarios a where  a.usuario like CONCAT('%', :valor, '%') ")
    List<Usuarios> findAllPorLike(@Param("valor") String valor);

    @Query("SELECT a FROM Usuarios a where  a.usuario=:user and a.passowrd=:clave")
    Usuarios login(@Param("user") String user,@Param("clave") String clave);

}

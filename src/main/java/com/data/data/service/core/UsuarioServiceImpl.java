package com.data.data.service.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.data.data.model.core.Usuarios;
import com.data.data.repository.core.UsuariosRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService , UserDetailsService {

    @Autowired
    private UsuariosRepository servicio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<Usuarios> findAll() {
        return (List<Usuarios>) servicio.findAll();
    }

    @Override
    public List<Usuarios> findAllTop100() {
        return (List<Usuarios>) servicio.findAllTop100();
    }

    @Override
    public Usuarios save(Usuarios objecto) {
        String encryptedPassword = passwordEncoder.encode(objecto.getPassowrd());
        objecto.setPassowrd(encryptedPassword);
        return servicio.save(objecto);
    }

    @Override
    public Optional<Usuarios> findByID(String usuario) {
        return this.servicio.findById(usuario);
    }

    @Override
    public void deleteByUsurio(String usuario) {
        servicio.deleteById(usuario);
    }

    @Override
    public List<Usuarios> findAlllike(String valor) {
        return (List<Usuarios>) servicio.findAllPorLike(valor);
    }

    @Override
    public Usuarios login(String usuario, String clave) {
        return this.servicio.login(usuario, clave);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Usuarios> usuarioOpt = servicio.findById(username);

        if (usuarioOpt.isEmpty()) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        Usuarios usuario = usuarioOpt.get();

        // Aquí puedes agregar roles si los tienes: Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"))
        return new User(usuario.getUsuario(), usuario.getPassowrd(), new ArrayList<>());
    }

}

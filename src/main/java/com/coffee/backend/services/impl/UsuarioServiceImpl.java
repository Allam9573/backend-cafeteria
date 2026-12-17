package com.coffee.backend.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.coffee.backend.dto.CoffeePointRequest;
import com.coffee.backend.dto.UsuarioRequest;
import com.coffee.backend.dto.UsuarioResponse;
import com.coffee.backend.models.Usuario;
import com.coffee.backend.repository.UsuarioRepository;
import com.coffee.backend.services.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UsuarioResponse crearUsuario(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setCorreo(request.getCorreo());
        usuario.setTelefono(request.getTelefono());
        usuario.setCoffeePoints(5000);
        Usuario usuarioSaved = this.usuarioRepository.save(usuario);
        return convertResponse(usuarioSaved);
    }

    @Override
    public List<UsuarioResponse> listarUsuarios() {
        return this.usuarioRepository.findByActivoTrue().stream().map(this::convertResponse).toList();
    }

    @Override
    public UsuarioResponse actualizarUsuario(Long id, UsuarioRequest request) {
        Usuario usuario = this.usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            usuario.setNombre(request.getNombre());
            usuario.setCorreo(request.getCorreo());
            usuario.setTelefono(request.getTelefono());
            usuario.setContrasenia(request.getContrasenia());
            Usuario usuarioActualizado = this.usuarioRepository.save(usuario);
            return convertResponse(usuarioActualizado);
        } else {
            return null;
        }
    }

    @Override
    public UsuarioResponse actualizarCoffeePoints(Long id, CoffeePointRequest request) {
        Usuario usuario = this.usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            usuario.setCoffeePoints(usuario.getCoffeePoints() + request.getCoffeePoints());
            Usuario usuarioActualizado = this.usuarioRepository.save(usuario);
            return convertResponse(usuarioActualizado);
        }
        return null;
    }

    @Override
    public boolean eliminarUsuario(Long id) {
        Usuario usuario = this.usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            usuario.setActivo(false);
            this.usuarioRepository.save(usuario);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public UsuarioResponse restaurarUsuario(Long id) {
        Usuario usuario = this.usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            usuario.setActivo(true);
            Usuario usuarioRestaurado = this.usuarioRepository.save(usuario);
            return convertResponse(usuarioRestaurado);
        } else {
            return null;
        }
    }

    @Override
    public UsuarioResponse buscarUsuario(Long id) {
        return this.usuarioRepository.findById(id).map(this::convertResponse).orElse(null);
    }

    private UsuarioResponse convertResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getUsuarioId(), usuario.getNombre(), usuario.getCorreo(),
                usuario.getTelefono(), usuario.getCoffeePoints());
    }

}

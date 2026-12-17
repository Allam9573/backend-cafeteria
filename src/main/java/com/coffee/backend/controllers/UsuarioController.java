package com.coffee.backend.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coffee.backend.dto.CoffeePointRequest;
import com.coffee.backend.dto.UsuarioRequest;
import com.coffee.backend.dto.UsuarioResponse;
import com.coffee.backend.services.UsuarioService;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios() {
        List<UsuarioResponse> usuarios = this.usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> crearUsuario(@RequestBody UsuarioRequest request) {
        UsuarioResponse usuarioCreado = this.usuarioService.crearUsuario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCreado);

    }

    @PutMapping
    public ResponseEntity<UsuarioResponse> actualizarUsuario(@PathVariable Long id,
            @RequestBody UsuarioRequest request) {
        UsuarioResponse usuario = this.usuarioService.actualizarUsuario(id, request);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/c/{usuarioId}")
    public ResponseEntity<UsuarioResponse> actualizarCoffeePoints(@PathVariable Long usuarioId,
            @RequestBody CoffeePointRequest request) {
        UsuarioResponse usuario = this.usuarioService.actualizarCoffeePoints(usuarioId, request);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<UsuarioResponse> buscarUsuario(@PathVariable Long usuarioId) {
        UsuarioResponse usuario = this.usuarioService.buscarUsuario(usuarioId);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@RequestBody Long id) {
        boolean eliminado = this.usuarioService.eliminarUsuario(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/r/{id}")
    public ResponseEntity<UsuarioResponse> resturarUsuario(@PathVariable Long id) {
        UsuarioResponse usuario = this.usuarioService.restaurarUsuario(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}

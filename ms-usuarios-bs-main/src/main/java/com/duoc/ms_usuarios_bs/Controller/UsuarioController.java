package com.duoc.ms_usuarios_bs.Controller;

import com.duoc.ms_usuarios_bs.Model.UsuarioDto;
import com.duoc.ms_usuarios_bs.Service.UsuarioService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/bs/usuarios")

public class UsuarioController {

    @Autowired
    private UsuarioService usuarioBsService;

    @PostMapping
    public ResponseEntity<UsuarioDto> registrar(@RequestBody UsuarioDto usuarioDto) {
        log.info("[BS-CONTROLLER] Recibida solicitud de registro para: {}", usuarioDto.getEmail());
        UsuarioDto guardado = usuarioBsService.registrarUsuario(usuarioDto);
        return ResponseEntity.ok(guardado);
    }
    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listar() {
        log.info("[BS-CONTROLLER] Recibida solicitud para listar todos los usuarios.");
        return ResponseEntity.ok(usuarioBsService.obtenerTodosLosUsuarios());
    }
    @GetMapping("/validar-chica/{id}")
    public ResponseEntity<Boolean> validarChicaActiva(@PathVariable Long id) {
        log.info("[BS-CONTROLLER] Catálogo está consultando validación para ID: {}", id);
        boolean esValida = usuarioBsService.esChicaActiva(id);
        return ResponseEntity.ok(esValida);
    }
}
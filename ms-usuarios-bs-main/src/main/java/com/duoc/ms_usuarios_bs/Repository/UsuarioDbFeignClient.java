package com.duoc.ms_usuarios_bs.Repository;

import com.duoc.ms_usuarios_bs.Model.UsuarioDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "ms-usuarios-db", url = "http://localhost:8182/db/usuarios")
public interface UsuarioDbFeignClient {

    @PostMapping
    ResponseEntity<UsuarioDto> crearUsuario(@RequestBody UsuarioDto usuario);

    @GetMapping
    ResponseEntity<List<UsuarioDto>> listarTodos();

    @GetMapping("/validar-chica/{id}")
    ResponseEntity<Boolean> verificarChicaActiva(@PathVariable("id") Long id);
}
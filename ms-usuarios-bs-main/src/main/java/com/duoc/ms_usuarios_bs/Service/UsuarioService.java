package com.duoc.ms_usuarios_bs.Service;

import com.duoc.ms_usuarios_bs.Model.UsuarioDto;
import com.duoc.ms_usuarios_bs.Repository.UsuarioDbFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
public class UsuarioService {
    @Autowired
    private UsuarioDbFeignClient usuarioDbFeignClient;

    public UsuarioDto registrarUsuario(UsuarioDto usuarioDto) {
        log.info("[BS-SERVICE] Procesando registro para el usuario: {}",
                usuarioDto.getEmail());
        // Aquí podrías agregar lógica de negocio en el futuro (ej: validar formato de correo)
        return usuarioDbFeignClient.crearUsuario(usuarioDto).getBody();
    }

    public List<UsuarioDto> obtenerTodosLosUsuarios() {
        log.info("[BS-SERVICE] Solicitando lista de usuarios a la capa de datos.");
        return usuarioDbFeignClient.listarTodos().getBody();
    }
    public boolean esChicaActiva(Long id) {
        log.info("[BS-SERVICE] Validando negocio horizontal para ID: {}", id);
        try {
            Boolean respuesta = usuarioDbFeignClient.verificarChicaActiva(id).getBody();
            return respuesta != null && respuesta;
        } catch (Exception e) {
            log.error("[BS-SERVICE] Error al conectar con ms-usuarios-db para validar ID: {}", id, e);
            return false;
        }
    }


}
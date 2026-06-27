package com.duoc.ms_usuarios_bs.Model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UsuarioDto {
    private Long id;
    private String email;
    private String contrasena;
    private String nombreCompleto;
    private String telefono;
    private String rol;    // "CHICA" o "COMPRADOR"
    private String estado; // "ACTIVO" o "INACTIVO"
}
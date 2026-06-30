package com.example.PaseoAPP.servicios;

import com.example.PaseoAPP.dtos.UsuarioDTO;
import com.example.PaseoAPP.modelos.Usuario;

import java.util.List;
import java.util.UUID;

public interface IUsuarioServicio {
    UsuarioDTO guardarUsuarioEnBd(Usuario datos);
    UsuarioDTO modificarUsuarioEnBd(Usuario datos, UUID id);
    List<UsuarioDTO> buscarUsuariosEnBd();
    void eliminarUsuarioEnBd(UUID id);
}

package com.example.PaseoAPP.servicios.serviciosImpl;

import com.example.PaseoAPP.dtos.UsuarioDTO;
import com.example.PaseoAPP.mapeadores.IMapaUsuario;
import com.example.PaseoAPP.modelos.Usuario;
import com.example.PaseoAPP.repositorios.IRepositorioUsuario;
import com.example.PaseoAPP.servicios.IUsuarioServicio;
import com.example.PaseoAPP.validadores.IValidadorUsuario;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioServicioImpl implements IUsuarioServicio {
    private final IMapaUsuario mapaUsuario;
    private final IRepositorioUsuario repositorioUsuario;
    private final IValidadorUsuario validadorUsuario;

    public UsuarioServicioImpl(IMapaUsuario mapaUsuario, IRepositorioUsuario repositorioUsuario, IValidadorUsuario validadorUsuario) {
        this.mapaUsuario = mapaUsuario;
        this.repositorioUsuario = repositorioUsuario;
        this.validadorUsuario = validadorUsuario;
    }

    @Override
    public UsuarioDTO guardarUsuarioEnBd(Usuario datos) {
        this.validadorUsuario.validarUsuario(datos);
        Usuario usuarioGuardar=this.repositorioUsuario.save(datos);
        return this.mapaUsuario.convertir_modelo_a_dto(usuarioGuardar);
    }

    @Override
    public UsuarioDTO modificarUsuarioEnBd(Usuario datos, UUID id) {

        //Buscando que el usuario exista en BD
        Optional<Usuario> usuarioQueEstoyBuscando=this.repositorioUsuario.findById(id);
        if(usuarioQueEstoyBuscando.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuario no encontrado");
        }
        Usuario usuarioQueEncontre=usuarioQueEstoyBuscando.get();
        this.validadorUsuario.validarModificacionUsuario(datos);
        usuarioQueEncontre.setNombres(datos.getNombres());
        Usuario usuarioModificado=this.repositorioUsuario.save(usuarioQueEncontre);
        return this.mapaUsuario.convertir_modelo_a_dto(usuarioModificado);
    }

    @Override
    public List<UsuarioDTO> buscarUsuariosEnBd() {
        List<Usuario> usuariosEncontrados=this.repositorioUsuario.findAll();
        return this.mapaUsuario.convertir_lista_de_modelo_a_lista_de_dto(usuariosEncontrados);
    }

    @Override
    public void eliminarUsuarioEnBd(UUID id) {
        Optional<Usuario> usuarioQueEstoyBuscando=this.repositorioUsuario.findById(id);
        if(usuarioQueEstoyBuscando.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"usuario no encontrado");
        }
        this.repositorioUsuario.deleteById(id);
    }
}

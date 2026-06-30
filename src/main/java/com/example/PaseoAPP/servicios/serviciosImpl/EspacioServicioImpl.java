package com.example.PaseoAPP.servicios.serviciosImpl;

import com.example.PaseoAPP.dtos.EspacioDTO;
import com.example.PaseoAPP.mapeadores.IMapaEspacio;
import com.example.PaseoAPP.modelos.Espacio;
import com.example.PaseoAPP.repositorios.IRepositorioEspacio;
import com.example.PaseoAPP.servicios.IEspacioServicio;
import com.example.PaseoAPP.validadores.IValidadorEspacio;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EspacioServicioImpl implements IEspacioServicio {

    private final IRepositorioEspacio repositorioEspacio;
    private final IMapaEspacio mapaEspacio;
    private final IValidadorEspacio validador;

    public EspacioServicioImpl(IRepositorioEspacio repositorioEspacio, IMapaEspacio mapaEspacio, IValidadorEspacio validador) {
        this.repositorioEspacio = repositorioEspacio;
        this.mapaEspacio = mapaEspacio;
        this.validador = validador;
    }

    @Override
    public EspacioDTO guardarEspacioEnBD(Espacio datos) {
        this.validador.validarEspacio(datos);

        Espacio espacioGuardado = this.repositorioEspacio.save(datos);
        return this.mapaEspacio.convertir_modelo_a_dto(espacioGuardado);
    }

    @Override
    public EspacioDTO modificarEspacioEnBD(Espacio datos, UUID id) {
        Optional<Espacio> espacio_que_estoy_buscando = this.repositorioEspacio.findById(id);
        if(espacio_que_estoy_buscando.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El espacio que quieres editar, no existe en BD");
        }

        Espacio espacio_que_encontre = espacio_que_estoy_buscando.get();
        this.validador.validarModificacionEspacio(datos);

        espacio_que_encontre.setNombre(datos.getNombre());
        espacio_que_encontre.setDescripcion(datos.getDescripcion());
        espacio_que_encontre.setFoto(datos.getFoto());
        espacio_que_encontre.setAforo(datos.getAforo());

        Espacio espacioModificado = this.repositorioEspacio.save(espacio_que_encontre);
        return this.mapaEspacio.convertir_modelo_a_dto(espacioModificado);
    }

    @Override
    public void eliminarEspacioEnBD(UUID id) {
        Optional<Espacio> espacio_que_estoy_buscando = this.repositorioEspacio.findById(id);
        if(espacio_que_estoy_buscando.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El espacio que quieres eliminar, no existe en BD");
        }
        this.repositorioEspacio.deleteById(id);
    }

    @Override
    public List<EspacioDTO> buscarEspaciosEnBD() {
        List<Espacio> espaciosEnBD = this.repositorioEspacio.findAll();
        return this.mapaEspacio.convertir_lista_de_modelo_a_lista_de_dto(espaciosEnBD);
    }
}

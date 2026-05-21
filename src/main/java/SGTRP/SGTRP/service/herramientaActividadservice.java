package SGTRP.SGTRP.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SGTRP.SGTRP.modelo.herramientaActividad;
import SGTRP.SGTRP.repository.herramientaActividadrepository;

@Service
public class herramientaActividadservice {

    @Autowired
    private herramientaActividadrepository repository;

    public List<herramientaActividad> obtenerTodos() {
        return repository.findAll();
    }

    public herramientaActividad guardar(herramientaActividad herramientaActividad) {
        return repository.save(herramientaActividad);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

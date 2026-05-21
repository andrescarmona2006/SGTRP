package SGTRP.SGTRP.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SGTRP.SGTRP.modelo.herramientaActividad;
import SGTRP.SGTRP.service.herramientaActividadservice;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/herramientaActividades")
public class herramientaActividadcontroller {

    @Autowired
    private herramientaActividadservice service;

    @GetMapping
    public List<herramientaActividad> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public herramientaActividad guardar(@RequestBody herramientaActividad herramientaActividad) {
        return service.guardar(herramientaActividad);
    }

    @PutMapping("/{id}")
    public herramientaActividad actualizar(@PathVariable Long id, @RequestBody herramientaActividad herramientaActividad) {
        herramientaActividad.setId(id);
        return service.guardar(herramientaActividad);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

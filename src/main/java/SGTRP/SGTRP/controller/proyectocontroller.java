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

import SGTRP.SGTRP.modelo.proyecto;
import SGTRP.SGTRP.service.proyectoservice;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/proyectos")
public class proyectocontroller {

    @Autowired
    private proyectoservice service;

    @GetMapping
    public List<proyecto> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public proyecto guardar(@RequestBody proyecto proyecto) {
        return service.guardar(proyecto);
    }

    @PutMapping("/{id}")
    public proyecto actualizar(@PathVariable Long id, @RequestBody proyecto proyecto) {
        proyecto.setId(id);
        return service.guardar(proyecto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

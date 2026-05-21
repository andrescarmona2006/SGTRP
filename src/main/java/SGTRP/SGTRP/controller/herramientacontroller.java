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

import SGTRP.SGTRP.modelo.herramienta;
import SGTRP.SGTRP.service.herramientaservice;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/herramientas")
public class herramientacontroller {

    @Autowired
    private herramientaservice service;

    @GetMapping
    public List<herramienta> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public herramienta guardar(@RequestBody herramienta herramienta) {
        return service.guardar(herramienta);
    }

    @PutMapping("/{id}")
    public herramienta actualizar(@PathVariable Long id, @RequestBody herramienta herramienta) {
        herramienta.setId(id);
        return service.guardar(herramienta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

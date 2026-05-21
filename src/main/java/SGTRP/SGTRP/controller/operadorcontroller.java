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

import SGTRP.SGTRP.modelo.operador;
import SGTRP.SGTRP.service.operadorservice;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/operadores")
public class operadorcontroller {

    @Autowired
    private operadorservice service;

    @GetMapping
    public List<operador> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public operador guardar(@RequestBody operador operador) {
        return service.guardar(operador);
    }

    @PutMapping("/{id}")
    public operador actualizar(@PathVariable Long id, @RequestBody operador operador) {
        operador.setId(id);
        return service.guardar(operador);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

package com.felipe.FixNowPrueba.controller;


import com.felipe.FixNowPrueba.model.Estado;
import com.felipe.FixNowPrueba.model.Incidencia;
import com.felipe.FixNowPrueba.repository.IncidenciaRepository;
import com.felipe.FixNowPrueba.service.IncidenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/incidencias")
public class IncidenciaController {

    @Autowired
    private IncidenciaService incidenciaService;

    //GET TODOS
    @GetMapping
    public ResponseEntity<List<Incidencia>> buscarTodos() {
        return new ResponseEntity<>(incidenciaService.listarTodas(), HttpStatus.OK);

    }

    //POST (CREAR)
    @PostMapping
    public ResponseEntity<Incidencia> crear(@RequestBody Incidencia incidencia) {
        Incidencia nuevaIncidencia = incidenciaService.crear(incidencia);
        return new ResponseEntity<>(nuevaIncidencia, HttpStatus.CREATED);
    }

    //GET POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Incidencia> buscarPorId(@PathVariable Long id) {
        Incidencia incidencia = incidenciaService.buscarPorId(id);
        if (incidencia != null) {
            return new ResponseEntity<>(incidencia, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    //PUT (ACTUALIZAR)
    @PutMapping("/{id}")
    public ResponseEntity<Incidencia> actualizar(@PathVariable Long id, @RequestBody Incidencia incidencia) {
        Incidencia actualizada = incidenciaService.actualizar(id, incidencia);

        if (actualizada != null) {
            return new ResponseEntity<>(actualizada, HttpStatus.OK);

        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    //DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        incidenciaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    //GET POR ESTADO
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Incidencia>> buscarPorEstado(@PathVariable Estado estado) {
        List<Incidencia> filtradas = incidenciaService.buscarPorEstado(estado);
        return new ResponseEntity<>(filtradas, HttpStatus.OK);

    }
}
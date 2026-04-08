package com.felipe.FixNowPrueba.repository;

import com.felipe.FixNowPrueba.model.Estado;
import com.felipe.FixNowPrueba.model.Incidencia;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class IncidenciaRepository {

    private final Map<Long, Incidencia> incidencias = new HashMap<>();

    private Long contadorId = 1L;



public Incidencia buscarPorId(Long id){ //buscar por id
    return incidencias.get(id);
}


public Incidencia guardar(Incidencia incidencia) {
    incidencia.setId(contadorId++);
    incidencias.put(incidencia.getId(), incidencia);
    return incidencia; //guarda los datos

}


public List<Incidencia> buscarTodos(){ //lista_TODO
    return new ArrayList<>(incidencias.values());
}


public Incidencia actualizar(Incidencia incidencia){
    incidencias.put(incidencia.getId(), incidencia); //actualiza
    return incidencia;
}


public Incidencia eliminar(Long id){
    return incidencias.remove(id);
}


public List<Incidencia> buscarPorEstado(Estado estado){
    return incidencias.values().stream()
            .filter(i -> i.getEstado() == estado)
            .collect(Collectors.toList());
}

}

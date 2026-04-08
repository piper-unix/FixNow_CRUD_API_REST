package com.felipe.FixNowPrueba.service;

import com.felipe.FixNowPrueba.model.Estado;
import com.felipe.FixNowPrueba.model.Incidencia;
import com.felipe.FixNowPrueba.repository.IncidenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class IncidenciaService {

    @Autowired
    private IncidenciaRepository incidenciaRepository;

    //CREAR
    public Incidencia crear(Incidencia incidencia) {
        incidencia.setFechaRegistro(LocalDate.now()); //asignar fecha Automaticamente
        return incidenciaRepository.guardar(incidencia); // delegar al repository que guarde los datos
    }

    //BUSCAR TODOS
    public List<Incidencia> listarTodas(){
        return incidenciaRepository.buscarTodos();
    }

    //BUSCAR POR ID
    public Incidencia buscarPorId(Long id){
        return incidenciaRepository.buscarPorId(id);

    }

    //ACTUALIZAR
    public Incidencia actualizar(Long id, Incidencia incidenciaActualizada) {
    Incidencia incidenciaExistente = incidenciaRepository.buscarPorId(id);
    if (incidenciaExistente != null) {
        incidenciaActualizada.setId(id);
        incidenciaActualizada.setFechaRegistro(incidenciaExistente.getFechaRegistro());
        return incidenciaRepository.actualizar(incidenciaActualizada);
    }
    return null;
    }

    //ELIMINAR
    public Incidencia eliminar(Long id){
        return incidenciaRepository.eliminar(id);
    }

    //BUSCAR POR ESTADO
    public List<Incidencia> buscarPorEstado(Estado estado){
        return incidenciaRepository.buscarPorEstado(estado);
    }
}

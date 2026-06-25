package com.hotel.habitaciones.service;

import com.hotel.habitaciones.model.Habitacion;
import com.hotel.habitaciones.repository.HabitacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitacionService {

    private final HabitacionRepository repository;

    public List<Habitacion> listarTodas() {
        return repository.findAll();
    }

    public List<Habitacion> listarDisponibles() {
        return repository.findByDisponibleTrue();
    }

    public Habitacion buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada con id: " + id));
    }

    public Habitacion guardar(Habitacion habitacion) {
        return repository.save(habitacion);
    }

    public Habitacion actualizarDisponibilidad(Long id, boolean disponible) {
        Habitacion h = buscarPorId(id);
        h.setDisponible(disponible);
        return repository.save(h);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

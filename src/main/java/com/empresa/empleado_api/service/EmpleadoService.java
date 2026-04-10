package com.empresa.empleado_api.service;

import com.empresa.empleado_api.model.Empleado;
import com.empresa.empleado_api.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public Map<String, Object> guardarEmpleado(Empleado empleado) {

        // Validar que sea mayor de edad
        LocalDate hoy = LocalDate.now();
        Period edad = Period.between(empleado.getFechaNacimiento(), hoy);

        if (edad.getYears() < 18) {
            throw new IllegalArgumentException("El empleado debe ser mayor de edad");
        }

        // Guardar en base de datos
        empleadoRepository.save(empleado);

        // Calcular edad actual
        String edadTexto = edad.getYears() + " años, " 
                         + edad.getMonths() + " meses y " 
                         + edad.getDays() + " días";

        // Calcular tiempo de vinculación
        Period vinculacion = Period.between(empleado.getFechaVinculacion(), hoy);
        String vinculacionTexto = vinculacion.getYears() + " años y " 
                                + vinculacion.getMonths() + " meses";

        // Armar respuesta
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("id", empleado.getId());
        respuesta.put("nombres", empleado.getNombres());
        respuesta.put("apellidos", empleado.getApellidos());
        respuesta.put("tipoDocumento", empleado.getTipoDocumento());
        respuesta.put("numeroDocumento", empleado.getNumeroDocumento());
        respuesta.put("fechaNacimiento", empleado.getFechaNacimiento());
        respuesta.put("fechaVinculacion", empleado.getFechaVinculacion());
        respuesta.put("cargo", empleado.getCargo());
        respuesta.put("salario", empleado.getSalario());
        respuesta.put("edadActual", edadTexto);
        respuesta.put("tiempoVinculacion", vinculacionTexto);

        return respuesta;
    }
}
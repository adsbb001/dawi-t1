package com.cibertec.dawi_t1.services;

import com.cibertec.dawi_t1.dtos.EmpleadoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IEmpleadoService {
    List<EmpleadoDTO> getAllEmpleado();
    EmpleadoDTO getEmpleado(Long id);
    EmpleadoDTO registrarEmpleado(EmpleadoDTO empleadoDTO);
    EmpleadoDTO actualizarEmpleado(Long id,EmpleadoDTO empleadoDTO);
    boolean eliminarEmpleado(Long id);
}

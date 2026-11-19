package com.cibertec.dawi_t1.services;

import com.cibertec.dawi_t1.dtos.EmpleadoDTO;
import com.cibertec.dawi_t1.entity.EmpleadoEntity;
import com.cibertec.dawi_t1.repositories.IEmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpleadoService implements IEmpleadoService{
    private final IEmpleadoRepository iEmpleadoRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<EmpleadoDTO> getAllEmpleado() {
        return iEmpleadoRepository.findAll()
                .stream()
                .map(e->
                        objectMapper.convertValue(e,EmpleadoDTO.class))
                .toList();
    }

    @Override
    public EmpleadoDTO getEmpleado(Long id) {
        Optional<EmpleadoEntity> respuesta = iEmpleadoRepository.findById(id);
        if(respuesta.isPresent()){
            return objectMapper.convertValue(respuesta.get(),EmpleadoDTO.class);
        }
        return null;
    }

    @Override
    public EmpleadoDTO registrarEmpleado(EmpleadoDTO empleadoDTO) {
        empleadoDTO.setId(null);
        EmpleadoEntity empleadoEntity=objectMapper.convertValue(empleadoDTO,EmpleadoEntity.class);
        return objectMapper.convertValue(iEmpleadoRepository.save(empleadoEntity),EmpleadoDTO.class);
    }

    @Override
    public EmpleadoDTO actualizarEmpleado(Long id, EmpleadoDTO empleadoDTO) {
        EmpleadoEntity empleado=iEmpleadoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No existe"));

        empleado.setNombre(empleadoDTO.getNombre());
        empleado.setApellido(empleadoDTO.getApellido());
        empleado.setEmail(empleadoDTO.getEmail());
        empleado.setEspecialidad(empleadoDTO.getEspecialidad());

        EmpleadoEntity actualizado=iEmpleadoRepository.save(empleado);

        return objectMapper.convertValue(actualizado,EmpleadoDTO.class);
    }

    @Override
    public boolean eliminarEmpleado(Long id) {
        if (!iEmpleadoRepository.existsById(id)){
            return false;

        }
        iEmpleadoRepository.deleteById(id);
        return true;
    }
}

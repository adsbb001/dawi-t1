package com.cibertec.dawi_t1.services;

import com.cibertec.dawi_t1.dtos.EmpleadoDTO;
import com.cibertec.dawi_t1.entity.EmpleadoEntity;
import com.cibertec.dawi_t1.repositories.IEmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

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
        Optional<EmpleadoEntity> response = iEmpleadoRepository.findById(id);
        if(response.isPresent()){
            return objectMapper.convertValue(response.get(),EmpleadoDTO.class);
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No se encontro Empleado");
    }

    @Override
    public EmpleadoDTO registrarEmpleado(EmpleadoDTO empleadoDTO) {
        empleadoDTO.setId(null);
        EmpleadoEntity empleadoEntity=objectMapper.convertValue(empleadoDTO,EmpleadoEntity.class);
        return objectMapper.convertValue(iEmpleadoRepository.save(empleadoEntity),EmpleadoDTO.class);
    }

    @Override
    public EmpleadoDTO actualizarEmpleado(Long id, EmpleadoDTO empleadoDTO) {
        /*EmpleadoEntity empleado=iEmpleadoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No existe"));

        empleado.setNombre(empleadoDTO.getNombre());
        empleado.setApellido(empleadoDTO.getApellido());
        empleado.setEmail(empleadoDTO.getEmail());
        empleado.setEspecialidad(empleadoDTO.getEspecialidad());

        EmpleadoEntity actualizado=iEmpleadoRepository.save(empleado);

        return objectMapper.convertValue(actualizado,EmpleadoDTO.class);*/

        // 1. Verificar que exista
        EmpleadoEntity existente = iEmpleadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"No se encontro el empleado con id: " +id));

        // 2. Construir la entidad actualizada con Builder (mismo id)
        EmpleadoEntity empleadoActualizado = EmpleadoEntity.builder()
                .id(existente.getId())
                .nombre(empleadoDTO.getNombre())
                .apellido(empleadoDTO.getApellido())
                .email(empleadoDTO.getEmail())
                .especialidad(empleadoDTO.getEspecialidad())
                .build();

        // 3. Guardar
        EmpleadoEntity guardado = iEmpleadoRepository.save(empleadoActualizado);

        // 4. Devolver el DTO también con Builder
        return EmpleadoDTO.builder()
                .id(guardado.getId())
                .nombre(guardado.getNombre())
                .apellido(guardado.getApellido())
                .email(guardado.getEmail())
                .especialidad(guardado.getEspecialidad())
                .build();

    }

    @Override
    public void eliminarEmpleado(Long id) {
        if (!iEmpleadoRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No se encontroel empleado con id: "+id);
        }
        iEmpleadoRepository.deleteById(id);
    }
}

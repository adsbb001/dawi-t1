package com.cibertec.dawi_t1.controllers;

import com.cibertec.dawi_t1.dtos.EmpleadoDTO;
import com.cibertec.dawi_t1.services.IEmpleadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class EmpleadoController {

    private final IEmpleadoService iEmpleadoService;

    @GetMapping("/empleados") //200
    public ResponseEntity<List<EmpleadoDTO>> getAllEmpleado(){
        return ResponseEntity.ok(iEmpleadoService.getAllEmpleado());
    }
    @PostMapping("/empleados") //201
    public ResponseEntity<EmpleadoDTO> registrarEmpleado(@Valid @RequestBody EmpleadoDTO empleadoDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(iEmpleadoService.registrarEmpleado(empleadoDTO));
    }

    @GetMapping("/empleados/{id}") //200
    public ResponseEntity<EmpleadoDTO> getEmpleado(@PathVariable Long id){
        return ResponseEntity.ok(iEmpleadoService.getEmpleado(id));
    }

    @PutMapping("/empleados/{id}") //200
    public ResponseEntity<EmpleadoDTO> actualizarEmpleado(@Valid @PathVariable Long id,@RequestBody EmpleadoDTO empleadoDTO){
        return ResponseEntity.ok(iEmpleadoService.actualizarEmpleado(id,empleadoDTO));
    }

    @DeleteMapping("/empleados/{id}") //204
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Long id){
        return iEmpleadoService.eliminarEmpleado(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }


}

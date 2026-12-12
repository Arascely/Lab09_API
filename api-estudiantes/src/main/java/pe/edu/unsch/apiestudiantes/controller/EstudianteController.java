package pe.edu.unsch.apiestudiantes.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.unsch.apiestudiantes.model.Estudiante;
import pe.edu.unsch.apiestudiantes.service.EstudianteService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/estudiantes")
public class EstudianteController {

    private final EstudianteService service;

    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    // POST: Registrar estudiante
    @PostMapping
    public ResponseEntity<Estudiante> registrar(@Valid @RequestBody Estudiante estudiante) {
        Estudiante nuevo = service.registrar(estudiante);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // GET: Listar estudiantes
    @GetMapping
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // GET: Buscar estudiante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // PUT: Actualizar estudiante
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id,
                                                 @Valid @RequestBody Estudiante estudiante) {
        return ResponseEntity.ok(service.actualizar(id, estudiante));
    }

    // GET: Buscar estudiantes por carrera
    @GetMapping("/carrera/{carrera}")
    public ResponseEntity<List<Estudiante>> buscarPorCarrera(@PathVariable String carrera) {
        return ResponseEntity.ok(service.buscarPorCarrera(carrera));
    }

    // DELETE: Eliminar estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
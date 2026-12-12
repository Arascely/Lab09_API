package pe.edu.unsch.apiestudiantes.service;

import org.springframework.stereotype.Service;
import pe.edu.unsch.apiestudiantes.model.Estudiante;
import pe.edu.unsch.apiestudiantes.repository.EstudianteRepository;
import pe.edu.unsch.apiestudiantes.exception.RecursoNoEncontradoException;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository repository;

    public EstudianteService(EstudianteRepository repository) {
        this.repository = repository;
    }

    // Registrar estudiante
    public Estudiante registrar(Estudiante estudiante) {
        return repository.save(estudiante);
    }

    // Listar todos los estudiantes
    public List<Estudiante> listar() {
        return repository.findAll();
    }

    // Buscar estudiante por ID
    public Estudiante buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Estudiante no encontrado con ID: " + id));
    }

    // Buscar estudiantes por carrera
    public List<Estudiante> buscarPorCarrera(String carrera) {
        return repository.findByCarreraIgnoreCase(carrera);
    }

    // Actualizar estudiante
    public Estudiante actualizar(Long id, Estudiante datos) {
        Estudiante estudiante = buscarPorId(id);
        estudiante.setNombres(datos.getNombres());
        estudiante.setApellidos(datos.getApellidos());
        estudiante.setCorreo(datos.getCorreo());
        estudiante.setCarrera(datos.getCarrera());
        estudiante.setCodigoUniversitario(datos.getCodigoUniversitario());
        estudiante.setCiclo(datos.getCiclo());
        estudiante.setEstado(datos.getEstado());
        return repository.save(estudiante);
    }

    // Eliminar estudiante
    public void eliminar(Long id) {
        Estudiante estudiante = buscarPorId(id);
        repository.delete(estudiante);
    }

}
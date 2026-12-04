package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.CrudService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.net.URI;
import java.util.NoSuchElementException;

/**
 * Endpoints CRUD comunes a todos los recursos de la API.
 *
 * @param <T> tipo de objeto de dominio gestionado por el controlador
 */
public abstract class AbstractCrudController<T> {

    protected final CrudService<T> service;

    protected AbstractCrudController(CrudService<T> service) {
        this.service = service;
    }

    @Operation(summary = "Crear un nuevo recurso")
    @PostMapping("")
    public ResponseEntity<Long> crear(@Valid @RequestBody T body) {
        Long id = service.crear(body);
        return ResponseEntity.created(URI.create("/" + id)).body(id);
    }

    @Operation(summary = "Listar todos los recursos")
    @GetMapping("")
    public ResponseEntity<java.util.List<T>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener un recurso por su identificador")
    @GetMapping("/{id}")
    public ResponseEntity<T> leer(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.leer(id).orElseThrow(NoSuchElementException::new));
    }

    @Operation(summary = "Comprobar si existe un recurso por su identificador")
    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> existe(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.existe(id));
    }

    @Operation(summary = "Actualizar un recurso existente")
    @PutMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable("id") Long id, @Valid @RequestBody T body) {
        service.actualizar(id, body);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Eliminar un recurso por su identificador")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PuestoTrabajoServiceTest {

    @Mock
    private CrudRepository<PuestoTrabajo> repository;

    private PuestoTrabajoService service;

    @BeforeEach
    void setUp() {
        service = new PuestoTrabajoService(repository);
    }

    private PuestoTrabajo puesto(String so) {
        return new PuestoTrabajo(so, "23H2", List.of(), "10.0.0.1");
    }

    @Test
    @DisplayName("crear delega en el repositorio y devuelve el id generado")
    void crearDevuelveIdGenerado() {
        PuestoTrabajo puesto = puesto("Windows 11");
        when(repository.crear(puesto)).thenReturn(7L);

        Long id = service.crear(puesto);

        assertEquals(7L, id);
        verify(repository).crear(puesto);
    }

    @Test
    @DisplayName("leer devuelve el puesto cuando existe")
    void leerDevuelvePuestoExistente() {
        when(repository.leer(1L)).thenReturn(Optional.of(puesto("Windows 11")));

        Optional<PuestoTrabajo> resultado = service.leer(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Windows 11", resultado.get().getSistemaOperativo());
    }

    @Test
    @DisplayName("leer devuelve vacío cuando el id no existe")
    void leerDevuelveVacioSiNoExiste() {
        when(repository.leer(99L)).thenReturn(Optional.empty());

        assertFalse(service.leer(99L).isPresent());
    }

    @Test
    @DisplayName("listar devuelve todos los puestos del repositorio")
    void listarDevuelveTodos() {
        when(repository.listar()).thenReturn(List.of(puesto("Windows 11"), puesto("Ubuntu")));

        assertEquals(2, service.listar().size());
    }

    @Test
    @DisplayName("existe devuelve el resultado del repositorio")
    void existeDelegaEnRepositorio() {
        when(repository.existe(1L)).thenReturn(true);

        assertTrue(service.existe(1L));
    }

    @Test
    @DisplayName("actualizar modifica el puesto cuando el id existe")
    void actualizarCuandoExiste() {
        PuestoTrabajo actualizado = puesto("Ubuntu");
        when(repository.existe(1L)).thenReturn(true);

        service.actualizar(1L, actualizado);

        verify(repository).actualizar(1L, actualizado);
    }

    @Test
    @DisplayName("actualizar lanza excepción y no modifica nada si el id no existe")
    void actualizarLanzaSiNoExiste() {
        when(repository.existe(99L)).thenReturn(false);

        assertThrows(NoSuchElementException.class,
                () -> service.actualizar(99L, puesto("Ubuntu")));

        verify(repository, never()).actualizar(any(), any());
    }

    @Test
    @DisplayName("eliminar delega en el repositorio")
    void eliminarDelegaEnRepositorio() {
        service.eliminar(1L);

        verify(repository).eliminar(1L);
    }
}
package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.ProyectoRepository;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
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
class ProyectoServiceTest {

    @Mock
    private ProyectoRepository repository;

    private ProyectoService service;

    @BeforeEach
    void setUp() {
        service = new ProyectoService(repository);
    }

    @Test
    @DisplayName("crear delega en el repositorio y devuelve el id generado")
    void crearDevuelveIdGenerado() {
        Proyecto proyecto = new Proyecto("Proyecto test", null, null, null, null);
        when(repository.crear(proyecto)).thenReturn(7L);

        Long id = service.crear(proyecto);

        assertEquals(7L, id);
        verify(repository).crear(proyecto);
    }

    @Test
    @DisplayName("leer devuelve el proyecto cuando existe")
    void leerDevuelveProyectoExistente() {
        Proyecto proyecto = new Proyecto("Proyecto test", null, null, null, null);
        when(repository.leer(1L)).thenReturn(Optional.of(proyecto));

        Optional<Proyecto> resultado = service.leer(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Proyecto test", resultado.get().getNombre());
    }

    @Test
    @DisplayName("leer devuelve vacío cuando el id no existe")
    void leerDevuelveVacioSiNoExiste() {
        when(repository.leer(99L)).thenReturn(Optional.empty());

        assertFalse(service.leer(99L).isPresent());
    }

    @Test
    @DisplayName("listar devuelve todos los proyectos del repositorio")
    void listarDevuelveTodos() {
        when(repository.listar()).thenReturn(List.of(
                new Proyecto("A", null, null, null, null),
                new Proyecto("B", null, null, null, null)));

        assertEquals(2, service.listar().size());
    }

    @Test
    @DisplayName("existe devuelve el resultado del repositorio")
    void existeDelegaEnRepositorio() {
        when(repository.existe(1L)).thenReturn(true);

        assertTrue(service.existe(1L));
    }

    @Test
    @DisplayName("actualizar modifica el proyecto cuando el id existe")
    void actualizarCuandoExiste() {
        Proyecto actualizado = new Proyecto("Nuevo", null, null, null, null);
        when(repository.existe(1L)).thenReturn(true);

        service.actualizar(1L, actualizado);

        verify(repository).actualizar(1L, actualizado);
    }

    @Test
    @DisplayName("actualizar lanza excepción y no modifica nada si el id no existe")
    void actualizarLanzaSiNoExiste() {
        when(repository.existe(99L)).thenReturn(false);

        assertThrows(NoSuchElementException.class,
                () -> service.actualizar(99L, new Proyecto("Nuevo", null, null, null, null)));

        verify(repository, never()).actualizar(any(), any());
    }

    @Test
    @DisplayName("eliminar delega en el repositorio")
    void eliminarDelegaEnRepositorio() {
        service.eliminar(1L);

        verify(repository).eliminar(1L);
    }
}
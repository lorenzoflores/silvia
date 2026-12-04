package es.jccm.sescam.silvia.application.service;

import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.domain.persona.Persona;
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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonaServiceTest {

    @Mock
    private PersonaRepository repository;

    private PersonaService service;

    @BeforeEach
    void setUp() {
        service = new PersonaService(repository);
    }

    @Test
    @DisplayName("crear delega en el repositorio y devuelve el id generado")
    void crearDevuelveIdGenerado() {
        Persona persona = new Persona("Ana", null, null);
        when(repository.crear(persona)).thenReturn(7L);

        Long id = service.crear(persona);

        assertEquals(7L, id);
        verify(repository).crear(persona);
    }

    @Test
    @DisplayName("registrarPersona guarda la persona y devuelve la misma instancia")
    void registrarPersonaGuardaYDevuelveLaPersona() {
        Persona persona = new Persona("Ana", null, null);
        when(repository.crear(persona)).thenReturn(1L);

        Persona resultado = service.registrarPersona(persona);

        assertSame(persona, resultado);
        verify(repository).crear(persona);
    }

    @Test
    @DisplayName("leer devuelve la persona cuando existe")
    void leerDevuelvePersonaExistente() {
        when(repository.leer(1L)).thenReturn(Optional.of(new Persona("Ana", null, null)));

        Optional<Persona> resultado = service.leer(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Ana", resultado.get().getNombre());
    }

    @Test
    @DisplayName("leer devuelve vacío cuando el id no existe")
    void leerDevuelveVacioSiNoExiste() {
        when(repository.leer(99L)).thenReturn(Optional.empty());

        assertFalse(service.leer(99L).isPresent());
    }

    @Test
    @DisplayName("listar devuelve todas las personas del repositorio")
    void listarDevuelveTodas() {
        when(repository.listar()).thenReturn(List.of(
                new Persona("Ana", null, null),
                new Persona("Luis", null, null)));

        assertEquals(2, service.listar().size());
    }

    @Test
    @DisplayName("listarPersonas devuelve la misma lista que listar")
    void listarPersonasDevuelveLaLista() {
        when(repository.listar()).thenReturn(List.of(new Persona("Ana", null, null)));

        assertEquals(1, service.listarPersonas().size());
    }

    @Test
    @DisplayName("existe devuelve el resultado del repositorio")
    void existeDelegaEnRepositorio() {
        when(repository.existe(1L)).thenReturn(true);

        assertTrue(service.existe(1L));
    }

    @Test
    @DisplayName("actualizar modifica la persona cuando el id existe")
    void actualizarCuandoExiste() {
        Persona actualizada = new Persona("Luis", null, null);
        when(repository.existe(1L)).thenReturn(true);

        service.actualizar(1L, actualizada);

        verify(repository).actualizar(1L, actualizada);
    }

    @Test
    @DisplayName("actualizar lanza excepción y no modifica nada si el id no existe")
    void actualizarLanzaSiNoExiste() {
        when(repository.existe(99L)).thenReturn(false);

        assertThrows(NoSuchElementException.class,
                () -> service.actualizar(99L, new Persona("Luis", null, null)));

        verify(repository, never()).actualizar(any(), any());
    }

    @Test
    @DisplayName("eliminar delega en el repositorio")
    void eliminarDelegaEnRepositorio() {
        service.eliminar(1L);

        verify(repository).eliminar(1L);
    }

    @Test
    @DisplayName("buscarPorNombre devuelve la persona cuando el nombre existe")
    void buscarPorNombreDevuelvePersonaExistente() {
        when(repository.findByNombre("Ana")).thenReturn(Optional.of(new Persona("Ana", null, null)));

        Optional<Persona> resultado = service.buscarPorNombre("Ana");

        assertTrue(resultado.isPresent());
        assertEquals("Ana", resultado.get().getNombre());
    }

    @Test
    @DisplayName("buscarPorNombre devuelve vacío cuando el nombre no existe")
    void buscarPorNombreDevuelveVacioSiNoExiste() {
        when(repository.findByNombre("Nadie")).thenReturn(Optional.empty());

        assertFalse(service.buscarPorNombre("Nadie").isPresent());
    }

    @Test
    @DisplayName("buscarPersona delega en la búsqueda por nombre")
    void buscarPersonaDelegaEnBuscarPorNombre() {
        when(repository.findByNombre("Ana")).thenReturn(Optional.of(new Persona("Ana", null, null)));

        assertTrue(service.buscarPersona("Ana").isPresent());
        verify(repository).findByNombre("Ana");
    }
}
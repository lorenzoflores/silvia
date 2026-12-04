package es.jccm.sescam.silvia.infraestructure;

import es.jccm.sescam.silvia.application.service.AccesoSistemaService;
import es.jccm.sescam.silvia.application.service.AsignacionProyectoService;
import es.jccm.sescam.silvia.application.service.ConocimientoNegocioService;
import es.jccm.sescam.silvia.application.service.ConocimientoTecnicoService;
import es.jccm.sescam.silvia.application.service.EmpresaService;
import es.jccm.sescam.silvia.application.service.FrameworkInstaladoService;
import es.jccm.sescam.silvia.application.service.NecesidadesAccesoService;
import es.jccm.sescam.silvia.application.service.NecesidadesHerramientasService;
import es.jccm.sescam.silvia.application.service.PersonaService;
import es.jccm.sescam.silvia.application.service.ProyectoService;
import es.jccm.sescam.silvia.application.service.PuestoTrabajoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Comprueba que el contexto de Spring Boot arranca con el perfil de test y que
 * los 11 casos de uso concretos estan disponibles como beans.
 */
@SpringBootTest
@ActiveProfiles("test")
class SilviaApplicationTest {

    @Autowired
    private ApplicationContext context;

    @Test
    @DisplayName("El contexto arranca y registra los 11 servicios de aplicacion")
    void contextoArrancaConTodosLosServicios() {
        assertNotNull(context);

        List<Class<?>> servicios = List.of(
                EmpresaService.class,
                PuestoTrabajoService.class,
                FrameworkInstaladoService.class,
                PersonaService.class,
                AccesoSistemaService.class,
                AsignacionProyectoService.class,
                ProyectoService.class,
                ConocimientoNegocioService.class,
                ConocimientoTecnicoService.class,
                NecesidadesAccesoService.class,
                NecesidadesHerramientasService.class
        );

        assertEquals(11, servicios.size());
        servicios.forEach(tipo -> {
            assertTrue(context.getBeanNamesForType(tipo).length > 0,
                    () -> "No hay bean registrado para " + tipo.getSimpleName());
            assertNotNull(context.getBean(tipo),
                    () -> "context.getBean(" + tipo.getSimpleName() + ") devolvio null");
        });
    }
}

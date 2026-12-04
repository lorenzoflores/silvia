package es.jccm.sescam.silvia.infraestructure.repository;

import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integracion de los 11 adaptadores JPA contra H2 (perfil test).
 *
 * Se usa {@code @SpringBootTest + @Transactional} en lugar de {@code @DataJpaTest}
 * porque {@code @DataJpaTest} no garantiza la inclusion de los adapters
 * anotados con {@code @Repository} que no son repositorios Spring Data.
 * Cada test se deshace al final, por lo que los recuentos son relativos a las
 * filas ya existentes en la base compartida.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
class JpaAdapterIntegrationTest {

    @Autowired
    private JpaEmpresaRepositoryAdapter empresaAdapter;

    @Autowired
    private JpaPuestoTrabajoRepositoryAdapter puestoTrabajoAdapter;

    @Autowired
    private JpaFrameworkInstaladoRepositoryAdapter frameworkInstaladoAdapter;

    @Autowired
    private JpaPersonaRepositoryAdapter personaAdapter;

    @Autowired
    private JpaAccesoSistemaRepositoryAdapter accesoSistemaAdapter;

    @Autowired
    private JpaAsignacionProyectoRepositoryAdapter asignacionProyectoAdapter;

    @Autowired
    private JpaProyectoRepositoryAdapter proyectoAdapter;

    @Autowired
    private JpaConocimientoNegocioRepositoryAdapter conocimientoNegocioAdapter;

    @Autowired
    private JpaConocimientoTecnicoRepositoryAdapter conocimientoTecnicoAdapter;

    @Autowired
    private JpaNecesidadesAccesoRepositoryAdapter necesidadesAccesoAdapter;

    @Autowired
    private JpaNecesidadesHerramientasRepositoryAdapter necesidadesHerramientasAdapter;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private EntityManager entityManager;

    @Test
    @DisplayName("JpaEmpresaRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void empresa() {
        verificarCrud(empresaAdapter, new Empresa("Empresa adapter"),
                new Empresa("Empresa adapter UPD"), "empresa");
    }

    @Test
    @DisplayName("JpaPuestoTrabajoRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void puestoTrabajo() {
        verificarCrud(puestoTrabajoAdapter,
                new PuestoTrabajo("Linux", "Ubuntu",
                        List.of(new FrameworkInstalado("Spring", "6")), "10.0.0.2"),
                new PuestoTrabajo("Windows", "11", List.of(), "10.0.0.3"),
                "puesto_trabajo");
    }

    @Test
    @DisplayName("JpaFrameworkInstaladoRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void frameworkInstalado() {
        PuestoTrabajo puesto = crearPuesto("Linux framework");
        verificarCrud(frameworkInstaladoAdapter,
                new FrameworkInstalado(puesto, "Spring Boot", "3.5"),
                new FrameworkInstalado(puesto, "Quarkus", "3.0"), "framework_instalado");
    }

    @Test
    @DisplayName("JpaPersonaRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void persona() {
        Empresa empresa = crearEmpresa("Empresa persona");
        PuestoTrabajo puesto = crearPuesto("Linux persona");
        verificarCrud(personaAdapter, new Persona("Persona adapter", empresa, puesto),
                new Persona("Persona adapter UPD", empresa, puesto), "persona");
    }

    @Test
    @DisplayName("JpaAccesoSistemaRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void accesoSistema() {
        Persona persona = crearPersona("Persona acceso");
        verificarCrud(accesoSistemaAdapter,
                new es.jccm.sescam.silvia.domain.persona.AccesoSistema(persona, "SMAX", "Desarrollo"),
                new es.jccm.sescam.silvia.domain.persona.AccesoSistema(persona, "LDAP", "Operaciones"),
                "acceso_sistema");
    }

    @Test
    @DisplayName("JpaAsignacionProyectoRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void asignacionProyecto() {
        Persona persona = crearPersona("Persona asignacion");
        Proyecto proyecto = crearProyecto("Proyecto asignacion");
        Persona personaUpd = crearPersona("Persona asignacion UPD");
        Proyecto proyectoUpd = crearProyecto("Proyecto asignacion UPD");
        verificarCrud(asignacionProyectoAdapter,
                new AsignacionProyecto(persona, proyecto),
                new AsignacionProyecto(personaUpd, proyectoUpd),
                "asignacion_proyecto");
    }

    @Test
    @DisplayName("JpaProyectoRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void proyecto() {
        verificarCrud(proyectoAdapter, crearProyecto("Proyecto adapter"),
                crearProyecto("Proyecto adapter UPD"), "proyecto");
    }

    @Test
    @DisplayName("JpaConocimientoNegocioRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void conocimientoNegocio() {
        verificarCrud(conocimientoNegocioAdapter,
                new ConocimientoNegocio("https://taiga", "https://atispedia", List.of("Gestor")),
                new ConocimientoNegocio("https://taiga/upd", "https://atispedia/upd",
                        List.of("Gestor UPD")),
                "conocimiento_negocio");
    }

    @Test
    @DisplayName("JpaConocimientoTecnicoRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void conocimientoTecnico() {
        verificarCrud(conocimientoTecnicoAdapter,
                new ConocimientoTecnico(List.of("Java"), List.of("Spring"), "PostgreSQL"),
                new ConocimientoTecnico(List.of("Kotlin"), List.of("Quarkus"), "MySQL"),
                "conocimiento_tecnico");
    }

    @Test
    @DisplayName("JpaNecesidadesAccesoRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void necesidadesAcceso() {
        verificarCrud(necesidadesAccesoAdapter,
                new NecesidadesAcceso(List.of("VPN"), List.of("Desarrollo")),
                new NecesidadesAcceso(List.of("LDAP"), List.of("Operaciones")),
                "necesidades_acceso");
    }

    @Test
    @DisplayName("JpaNecesidadesHerramientasRepositoryAdapter: crear/leer/listar/existe/actualizar/eliminar")
    void necesidadesHerramientas() {
        verificarCrud(necesidadesHerramientasAdapter,
                new NecesidadesHerramientas("IntelliJ", "GitLab", "Maven", "DBeaver"),
                new NecesidadesHerramientas("Eclipse", "GitHub", "Gradle", "pgAdmin"),
                "necesidades_herramientas");
    }

    @Test
    @DisplayName("Operaciones especificas de los repositorios de persona y proyecto")
    void operacionesEspecificasDePersonaYProyecto() {
        String sufijo = UUID.randomUUID().toString().substring(0, 8);

        Empresa empresa = crearEmpresa("Empresa " + sufijo);
        PuestoTrabajo puesto = crearPuesto("Linux " + sufijo);
        Persona personaGuardada = personaAdapter.save(
                new Persona("Persona " + sufijo, empresa, puesto));
        entityManager.flush();
        assertNotNull(personaGuardada);
        Optional<Persona> encontrada = personaAdapter.findByNombre("Persona " + sufijo);
        assertTrue(encontrada.isPresent());
        assertTrue(personaAdapter.findAll().stream()
                .anyMatch(p -> ("Persona " + sufijo).equals(p.getNombre())));

        Proyecto proyectoGuardado = proyectoAdapter.save(nuevoProyecto("Proyecto " + sufijo));
        entityManager.flush();
        assertNotNull(proyectoGuardado);
        assertTrue(proyectoAdapter.findByNombre("Proyecto " + sufijo).isPresent());
        assertTrue(proyectoAdapter.findAll().stream()
                .anyMatch(p -> ("Proyecto " + sufijo).equals(p.getNombre())));
    }

    private Empresa crearEmpresa(String nombre) {
        Long id = empresaAdapter.crear(new Empresa(nombre));
        return empresaAdapter.leer(id).orElseThrow();
    }

    private PuestoTrabajo crearPuesto(String sistemaOperativo) {
        Long id = puestoTrabajoAdapter.crear(new PuestoTrabajo(sistemaOperativo,
                "1.0", List.of(), "10.10.10.10"));
        return puestoTrabajoAdapter.leer(id).orElseThrow();
    }

    private Persona crearPersona(String nombre) {
        return personaAdapter.save(new Persona(nombre,
                crearEmpresa("Empresa " + nombre), crearPuesto("Linux " + nombre)));
    }

    private Proyecto crearProyecto(String nombre) {
        Long id = proyectoAdapter.crear(nuevoProyecto(nombre));
        return proyectoAdapter.leer(id).orElseThrow();
    }

    private Proyecto nuevoProyecto(String nombre) {
        ConocimientoNegocio negocio = new ConocimientoNegocio(
                "https://taiga/" + nombre, "https://atispedia/" + nombre, List.of("Gestor"));
        negocio.setId(conocimientoNegocioAdapter.crear(negocio));

        ConocimientoTecnico tecnico = new ConocimientoTecnico(
                List.of("Java"), List.of("Spring"), "PostgreSQL");
        tecnico.setId(conocimientoTecnicoAdapter.crear(tecnico));

        NecesidadesAcceso acceso = new NecesidadesAcceso(List.of("VPN"), List.of("Desarrollo"));
        acceso.setId(necesidadesAccesoAdapter.crear(acceso));

        NecesidadesHerramientas herramientas = new NecesidadesHerramientas(
                "IntelliJ", "GitLab", "Maven", "DBeaver");
        herramientas.setId(necesidadesHerramientasAdapter.crear(herramientas));

        return new Proyecto(nombre, negocio, tecnico, acceso, herramientas);
    }

    /** Ejercita las seis operaciones del puerto CRUD y comprueba las filas en H2. */
    private <T> void verificarCrud(CrudRepository<T> adaptador, T inicial, T actualizado,
                                   String tabla) {
        long filasAntes = contar(tabla);

        Long id = adaptador.crear(inicial);
        assertNotNull(id, "crear debe devolver el id generado");
        assertTrue(id > 0);
        entityManager.flush();
        assertEquals(filasAntes + 1, contar(tabla), "La fila debe existir en H2 tras crear");

        assertTrue(adaptador.existe(id));
        Optional<T> leido = adaptador.leer(id);
        assertTrue(leido.isPresent(), "leer debe encontrar el registro recien creado");
        assertTrue(adaptador.listar().size() >= 1);

        adaptador.actualizar(id, actualizado);
        entityManager.flush();
        assertEquals(filasAntes + 1, contar(tabla), "actualizar no debe cambiar el numero de filas");
        assertTrue(adaptador.leer(id).isPresent(), "El registro debe seguir existiendo tras actualizar");

        adaptador.eliminar(id);
        entityManager.flush();
        assertFalse(adaptador.existe(id), "existe debe ser false tras eliminar");
        assertTrue(adaptador.leer(id).isEmpty(), "leer debe devolver vacio tras eliminar");
        assertEquals(filasAntes, contar(tabla), "La fila debe haberse borrado de H2");
    }

    private long contar(String tabla) {
        Long total = jdbcTemplate.queryForObject("select count(*) from " + tabla, Long.class);
        return total == null ? 0L : total;
    }
}

package es.jccm.sescam.silvia.infraestructure.web.config;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import es.jccm.sescam.silvia.application.port.CrudRepository;
import es.jccm.sescam.silvia.application.port.PersonaRepository;
import es.jccm.sescam.silvia.application.port.ProyectoRepository;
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
import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuracion de la capa web: expone los casos de uso de application como beans
 * sin anotar las clases de application con estereotipos de Spring.
 */
@Configuration
public class ApplicationServiceConfig {

    @Bean
    public EmpresaService empresaService(CrudRepository<Empresa> repository) {
        return new EmpresaService(repository);
    }

    @Bean
    public PuestoTrabajoService puestoTrabajoService(CrudRepository<PuestoTrabajo> repository) {
        return new PuestoTrabajoService(repository);
    }

    @Bean
    public FrameworkInstaladoService frameworkInstaladoService(CrudRepository<FrameworkInstalado> repository) {
        return new FrameworkInstaladoService(repository);
    }

    @Bean
    public PersonaService personaService(PersonaRepository repository) {
        return new PersonaService(repository);
    }

    @Bean
    public AccesoSistemaService accesoSistemaService(CrudRepository<es.jccm.sescam.silvia.domain.persona.AccesoSistema> repository) {
        return new AccesoSistemaService(repository);
    }

    @Bean
    public AsignacionProyectoService asignacionProyectoService(CrudRepository<AsignacionProyecto> repository) {
        return new AsignacionProyectoService(repository);
    }

    @Bean
    public ProyectoService proyectoService(ProyectoRepository repository) {
        return new ProyectoService(repository);
    }

    @Bean
    public ConocimientoNegocioService conocimientoNegocioService(
            CrudRepository<es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio> repository) {
        return new ConocimientoNegocioService(repository);
    }

    @Bean
    public ConocimientoTecnicoService conocimientoTecnicoService(
            CrudRepository<es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico> repository) {
        return new ConocimientoTecnicoService(repository);
    }

    @Bean
    public NecesidadesAccesoService necesidadesAccesoService(
            CrudRepository<es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso> repository) {
        return new NecesidadesAccesoService(repository);
    }

    @Bean
    public NecesidadesHerramientasService necesidadesHerramientasService(
            CrudRepository<es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas> repository) {
        return new NecesidadesHerramientasService(repository);
    }

    /**
     * Los mixins evitan ciclos de serializacion en las relaciones bidireccionales.
     * La deserializacion usa los constructores sin argumentos y los setters de las
     * clases de dominio.
     */
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer domainJacksonCustomizer() {
        return builder -> builder
                .mixIn(Empresa.class, EmpresaMixin.class)
                .mixIn(PuestoTrabajo.class, PuestoTrabajoMixin.class)
                .mixIn(FrameworkInstalado.class, FrameworkInstaladoMixin.class)
                .mixIn(Persona.class, PersonaMixin.class)
                .mixIn(es.jccm.sescam.silvia.domain.persona.AccesoSistema.class, AccesoSistemaMixin.class)
                .mixIn(AsignacionProyecto.class, AsignacionProyectoMixin.class)
                .mixIn(Proyecto.class, ProyectoMixin.class)
                .mixIn(es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio.class, ConocimientoNegocioMixin.class)
                .mixIn(es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico.class, ConocimientoTecnicoMixin.class)
                .mixIn(es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso.class, NecesidadesAccesoMixin.class)
                .mixIn(es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas.class, NecesidadesHerramientasMixin.class);
    }

    abstract static class EmpresaMixin {
    }

    abstract static class PuestoTrabajoMixin {
    }

    abstract static class FrameworkInstaladoMixin {
        @JsonIgnoreProperties({"frameworksInstalados"})
        public PuestoTrabajo getPuestoTrabajo() {
            return null;
        }
    }

    abstract static class PersonaMixin {
        @JsonIgnore
        public java.util.List<AsignacionProyecto> getAsignaciones() {
            return null;
        }
    }

    abstract static class AccesoSistemaMixin {
        @JsonIgnoreProperties({"accesos", "asignaciones"})
        public Persona getPersona() {
            return null;
        }
    }

    abstract static class AsignacionProyectoMixin {
    }

    abstract static class ProyectoMixin {
        @JsonIgnore
        public java.util.List<AsignacionProyecto> getAsignaciones() {
            return null;
        }
    }

    abstract static class ConocimientoNegocioMixin {
    }

    abstract static class ConocimientoTecnicoMixin {
    }

    abstract static class NecesidadesAccesoMixin {
    }

    abstract static class NecesidadesHerramientasMixin {
    }
}

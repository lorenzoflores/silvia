package es.jccm.sescam.silvia.infraestructure.web.config;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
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
     * Los objetos de dominio no tienen constructor por defecto y no pueden anotarse
     * (estan fuera de la capa web). Los mixins permiten a Jackson crearlos desde el
     * cuerpo JSON y evitan ciclos de serializacion en las asignaciones.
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
        @JsonCreator
        EmpresaMixin(@JsonProperty("nombre") String nombre) {
        }
    }

    abstract static class PuestoTrabajoMixin {
        @JsonCreator
        PuestoTrabajoMixin(@JsonProperty("sistemaOperativo") String sistemaOperativo,
                           @JsonProperty("versionSO") String versionSO,
                           @JsonProperty("frameworksInstalados") java.util.List<FrameworkInstalado> frameworksInstalados,
                           @JsonProperty("ip") String ip) {
        }
    }

    abstract static class FrameworkInstaladoMixin {
        @JsonCreator
        FrameworkInstaladoMixin(@JsonProperty("nombre") String nombre,
                                @JsonProperty("version") String version) {
        }
    }

    abstract static class PersonaMixin {
        @JsonCreator
        PersonaMixin(@JsonProperty("nombre") String nombre,
                     @JsonProperty("empresa") Empresa empresa,
                     @JsonProperty("puestoTrabajo") PuestoTrabajo puestoTrabajo) {
        }

        @JsonIgnore
        public java.util.List<AsignacionProyecto> getAsignaciones() {
            return null;
        }
    }

    abstract static class AccesoSistemaMixin {
        @JsonCreator
        AccesoSistemaMixin(@JsonProperty("sistema") String sistema,
                           @JsonProperty("grupoFuncional") String grupoFuncional) {
        }
    }

    abstract static class AsignacionProyectoMixin {
        @JsonCreator
        AsignacionProyectoMixin(@JsonProperty("persona") Persona persona,
                                @JsonProperty("proyecto") Proyecto proyecto) {
        }
    }

    abstract static class ProyectoMixin {
        @JsonCreator
        ProyectoMixin(@JsonProperty("nombre") String nombre,
                      @JsonProperty("conocimientoNegocio")
                      es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio conocimientoNegocio,
                      @JsonProperty("conocimientoTecnico")
                      es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico conocimientoTecnico,
                      @JsonProperty("necesidadesAcceso")
                      es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso necesidadesAcceso,
                      @JsonProperty("necesidadesHerramientas")
                      es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas necesidadesHerramientas) {
        }

        @JsonIgnore
        public java.util.List<AsignacionProyecto> getAsignaciones() {
            return null;
        }
    }

    abstract static class ConocimientoNegocioMixin {
        @JsonCreator
        ConocimientoNegocioMixin(@JsonProperty("urlTaiga") String urlTaiga,
                                 @JsonProperty("urlAtispedia") String urlAtispedia,
                                 @JsonProperty("gestoresDocumentales") java.util.List<String> gestoresDocumentales) {
        }
    }

    abstract static class ConocimientoTecnicoMixin {
        @JsonCreator
        ConocimientoTecnicoMixin(@JsonProperty("lenguajes") java.util.List<String> lenguajes,
                                 @JsonProperty("frameworks") java.util.List<String> frameworks,
                                 @JsonProperty("baseDatos") String baseDatos) {
        }
    }

    abstract static class NecesidadesAccesoMixin {
        @JsonCreator
        NecesidadesAccesoMixin(@JsonProperty("accesos") java.util.List<String> accesos,
                               @JsonProperty("gruposFuncionales") java.util.List<String> gruposFuncionales) {
        }
    }

    abstract static class NecesidadesHerramientasMixin {
        @JsonCreator
        NecesidadesHerramientasMixin(@JsonProperty("ide") String ide,
                                     @JsonProperty("gestorProyecto") String gestorProyecto,
                                     @JsonProperty("configuracionMaven") String configuracionMaven,
                                     @JsonProperty("visorBaseDatos") String visorBaseDatos) {
        }
    }
}

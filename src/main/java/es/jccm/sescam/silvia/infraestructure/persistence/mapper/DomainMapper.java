package es.jccm.sescam.silvia.infraestructure.persistence.mapper;

import es.jccm.sescam.silvia.domain.empresa.Empresa;
import es.jccm.sescam.silvia.domain.persona.AccesoSistema;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import es.jccm.sescam.silvia.domain.persona.Persona;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AccesoSistemaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.AsignacionProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ConocimientoNegocioEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ConocimientoTecnicoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.EmpresaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.FrameworkInstaladoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.NecesidadesAccesoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.NecesidadesHerramientasEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PersonaEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.ProyectoEntity;
import es.jccm.sescam.silvia.infraestructure.persistence.entity.PuestoTrabajoEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Conversiones entre el dominio y las entidades JPA.
 *
 * El dominio no modela los ids de las relaciones (padres), por lo que en las
 * sobrecargas {@code toEntity(X, Long... padres)} esos ids se pueden pasar como
 * parametros extra. En las versiones sin padres las FKs quedan a null.
 */
public final class DomainMapper {

    private DomainMapper() {
    }

    private static <X> List<X> copy(List<X> source) {
        return source == null ? new ArrayList<>() : new ArrayList<>(source);
    }

    // ---------- Empresa ----------

    public static EmpresaEntity toEntity(Empresa domain) {
        EmpresaEntity entity = new EmpresaEntity();
        entity.setNombre(domain.getNombre());
        return entity;
    }

        public static Empresa toDomain(EmpresaEntity entity) {
        Empresa empresa = new Empresa(entity.getNombre());
        empresa.setId(entity.getId());
        return empresa;
    }

    // ---------- PuestoTrabajo ----------

    public static PuestoTrabajoEntity toEntity(PuestoTrabajo domain) {
        PuestoTrabajoEntity entity = new PuestoTrabajoEntity();
        entity.setSistemaOperativo(domain.getSistemaOperativo());
        entity.setVersionSO(domain.getVersionSO());
        entity.setIp(domain.getIp());
        List<FrameworkInstaladoEntity> frameworks = new ArrayList<>();
        if (domain.getFrameworksInstalados() != null) {
            for (FrameworkInstalado framework : domain.getFrameworksInstalados()) {
                frameworks.add(toEntity(framework));
            }
        }
        entity.setFrameworksInstalados(frameworks);
        return entity;
    }

        public static PuestoTrabajo toDomain(PuestoTrabajoEntity entity) {
        List<FrameworkInstalado> frameworks = new ArrayList<>();
        if (entity.getFrameworksInstalados() != null) {
            for (FrameworkInstaladoEntity framework : entity.getFrameworksInstalados()) {
                frameworks.add(toDomain(framework));
            }
        }
        PuestoTrabajo domain = new PuestoTrabajo(entity.getSistemaOperativo(), entity.getVersionSO(), frameworks,
                entity.getIp());
        domain.setId(entity.getId());
        return domain;
    }

    // ---------- FrameworkInstalado ----------

    public static FrameworkInstaladoEntity toEntity(FrameworkInstalado domain) {
        FrameworkInstaladoEntity entity = new FrameworkInstaladoEntity();
        entity.setNombre(domain.getNombre());
        entity.setVersion(domain.getVersion());
        if (domain.getPuestoTrabajo() != null) {
            entity.setPuestoTrabajoId(domain.getPuestoTrabajo().getId());
        }
        return entity;
    }

    public static FrameworkInstaladoEntity toEntity(FrameworkInstalado domain, Long... padres) {
        FrameworkInstaladoEntity entity = toEntity(domain);
        if (padres.length > 0) {
            entity.setPuestoTrabajoId(padres[0]);
        }
        return entity;
    }

    public static FrameworkInstalado toDomain(FrameworkInstaladoEntity entity) {
        return toDomain(entity, null);
    }

    public static FrameworkInstalado toDomain(FrameworkInstaladoEntity entity, PuestoTrabajo puestoTrabajo) {
        FrameworkInstalado domain = new FrameworkInstalado(entity.getNombre(), entity.getVersion());
        domain.setId(entity.getId());
        domain.setPuestoTrabajo(puestoTrabajo);
        return domain;
    }

    // ---------- Persona ----------

    public static PersonaEntity toEntity(Persona domain) {
        PersonaEntity entity = new PersonaEntity();
        entity.setNombre(domain.getNombre());
        if (domain.getEmpresa() != null) {
            entity.setEmpresaId(domain.getEmpresa().getId());
        }
        if (domain.getPuestoTrabajo() != null) {
            entity.setPuestoTrabajoId(domain.getPuestoTrabajo().getId());
        }
        List<AccesoSistemaEntity> accesos = new ArrayList<>();
        if (domain.getAccesos() != null) {
            for (AccesoSistema acceso : domain.getAccesos()) {
                accesos.add(toEntity(acceso));
            }
        }
        entity.setAccesos(accesos);
        List<AsignacionProyectoEntity> asignaciones = new ArrayList<>();
        if (domain.getAsignaciones() != null) {
            for (AsignacionProyecto asignacion : domain.getAsignaciones()) {
                asignaciones.add(toEntity(asignacion));
            }
        }
        entity.setAsignaciones(asignaciones);
        return entity;
    }

    /** {@code padres[0]} = empresaId, {@code padres[1]} = puestoTrabajoId. */
    public static PersonaEntity toEntity(Persona domain, Long... padres) {
        PersonaEntity entity = toEntity(domain);
        if (padres.length > 0) {
            entity.setEmpresaId(padres[0]);
        }
        if (padres.length > 1) {
            entity.setPuestoTrabajoId(padres[1]);
        }
        return entity;
    }

    public static Persona toDomain(PersonaEntity entity) {
        return toDomain(entity, null, null);
    }

    public static Persona toDomain(PersonaEntity entity, Empresa empresa, PuestoTrabajo puestoTrabajo) {
        Persona domain = new Persona(entity.getNombre(), empresa, puestoTrabajo);
        domain.setId(entity.getId());
        List<AccesoSistema> accesos = new ArrayList<>();
        if (entity.getAccesos() != null) {
            for (AccesoSistemaEntity acceso : entity.getAccesos()) {
                accesos.add(toDomain(acceso));
            }
        }
        domain.setAccesos(accesos);
        List<AsignacionProyecto> asignaciones = new ArrayList<>();
        if (entity.getAsignaciones() != null) {
            for (AsignacionProyectoEntity asignacion : entity.getAsignaciones()) {
                asignaciones.add(toDomain(asignacion, domain, null));
            }
        }
        domain.setAsignaciones(asignaciones);
        return domain;
    }

    // ---------- AccesoSistema ----------

    public static AccesoSistemaEntity toEntity(AccesoSistema domain) {
        AccesoSistemaEntity entity = new AccesoSistemaEntity();
        entity.setSistema(domain.getSistema());
        entity.setGrupoFuncional(domain.getGrupoFuncional());
        if (domain.getPersona() != null) {
            entity.setPersonaId(domain.getPersona().getId());
        }
        return entity;
    }

    public static AccesoSistemaEntity toEntity(AccesoSistema domain, Long... padres) {
        AccesoSistemaEntity entity = toEntity(domain);
        if (padres.length > 0) {
            entity.setPersonaId(padres[0]);
        }
        return entity;
    }

    public static AccesoSistema toDomain(AccesoSistemaEntity entity) {
        return toDomain(entity, null);
    }

    public static AccesoSistema toDomain(AccesoSistemaEntity entity, Persona persona) {
        AccesoSistema domain = new AccesoSistema(entity.getSistema(), entity.getGrupoFuncional());
        domain.setId(entity.getId());
        domain.setPersona(persona);
        return domain;
    }

    // ---------- AsignacionProyecto ----------

    public static AsignacionProyectoEntity toEntity(AsignacionProyecto domain) {
        return toEntity(domain, new Long[0]);
    }

    /** {@code padres[0]} = personaId, {@code padres[1]} = proyectoId. */
    public static AsignacionProyectoEntity toEntity(AsignacionProyecto domain, Long... padres) {
        AsignacionProyectoEntity entity = new AsignacionProyectoEntity();
        if (padres.length > 0) {
            entity.setPersonaId(padres[0]);
        } else if (domain.getPersona() != null) {
            entity.setPersonaId(domain.getPersona().getId());
        }
        if (padres.length > 1) {
            entity.setProyectoId(padres[1]);
        } else if (domain.getProyecto() != null) {
            entity.setProyectoId(domain.getProyecto().getId());
        }
        return entity;
    }

    public static AsignacionProyecto toDomain(AsignacionProyectoEntity entity) {
        return toDomain(entity, null, null);
    }

    public static AsignacionProyecto toDomain(AsignacionProyectoEntity entity, Persona persona, Proyecto proyecto) {
        AsignacionProyecto domain = new AsignacionProyecto(persona, proyecto);
        domain.setId(entity.getId());
        return domain;
    }

    // ---------- Proyecto ----------

    public static ProyectoEntity toEntity(Proyecto domain) {
        ProyectoEntity entity = new ProyectoEntity();
        entity.setNombre(domain.getNombre());
        if (domain.getConocimientoNegocio() != null) {
            entity.setConocimientoNegocioId(domain.getConocimientoNegocio().getId());
        }
        if (domain.getConocimientoTecnico() != null) {
            entity.setConocimientoTecnicoId(domain.getConocimientoTecnico().getId());
        }
        if (domain.getNecesidadesAcceso() != null) {
            entity.setNecesidadesAccesoId(domain.getNecesidadesAcceso().getId());
        }
        if (domain.getNecesidadesHerramientas() != null) {
            entity.setNecesidadesHerramientasId(domain.getNecesidadesHerramientas().getId());
        }
        List<AsignacionProyectoEntity> asignaciones = new ArrayList<>();
        if (domain.getAsignaciones() != null) {
            for (AsignacionProyecto asignacion : domain.getAsignaciones()) {
                asignaciones.add(toEntity(asignacion));
            }
        }
        entity.setAsignaciones(asignaciones);
        return entity;
    }

    /** padres = conocimientoNegocioId, conocimientoTecnicoId, necesidadesAccesoId, necesidadesHerramientasId. */
    public static ProyectoEntity toEntity(Proyecto domain, Long... padres) {
        ProyectoEntity entity = toEntity(domain);
        if (padres.length > 0) {
            entity.setConocimientoNegocioId(padres[0]);
        }
        if (padres.length > 1) {
            entity.setConocimientoTecnicoId(padres[1]);
        }
        if (padres.length > 2) {
            entity.setNecesidadesAccesoId(padres[2]);
        }
        if (padres.length > 3) {
            entity.setNecesidadesHerramientasId(padres[3]);
        }
        return entity;
    }

    public static Proyecto toDomain(ProyectoEntity entity) {
        return toDomain(entity, null, null, null, null);
    }

    public static Proyecto toDomain(ProyectoEntity entity,
                                    ConocimientoNegocio conocimientoNegocio,
                                    ConocimientoTecnico conocimientoTecnico,
                                    NecesidadesAcceso necesidadesAcceso,
                                    NecesidadesHerramientas necesidadesHerramientas) {
        Proyecto domain = new Proyecto(entity.getNombre(), conocimientoNegocio, conocimientoTecnico,
                necesidadesAcceso, necesidadesHerramientas);
        domain.setId(entity.getId());
        List<AsignacionProyecto> asignaciones = new ArrayList<>();
        if (entity.getAsignaciones() != null) {
            for (AsignacionProyectoEntity asignacion : entity.getAsignaciones()) {
                asignaciones.add(toDomain(asignacion, null, domain));
            }
        }
        domain.setAsignaciones(asignaciones);
        return domain;
    }

    // ---------- ConocimientoNegocio ----------

    public static ConocimientoNegocioEntity toEntity(ConocimientoNegocio domain) {
        ConocimientoNegocioEntity entity = new ConocimientoNegocioEntity();
        entity.setUrlTaiga(domain.getUrlTaiga());
        entity.setUrlAtispedia(domain.getUrlAtispedia());
        entity.setGestoresDocumentales(copy(domain.getGestoresDocumentales()));
        return entity;
    }

        public static ConocimientoNegocio toDomain(ConocimientoNegocioEntity entity) {
        ConocimientoNegocio domain = new ConocimientoNegocio(entity.getUrlTaiga(), entity.getUrlAtispedia(),
                copy(entity.getGestoresDocumentales()));
        domain.setId(entity.getId());
        return domain;
    }

    // ---------- ConocimientoTecnico ----------

    public static ConocimientoTecnicoEntity toEntity(ConocimientoTecnico domain) {
        ConocimientoTecnicoEntity entity = new ConocimientoTecnicoEntity();
        entity.setLenguajes(copy(domain.getLenguajes()));
        entity.setFrameworks(copy(domain.getFrameworks()));
        entity.setBaseDatos(domain.getBaseDatos());
        return entity;
    }

        public static ConocimientoTecnico toDomain(ConocimientoTecnicoEntity entity) {
        ConocimientoTecnico domain = new ConocimientoTecnico(copy(entity.getLenguajes()), copy(entity.getFrameworks()),
                entity.getBaseDatos());
        domain.setId(entity.getId());
        return domain;
    }

    // ---------- NecesidadesAcceso ----------

    public static NecesidadesAccesoEntity toEntity(NecesidadesAcceso domain) {
        NecesidadesAccesoEntity entity = new NecesidadesAccesoEntity();
        entity.setAccesos(copy(domain.getAccesos()));
        entity.setGruposFuncionales(copy(domain.getGruposFuncionales()));
        return entity;
    }

        public static NecesidadesAcceso toDomain(NecesidadesAccesoEntity entity) {
        NecesidadesAcceso domain = new NecesidadesAcceso(copy(entity.getAccesos()), copy(entity.getGruposFuncionales()));
        domain.setId(entity.getId());
        return domain;
    }

    // ---------- NecesidadesHerramientas ----------

    public static NecesidadesHerramientasEntity toEntity(NecesidadesHerramientas domain) {
        NecesidadesHerramientasEntity entity = new NecesidadesHerramientasEntity();
        entity.setIde(domain.getIde());
        entity.setGestorProyecto(domain.getGestorProyecto());
        entity.setConfiguracionMaven(domain.getConfiguracionMaven());
        entity.setVisorBaseDatos(domain.getVisorBaseDatos());
        return entity;
    }

        public static NecesidadesHerramientas toDomain(NecesidadesHerramientasEntity entity) {
        NecesidadesHerramientas domain = new NecesidadesHerramientas(entity.getIde(), entity.getGestorProyecto(),
                entity.getConfiguracionMaven(), entity.getVisorBaseDatos());
        domain.setId(entity.getId());
        return domain;
    }
}

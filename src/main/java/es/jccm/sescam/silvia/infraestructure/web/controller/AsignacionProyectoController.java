package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.AsignacionProyectoService;
import es.jccm.sescam.silvia.domain.persona.AsignacionProyecto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/asignaciones-proyecto")
@Tag(name = "Asignaciones a proyectos")
public class AsignacionProyectoController extends AbstractCrudController<AsignacionProyecto> {

    @Autowired
    public AsignacionProyectoController(AsignacionProyectoService service) {
        super(service);
    }
}

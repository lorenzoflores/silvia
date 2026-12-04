package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.ProyectoService;
import es.jccm.sescam.silvia.domain.proyecto.Proyecto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/proyectos")
@Tag(name = "Proyectos")
public class ProyectoController extends AbstractCrudController<Proyecto> {

    @Autowired
    public ProyectoController(ProyectoService service) {
        super(service);
    }
}

package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.NecesidadesHerramientasService;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesHerramientas;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/necesidades-herramientas")
@Tag(name = "Necesidades de herramientas")
public class NecesidadesHerramientasController extends AbstractCrudController<NecesidadesHerramientas> {

    @Autowired
    public NecesidadesHerramientasController(NecesidadesHerramientasService service) {
        super(service);
    }
}

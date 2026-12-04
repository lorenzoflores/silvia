package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.NecesidadesAccesoService;
import es.jccm.sescam.silvia.domain.proyecto.NecesidadesAcceso;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/necesidades-acceso")
@Tag(name = "Necesidades de acceso")
public class NecesidadesAccesoController extends AbstractCrudController<NecesidadesAcceso> {

    @Autowired
    public NecesidadesAccesoController(NecesidadesAccesoService service) {
        super(service);
    }
}

package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.PuestoTrabajoService;
import es.jccm.sescam.silvia.domain.puestotrabajo.PuestoTrabajo;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/puestos-trabajo")
@Tag(name = "Puestos de trabajo")
public class PuestoTrabajoController extends AbstractCrudController<PuestoTrabajo> {

    @Autowired
    public PuestoTrabajoController(PuestoTrabajoService service) {
        super(service);
    }
}

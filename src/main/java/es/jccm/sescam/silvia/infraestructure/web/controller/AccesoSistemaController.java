package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.AccesoSistemaService;
import es.jccm.sescam.silvia.domain.persona.AccesoSistema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accesos-sistema")
@Tag(name = "Accesos al sistema")
public class AccesoSistemaController extends AbstractCrudController<AccesoSistema> {

    @Autowired
    public AccesoSistemaController(AccesoSistemaService service) {
        super(service);
    }
}

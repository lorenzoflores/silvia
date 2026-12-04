package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.PersonaService;
import es.jccm.sescam.silvia.domain.persona.Persona;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/personas")
@Tag(name = "Personas")
public class PersonaController extends AbstractCrudController<Persona> {

    @Autowired
    public PersonaController(PersonaService service) {
        super(service);
    }
}

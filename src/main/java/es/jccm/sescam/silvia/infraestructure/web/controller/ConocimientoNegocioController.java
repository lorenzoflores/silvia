package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.ConocimientoNegocioService;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoNegocio;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/conocimientos-negocio")
@Tag(name = "Conocimientos de negocio")
public class ConocimientoNegocioController extends AbstractCrudController<ConocimientoNegocio> {

    @Autowired
    public ConocimientoNegocioController(ConocimientoNegocioService service) {
        super(service);
    }
}

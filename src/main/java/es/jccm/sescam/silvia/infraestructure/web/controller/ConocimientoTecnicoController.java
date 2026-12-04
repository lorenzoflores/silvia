package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.ConocimientoTecnicoService;
import es.jccm.sescam.silvia.domain.proyecto.ConocimientoTecnico;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/conocimientos-tecnico")
@Tag(name = "Conocimientos técnicos")
public class ConocimientoTecnicoController extends AbstractCrudController<ConocimientoTecnico> {

    @Autowired
    public ConocimientoTecnicoController(ConocimientoTecnicoService service) {
        super(service);
    }
}

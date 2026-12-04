package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.FrameworkInstaladoService;
import es.jccm.sescam.silvia.domain.puestotrabajo.FrameworkInstalado;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/frameworks-instalados")
@Tag(name = "Frameworks instalados")
public class FrameworkInstaladoController extends AbstractCrudController<FrameworkInstalado> {

    @Autowired
    public FrameworkInstaladoController(FrameworkInstaladoService service) {
        super(service);
    }
}

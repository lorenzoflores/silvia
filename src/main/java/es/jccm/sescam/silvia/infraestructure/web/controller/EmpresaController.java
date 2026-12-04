package es.jccm.sescam.silvia.infraestructure.web.controller;

import es.jccm.sescam.silvia.application.service.EmpresaService;
import es.jccm.sescam.silvia.domain.empresa.Empresa;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/empresas")
@Tag(name = "Empresas")
public class EmpresaController extends AbstractCrudController<Empresa> {

    @Autowired
    public EmpresaController(EmpresaService service) {
        super(service);
    }
}

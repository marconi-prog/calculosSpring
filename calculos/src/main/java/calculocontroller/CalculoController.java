package calculocontroller;

import calculosentity.Entrada;
import calculosentity.Resultado;
import calculoservice.CalculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculos")
public class CalculoController {
    @Autowired
    private CalculoService calculoService;

    public ResponseEntity<Resultado> soma(@RequestBody Entrada entrada){
        try {

            Resultado resultado = this.calculoService.somar(entrada);
            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

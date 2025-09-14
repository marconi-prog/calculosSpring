package calculocontroller;

import calculosentity.Entrada;
import calculosentity.Resultado;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculos")
public class CalculoController {

    public ResponseEntity<Resultado> soma(Entrada entrada){
        try {

        } catch (CalculoController) {
            throw new RuntimeException();
        }
    }
}

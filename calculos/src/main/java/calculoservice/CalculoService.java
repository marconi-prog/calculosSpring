package calculoservice;

import calculosentity.Entrada;
import calculosentity.Resultado;
import org.springframework.stereotype.Service;

@Service
public class CalculoService {

    public Resultado somar(Entrada entrada){
        Resultado resultado = new Resultado();

        if(entrada.getLista() == null || entrada.getLista().isEmpty()){
            resultado.setSoma(0);
            resultado.setMedia(0.0);
            return resultado;
        }
        int soma = entrada.getLista().stream().mapToInt(Integer::intValue).sum();

        double media = soma / (double) entrada.getLista().size();

        resultado.setMedia(media);
        resultado.setSoma(soma);

        return resultado;
    }
}

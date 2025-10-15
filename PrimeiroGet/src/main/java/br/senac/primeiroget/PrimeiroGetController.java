package br.senac.primeiroget;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("somar")
public class PrimeiroGetController {

    @GetMapping("primeiro-num/{numero1}/segundo-num/{numero2}")
    public Integer somarDoisNumeros(
            @PathVariable Integer numero1, //@PathVariable("n1") Integer numero1,
            @PathVariable Integer numero2){
        return numero1 + numero2;
    }

}

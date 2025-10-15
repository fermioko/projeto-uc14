package br.senac.rota.controller;


import br.senac.rota.controller.requests.AdivinhaNumeroRequest;
import br.senac.rota.controller.responses.AdivinhaNumeroResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("adivinha")
public class AdivinhaNumeroController {

    @PostMapping("numero")
    public ResponseEntity<AdivinhaNumeroResponse> adivinharNumero(
            @RequestBody AdivinhaNumeroRequest adivinhaNumeroRequest){

        int numeroJogado = adivinhaNumeroRequest.getNumeroJogado() ;

        int numeroAleatorio = new Random().nextInt(5) + 1;

        String mensagem = "";

        if(numeroJogado == numeroAleatorio){
            mensagem = "Acertou";
            AdivinhaNumeroResponse resposta = new AdivinhaNumeroResponse(numeroAleatorio, mensagem);
            return ResponseEntity.ok(resposta);
        }else{
            mensagem = "Errou";
            AdivinhaNumeroResponse resposta = new AdivinhaNumeroResponse(numeroAleatorio, mensagem);
            return ResponseEntity.badRequest().body(resposta);
        }
    }
}

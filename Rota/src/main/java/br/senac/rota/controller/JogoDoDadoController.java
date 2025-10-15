package br.senac.rota.controller;


import br.senac.rota.controller.requests.JogoDadoRequest;
import br.senac.rota.controller.responses.JogoDadoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping
public class JogoDoDadoController {

    @PostMapping("dice")
    public ResponseEntity<JogoDadoResponse> jogarDados(
            @RequestBody JogoDadoRequest jogoDadoRequest){

        Random random = new Random();

        //int


    return ResponseEntity.ok().build();

    }
}

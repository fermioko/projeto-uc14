package com.senac.exerciciohtttp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping()
public class MetodoController {

    @DeleteMapping("apagarDados/id/{id}")
    public ResponseEntity<PessoaModel> apadarDados(@PathVariable Integer id){
        System.out.println("Pessoa excluida com sucesso = " + id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("atualizar/id/{id}")
    public ResponseEntity<PessoaModel> atualizarPessoa(
            @PathVariable Integer id,
            @RequestBody PessoaModel pessoaModel
            ){
        System.out.println("ID recebido para atualização: " + id);
        System.out.println("Dados atualizados: " + pessoaModel); // chama o toString()

        // Aqui normalmente faria update no banco, mas por enquanto só retorna o objeto
        return ResponseEntity.ok(pessoaModel);
    }

}


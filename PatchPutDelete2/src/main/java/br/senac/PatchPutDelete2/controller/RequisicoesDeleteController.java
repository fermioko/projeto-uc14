package br.senac.PatchPutDelete2.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("delete")
public class RequisicoesDeleteController {

    @DeleteMapping("animal/id/{id}")
    public ResponseEntity<Void> deletarAnimal(
            @PathVariable Long id){
        System.out.println("ID do animal a ser deletado: " + id);
        return ResponseEntity.noContent().build();
    }
}
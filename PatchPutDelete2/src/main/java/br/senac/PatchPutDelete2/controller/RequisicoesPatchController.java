package br.senac.PatchPutDelete2.controller;


import br.senac.PatchPutDelete2.controller.requests.AnimalRequest;
import br.senac.PatchPutDelete2.controller.responses.AnimalResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("patch")
public class RequisicoesPatchController {

    @PatchMapping("animal/id/{id}")
    public ResponseEntity<AnimalResponse> atualizarAnimal(
            @PathVariable Long id,
            @RequestBody AnimalRequest animalRequest)
    {
        System.out.println("ID: " + id);
        System.out.println("Animal Objeto: " + animalRequest);

        return ResponseEntity.ok().body(
                new AnimalResponse(
                        id,
                        animalRequest.getNome(),
                        animalRequest.getRaca(),
                        animalRequest.getAnoNascimento(),
                        animalRequest.getCor(),
                        animalRequest.getPeso(),
                        animalRequest.getNomeDono()
                )
        );
    }
}
//localhost:8080/patch/animal/id/{id}
package br.senac.PatchPutDelete2.controller;

import br.senac.PatchPutDelete2.controller.requests.AnimalRequest;
import br.senac.PatchPutDelete2.controller.responses.AnimalResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("put")
public class RequisicoesPutController {

    @PutMapping("animal/id/{id}")
    public ResponseEntity<AnimalResponse> atualizarAnimalAll(
            @PathVariable Long id,
            @Valid @RequestBody AnimalRequest animalRequest
    ){
            System.out.println("ID: " + id);
            System.out.println("Animal Objeto: " + animalRequest);
            AnimalResponse animalReponse = this.criarAnimalResponse(id, animalRequest);
            return ResponseEntity.ok(criarAnimalResponse(id, animalRequest));
    }

    private AnimalResponse criarAnimalResponse(Long id, AnimalRequest aR) {

        return new AnimalResponse(
                id,
                aR.getNome(),
                aR.getRaca(),
                aR.getAnoNascimento(),
                aR.getCor(),
                aR.getPeso(),
                aR.getNomeDono()
        );
    }

}
//localhost:8080/put/animal/id/{id}
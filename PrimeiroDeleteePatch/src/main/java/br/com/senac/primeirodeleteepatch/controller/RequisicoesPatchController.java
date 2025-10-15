package br.com.senac.primeirodeleteepatch.controller;


import br.com.senac.primeirodeleteepatch.controller.requests.PessoaRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("atualizar")
public class RequisicoesPatchController {

    @PatchMapping("id/{id}") //somente no metodo do <> pode ser declarado como Void
    public ResponseEntity<Void> atualizarDados(@PathVariable("id") Long nossoId,
                        @RequestBody PessoaRequest pessoaRequest){
        System.out.println("ID: " + nossoId);
        System.out.println("Objeto : " + pessoaRequest);
        return ResponseEntity.ok().build();

    }

}

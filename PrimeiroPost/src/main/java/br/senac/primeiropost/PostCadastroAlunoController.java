package br.senac.primeiropost;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("cadastrar")
public class PostCadastroAlunoController {

    @PostMapping("aluno")
    public AlunoResponse cadastrarAluno(
            @RequestBody AlunoRequest alunoRequest

    ){

        if (alunoRequest.getIdadeAluno() < 18){
            return  new AlunoResponse(alunoRequest.getNomeAluno(), false);
        }else{
            return  new AlunoResponse(alunoRequest.getNomeAluno(), true);
        }

    }
}

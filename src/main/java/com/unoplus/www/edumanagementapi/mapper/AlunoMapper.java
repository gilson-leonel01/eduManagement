package com.unoplus.www.edumanagementapi.mapper;

import com.unoplus.www.edumanagementapi.domain.dtos.AlunoDTOResponse;
import com.unoplus.www.edumanagementapi.domain.dtos.MatriculaDTO;
import org.springframework.stereotype.Component;
import com.unoplus.www.edumanagementapi.domain.entities.Aluno;
import com.unoplus.www.edumanagementapi.domain.entities.Matricula;
import com.unoplus.www.edumanagementapi.domain.dtos.AlunoDTORequest;

import java.util.List;

@Component
public class AlunoMapper {
    public Aluno toEntity(AlunoDTORequest request) {
        Aluno aluno = new Aluno();
        aluno.setNome(request.nome());
        aluno.setTelefone(request.telefone());
        aluno.setDataDeNascimento(request.dataDeNascimento());

        List<Matricula> matriculas = request.matriculas().stream().map(mat -> {
            Matricula matricula = new Matricula();
            matricula.setCodigoDeMatricula(mat.codigoDeMatricula());
            matricula.setNomeDoCurso(mat.nomeDoCurso());
            matricula.setDataDeInicio(mat.dataDeInicio());
            matricula.setAluno(aluno);
            return matricula;
        }).toList();

        aluno.setMatriculas(matriculas);

        return aluno;
    }

    public AlunoDTOResponse toResponse(Aluno aluno) {
        List<MatriculaDTO> matriculaDTOS = aluno.getMatriculas().stream().map(mat ->
            new MatriculaDTO(mat.getCodigoDeMatricula(), mat.getNomeDoCurso(), mat.getDataDeInicio())).toList();
        return new AlunoDTOResponse(aluno.getId(), aluno.getNome(), aluno.getTelefone(), aluno.getDataDeNascimento(), matriculaDTOS);
    }
}

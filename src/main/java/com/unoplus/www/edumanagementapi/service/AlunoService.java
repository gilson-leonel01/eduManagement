package com.unoplus.www.edumanagementapi.service;

import com.unoplus.www.edumanagementapi.domain.dtos.AlunoDTORequest;
import com.unoplus.www.edumanagementapi.domain.dtos.AlunoDTOResponse;
import com.unoplus.www.edumanagementapi.domain.dtos.MatriculaDTO;
import com.unoplus.www.edumanagementapi.domain.entities.Aluno;
import com.unoplus.www.edumanagementapi.domain.entities.Matricula;
import com.unoplus.www.edumanagementapi.mapper.AlunoMapper;
import com.unoplus.www.edumanagementapi.repositories.AlunoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
    private final AlunoMapper alunoMapper;
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoMapper alunoMapper, AlunoRepository alunoRepository) {
        this.alunoMapper = alunoMapper;
        this.alunoRepository = alunoRepository;
    }

    public AlunoDTOResponse salvar(AlunoDTORequest alunoDTORequest) {
        Aluno aluno = alunoMapper.toEntity(alunoDTORequest);
        alunoRepository.save(aluno);
        return alunoMapper.toResponse(aluno);
    }

    public List<AlunoDTOResponse> listarTodos() {
        return alunoRepository.findAll().stream().map(alunoMapper::toResponse).toList();
    }

    public List<MatriculaDTO> listarMatriculas(Long id) {
        Aluno aluno = alunoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado"));
        return aluno.getMatriculas().stream().map(mat -> new MatriculaDTO(mat.getCodigoDeMatricula(), mat.getNomeDoCurso(), mat.getDataDeInicio())).toList();
    }

    public AlunoDTOResponse atualizar(Long id, AlunoDTORequest request) {
        Aluno aluno = alunoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado"));
        aluno.setNome(request.nome());
        aluno.setTelefone(request.telefone());
        aluno.setDataDeNascimento(request.dataDeNascimento());

        for(MatriculaDTO mat : request.matriculas()) {
            Matricula matricula = new Matricula();
            matricula.setCodigoDeMatricula(mat.codigoDeMatricula());
            matricula.setNomeDoCurso(mat.nomeDoCurso());
            matricula.setDataDeInicio(mat.dataDeInicio());
            aluno.getMatriculas().add(matricula);
        }

        return alunoMapper.toResponse(alunoRepository.save(aluno));
    }

    public void remover(Long id) {
        if(!alunoRepository.existsById(id)) {
            throw new EntityNotFoundException("ID do Aluno não encontrado");
        }

        alunoRepository.deleteById(id);
    }
}

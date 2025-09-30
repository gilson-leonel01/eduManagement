package com.unoplus.www.edumanagementapi.domain.dtos;

import java.time.LocalDate;
import java.util.List;

public record AlunoDTORequest(String nome, String telefone, LocalDate dataDeNascimento, List<MatriculaDTO> matriculas) {}

package com.unoplus.www.edumanagementapi.domain.dtos;

import java.time.LocalDate;

public record MatriculaDTO(String codigoDeMatricula, String nomeDoCurso, LocalDate dataDeInicio) {
}

package com.unoplus.www.edumanagementapi.repositories;

import com.unoplus.www.edumanagementapi.domain.entities.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {}

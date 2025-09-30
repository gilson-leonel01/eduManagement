package com.unoplus.www.edumanagementapi.domain.entities;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tb_aluno")
public class Aluno extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;
    private String nome, telefone;
    private LocalDate dataDeNascimento;

    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<Matricula> matriculas = new ArrayList<>();
}
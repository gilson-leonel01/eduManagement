package com.unoplus.www.edumanagementapi.domain.entities;

import lombok.Getter;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {
    @CreatedDate
    @Column(name = "data_inclusao", insertable = false, nullable = false, updatable = false)
    private LocalDateTime dataDeInclusao, dataDeAtualizacao;
}
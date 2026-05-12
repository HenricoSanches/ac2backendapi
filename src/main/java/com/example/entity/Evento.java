package com.example.entity;

import com.example.enums.CategoriaEvento;
import com.example.enums.StatusEvento;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "eventos")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título não pode estar vazio")
    private String titulo;

    @NotBlank(message = "O organizador não pode estar vazio")
    private String organizador;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "A categoria não pode estar vazia")
    private CategoriaEvento categoria;

    @NotBlank(message = "O local não pode estar vazio")
    private String local;

    @NotNull(message = "A data do evento não pode estar vazia")
    private LocalDate dataEvento;

    @NotNull(message = "O valor do ingresso não pode estar vazio")
    @DecimalMin(value = "0.0", message = "O valor do ingresso não pode ser negativo")
    private BigDecimal valorIngresso;

    @NotNull(message = "As vagas disponíveis não podem estar vazias")
    @Min(value = 0, message = "As vagas disponíveis não podem ser negativas")
    private Integer vagasDisponiveis;

    @Enumerated(EnumType.STRING)
    private StatusEvento status;

    public Evento() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getOrganizador() {
        return organizador;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    public CategoriaEvento getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEvento categoria) {
        this.categoria = categoria;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
    }

    public BigDecimal getValorIngresso() {
        return valorIngresso;
    }

    public void setValorIngresso(BigDecimal valorIngresso) {
        this.valorIngresso = valorIngresso;
    }

    public Integer getVagasDisponiveis() {
        return vagasDisponiveis;
    }

    public void setVagasDisponiveis(Integer vagasDisponiveis) {
        this.vagasDisponiveis = vagasDisponiveis;
    }

    public StatusEvento getStatus() {
        return status;
    }

    public void setStatus(StatusEvento status) {
        this.status = status;
    }
}
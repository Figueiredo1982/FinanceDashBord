package com.financedashboard.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Despesa {
    
    private int id;
    private int userId;
    private int categoriaId;
    private String categoriaNome; // Para exibição
    private double valor;
    private String descricao;
    private LocalDate data;
    private LocalDateTime dataCriacao;
    
    // Construtores
    public Despesa() {
    }
    
    public Despesa(int userId, int categoriaId, double valor, String descricao, LocalDate data) {
        this.userId = userId;
        this.categoriaId = categoriaId;
        this.valor = valor;
        this.descricao = descricao;
        this.data = data;
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public int getCategoriaId() {
        return categoriaId;
    }
    
    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }
    
    public String getCategoriaNome() {
        return categoriaNome;
    }
    
    public void setCategoriaNome(String categoriaNome) {
        this.categoriaNome = categoriaNome;
    }
    
    public double getValor() {
        return valor;
    }
    
    public void setValor(double valor) {
        this.valor = valor;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public LocalDate getData() {
        return data;
    }
    
    public void setData(LocalDate data) {
        this.data = data;
    }
    
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
    
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    // Métodos auxiliares
    
    /**
     * Retorna o valor formatado como moeda brasileira
     */
    public String getValorFormatado() {
        return String.format("R$ %.2f", valor);
    }
    
    /**
     * Retorna a data formatada
     */
    public String getDataFormatada() {
        if (data == null) return "";
        return String.format("%02d/%02d/%d", 
            data.getDayOfMonth(), 
            data.getMonthValue(), 
            data.getYear());
    }
    
    @Override
    public String toString() {
        return "Despesa{" +
                "id=" + id +
                ", userId=" + userId +
                ", categoriaId=" + categoriaId +
                ", categoriaNome='" + categoriaNome + '\'' +
                ", valor=" + valor +
                ", descricao='" + descricao + '\'' +
                ", data=" + data +
                '}';
    }
}
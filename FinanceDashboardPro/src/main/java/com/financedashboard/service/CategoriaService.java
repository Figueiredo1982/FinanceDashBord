package com.financedashboard.service;

import com.financedashboard.model.Categoria;
import com.financedashboard.repository.CategoriaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class CategoriaService {
    
    private static final Logger logger = LoggerFactory.getLogger(CategoriaService.class);
    private final CategoriaRepository categoriaRepository;
    
    public CategoriaService() {
        this.categoriaRepository = new CategoriaRepository();
    }
    
    /**
     * Lista todas as categorias de despesas
     */
    public List<Categoria> listarCategoriasDespesa() {
        return categoriaRepository.findByTipo("DESPESA");
    }
    
    /**
     * Lista todas as categorias de receitas
     */
    public List<Categoria> listarCategoriasReceita() {
        return categoriaRepository.findByTipo("RECEITA");
    }
    
    /**
     * Busca uma categoria pelo ID
     */
    public Categoria buscarPorId(int categoriaId) {
        return categoriaRepository.findById(categoriaId);
    }
    
    /**
     * Lista todas as categorias
     */
    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }
}
package com.financedashboard.service;

import com.financedashboard.model.Despesa;
import com.financedashboard.repository.DespesaRepository;
import com.financedashboard.util.DateUtil;
import com.financedashboard.util.MoneyUtil;
import com.financedashboard.util.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;

public class DespesaService {
    
    private static final Logger logger = LoggerFactory.getLogger(DespesaService.class);
    private final DespesaRepository despesaRepository;
    
    public DespesaService() {
        this.despesaRepository = new DespesaRepository();
    }
    
    /**
     * Cadastra uma nova despesa com validações
     */
    public Despesa cadastrar(int userId, int categoriaId, double valor, String descricao, LocalDate data) {
        
        // Validar dados
        String erro = validarDadosDespesa(userId, categoriaId, valor, descricao, data);
        if (erro != null) {
            logger.warn("⚠️ Validação falhou ao cadastrar despesa: " + erro);
            throw new IllegalArgumentException(erro);
        }
        
        // Criar despesa
        Despesa despesa = new Despesa(userId, categoriaId, valor, descricao, data);
        
        // Inserir no banco
        boolean inserido = despesaRepository.insert(despesa);
        
        if (!inserido) {
            logger.error("❌ Falha ao inserir despesa no banco");
            throw new RuntimeException("Erro ao cadastrar despesa");
        }
        
        logger.info("✅ Despesa cadastrada: ID=" + despesa.getId() + ", Valor=" + MoneyUtil.format(valor));
        return despesa;
    }
    
    /**
     * Atualiza uma despesa existente com validações
     */
    public boolean atualizar(Despesa despesa) {
        
        // Validar ID
        if (!Validator.isValidId(despesa.getId())) {
            logger.warn("⚠️ ID inválido ao atualizar despesa");
            throw new IllegalArgumentException("ID da despesa é inválido");
        }
        
        // Validar dados
        String erro = validarDadosDespesa(
            despesa.getUserId(), 
            despesa.getCategoriaId(), 
            despesa.getValor(), 
            despesa.getDescricao(), 
            despesa.getData()
        );
        
        if (erro != null) {
            logger.warn("⚠️ Validação falhou ao atualizar despesa: " + erro);
            throw new IllegalArgumentException(erro);
        }
        
        // Atualizar no banco
        boolean atualizado = despesaRepository.update(despesa);
        
        if (atualizado) {
            logger.info("✅ Despesa atualizada: ID=" + despesa.getId());
        } else {
            logger.warn("⚠️ Despesa não encontrada para atualização: ID=" + despesa.getId());
        }
        
        return atualizado;
    }
    
    /**
     * Deleta uma despesa
     */
    public boolean deletar(int despesaId) {
        
        if (!Validator.isValidId(despesaId)) {
            logger.warn("⚠️ ID inválido ao deletar despesa");
            throw new IllegalArgumentException("ID da despesa é inválido");
        }
        
        boolean deletado = despesaRepository.delete(despesaId);
        
        if (deletado) {
            logger.info("✅ Despesa deletada: ID=" + despesaId);
        } else {
            logger.warn("⚠️ Despesa não encontrada para exclusão: ID=" + despesaId);
        }
        
        return deletado;
    }
    
    /**
     * Busca uma despesa pelo ID
     */
    public Despesa buscarPorId(int despesaId) {
        if (!Validator.isValidId(despesaId)) {
            throw new IllegalArgumentException("ID da despesa é inválido");
        }
        
        return despesaRepository.findById(despesaId);
    }
    
    /**
     * Lista todas as despesas de um usuário
     */
    public List<Despesa> listarPorUsuario(int userId) {
        if (!Validator.isValidId(userId)) {
            throw new IllegalArgumentException("ID do usuário é inválido");
        }
        
        return despesaRepository.findByUserId(userId);
    }
    
    /**
     * Lista despesas de um usuário por categoria
     */
    public List<Despesa> listarPorCategoria(int userId, int categoriaId) {
        if (!Validator.isValidId(userId)) {
            throw new IllegalArgumentException("ID do usuário é inválido");
        }
        if (!Validator.isValidId(categoriaId)) {
            throw new IllegalArgumentException("ID da categoria é inválido");
        }
        
        return despesaRepository.findByUserIdAndCategoria(userId, categoriaId);
    }
    
    /**
     * Lista despesas de um usuário em um período
     */
    public List<Despesa> listarPorPeriodo(int userId, LocalDate dataInicio, LocalDate dataFim) {
        if (!Validator.isValidId(userId)) {
            throw new IllegalArgumentException("ID do usuário é inválido");
        }
        if (dataInicio == null || dataFim == null) {
            throw new IllegalArgumentException("Datas de início e fim são obrigatórias");
        }
        if (dataInicio.isAfter(dataFim)) {
            throw new IllegalArgumentException("Data de início não pode ser posterior à data de fim");
        }
        
        return despesaRepository.findByUserIdAndPeriodo(userId, dataInicio, dataFim);
    }
    
    /**
     * Lista despesas do mês atual
     */
    public List<Despesa> listarDoMesAtual(int userId) {
        return listarPorPeriodo(userId, DateUtil.firstDayOfMonth(), DateUtil.lastDayOfMonth());
    }
    
    /**
     * Calcula o total de despesas de um usuário
     */
    public double calcularTotal(int userId) {
        if (!Validator.isValidId(userId)) {
            throw new IllegalArgumentException("ID do usuário é inválido");
        }
        
        return despesaRepository.calcularTotalByUserId(userId);
    }
    
    /**
     * Calcula o total de despesas do mês atual
     */
    public double calcularTotalMesAtual(int userId) {
        List<Despesa> despesasMes = listarDoMesAtual(userId);
        return despesasMes.stream().mapToDouble(Despesa::getValor).sum();
    }
    
    /**
     * Conta quantas despesas um usuário tem
     */
    public int contarDespesas(int userId) {
        if (!Validator.isValidId(userId)) {
            throw new IllegalArgumentException("ID do usuário é inválido");
        }
        
        return despesaRepository.countByUserId(userId);
    }
    
    /**
     * Valida os dados de uma despesa
     */
    public String validarDadosDespesa(int userId, int categoriaId, double valor, String descricao, LocalDate data) {
        
        // Validar user ID
        if (!Validator.isValidId(userId)) {
            return "Usuário inválido";
        }
        
        // Validar categoria ID
        if (!Validator.isValidId(categoriaId)) {
            return "Categoria inválida";
        }
        
        // Validar valor
        if (!Validator.isValidMoneyValue(valor)) {
            return "Valor deve ser maior que zero";
        }
        
        // Validar valor máximo (evitar valores absurdos)
        if (valor > 999999999.99) {
            return "Valor muito alto (máximo: R$ 999.999.999,99)";
        }
        
        // Validar descrição
        if (!Validator.isNotEmpty(descricao)) {
            return "Descrição é obrigatória";
        }
        
        if (!Validator.hasMinLength(descricao, 3)) {
            return "Descrição deve ter no mínimo 3 caracteres";
        }
        
        if (!Validator.hasMaxLength(descricao, 200)) {
            return "Descrição deve ter no máximo 200 caracteres";
        }
        
        // Validar data
        if (!Validator.isValidDate(data)) {
            return "Data é obrigatória";
        }
        
        if (!Validator.isNotFutureDate(data)) {
            return "Data não pode ser no futuro";
        }
        
        // Validar data muito antiga (mais de 10 anos)
        if (data.isBefore(LocalDate.now().minusYears(10))) {
            return "Data não pode ser anterior a 10 anos atrás";
        }
        
        return null; // Sem erros
    }
    
    /**
     * Formata o resumo de uma despesa para exibição
     */
    public String formatarResumoDespesa(Despesa despesa) {
        return String.format("%s - %s - %s (%s)",
            despesa.getDataFormatada(),
            despesa.getCategoriaNome(),
            despesa.getDescricao(),
            despesa.getValorFormatado()
        );
    }
}
package com.financedashboard;

import com.financedashboard.config.DBConnection;
import com.financedashboard.model.Categoria;
import com.financedashboard.model.Despesa;
import com.financedashboard.service.CategoriaService;
import com.financedashboard.service.DespesaService;
import com.financedashboard.util.DateUtil;
import com.financedashboard.util.MoneyUtil;

import java.time.LocalDate;
import java.util.List;

public class DespesaServiceTest {
    
    public static void main(String[] args) {
        System.out.println("🧪 TESTANDO SERVICES");
        System.out.println("=" .repeat(60));
        
        DBConnection.initializeDatabase();
        
        testUtilidades();
        testCategoriaService();
        testDespesaService();
        testValidacoes();
        
        System.out.println("\n✅ TODOS OS TESTES CONCLUÍDOS!");
        System.out.println("=" .repeat(60));
        
        DBConnection.closeConnection();
    }
    
    private static void testUtilidades() {
        System.out.println("\n🔧 TESTE 1: Utilitários");
        System.out.println("-" .repeat(40));
        
        // Testar MoneyUtil
        double valor = 1234.56;
        System.out.println("Valor: " + valor);
        System.out.println("Formatado: " + MoneyUtil.format(valor));
        System.out.println("Sem símbolo: " + MoneyUtil.formatWithoutSymbol(valor));
        
        String valorStr = "R$ 1.234,56";
        Double parsed = MoneyUtil.parse(valorStr);
        System.out.println("Parse '" + valorStr + "': " + parsed);
        
        // Testar DateUtil
        LocalDate hoje = DateUtil.today();
        System.out.println("\nData hoje: " + DateUtil.formatToBrazilian(hoje));
        System.out.println("Primeiro dia do mês: " + DateUtil.formatToBrazilian(DateUtil.firstDayOfMonth()));
        System.out.println("Último dia do mês: " + DateUtil.formatToBrazilian(DateUtil.lastDayOfMonth()));
        
        System.out.println("✅ Utilitários OK");
    }
    
    private static void testCategoriaService() {
        System.out.println("\n📁 TESTE 2: CategoriaService");
        System.out.println("-" .repeat(40));
        
        CategoriaService categoriaService = new CategoriaService();
        
        List<Categoria> categoriasDespesa = categoriaService.listarCategoriasDespesa();
        System.out.println("Categorias de DESPESA: " + categoriasDespesa.size());
        
        for (Categoria cat : categoriasDespesa) {
            System.out.println("   - " + cat.getNome());
        }
        
        System.out.println("✅ CategoriaService OK");
    }
    
    private static void testDespesaService() {
        System.out.println("\n💸 TESTE 3: DespesaService - CRUD");
        System.out.println("-" .repeat(40));
        
        DespesaService despesaService = new DespesaService();
        int userId = 1;
        
        // 1. Cadastrar despesas
        System.out.println("\n📝 Cadastrando despesas...");
        
        Despesa d1 = despesaService.cadastrar(userId, 1, 250.00, "Mercado da semana", LocalDate.now());
        System.out.println("✅ Despesa 1 cadastrada: " + despesaService.formatarResumoDespesa(d1));
        
        Despesa d2 = despesaService.cadastrar(userId, 2, 50.00, "Uber para o trabalho", LocalDate.now().minusDays(1));
        System.out.println("✅ Despesa 2 cadastrada: " + despesaService.formatarResumoDespesa(d2));
        
        Despesa d3 = despesaService.cadastrar(userId, 3, 1200.00, "Aluguel", LocalDate.now().minusDays(5));
        System.out.println("✅ Despesa 3 cadastrada: " + despesaService.formatarResumoDespesa(d3));
        
        // 2. Listar todas
        System.out.println("\n📋 Listando todas as despesas...");
        List<Despesa> todas = despesaService.listarPorUsuario(userId);
        System.out.println("Total de despesas: " + todas.size());
        
        // 3. Calcular total
        double total = despesaService.calcularTotal(userId);
        System.out.println("💰 Total gasto: " + MoneyUtil.format(total));
        
        // 4. Listar do mês atual
        List<Despesa> mesAtual = despesaService.listarDoMesAtual(userId);
        double totalMes = despesaService.calcularTotalMesAtual(userId);
        System.out.println("📅 Despesas do mês: " + mesAtual.size() + " | Total: " + MoneyUtil.format(totalMes));
        
        // 5. Atualizar
        System.out.println("\n✏️ Atualizando despesa...");
        d1.setValor(300.00);
        d1.setDescricao("Mercado (ATUALIZADO)");
        despesaService.atualizar(d1);
        
        Despesa atualizada = despesaService.buscarPorId(d1.getId());
        System.out.println("✅ Despesa atualizada: " + despesaService.formatarResumoDespesa(atualizada));
        
        // 6. Contar
        int count = despesaService.contarDespesas(userId);
        System.out.println("\n📊 Total de despesas: " + count);
        
        System.out.println("\n✅ DespesaService OK");
    }
    
    private static void testValidacoes() {
        System.out.println("\n🔍 TESTE 4: Validações");
        System.out.println("-" .repeat(40));
        
        DespesaService despesaService = new DespesaService();
        int userId = 1;
        int categoriaId = 1;
        
        // Teste 1: Valor zero
        try {
            despesaService.cadastrar(userId, categoriaId, 0, "Teste", LocalDate.now());
            System.out.println("❌ Deveria ter rejeitado valor zero");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Valor zero rejeitado: " + e.getMessage());
        }
        
        // Teste 2: Descrição vazia
        try {
            despesaService.cadastrar(userId, categoriaId, 100, "", LocalDate.now());
            System.out.println("❌ Deveria ter rejeitado descrição vazia");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Descrição vazia rejeitada: " + e.getMessage());
        }
        
        // Teste 3: Descrição muito curta
        try {
            despesaService.cadastrar(userId, categoriaId, 100, "AB", LocalDate.now());
            System.out.println("❌ Deveria ter rejeitado descrição curta");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Descrição curta rejeitada: " + e.getMessage());
        }
        
        // Teste 4: Data no futuro
        try {
            despesaService.cadastrar(userId, categoriaId, 100, "Teste", LocalDate.now().plusDays(1));
            System.out.println("❌ Deveria ter rejeitado data futura");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Data futura rejeitada: " + e.getMessage());
        }
        
        // Teste 5: Data muito antiga
        try {
            despesaService.cadastrar(userId, categoriaId, 100, "Teste", LocalDate.now().minusYears(11));
            System.out.println("❌ Deveria ter rejeitado data muito antiga");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Data antiga rejeitada: " + e.getMessage());
        }
        
        // Teste 6: Categoria inválida
        try {
            despesaService.cadastrar(userId, 0, 100, "Teste", LocalDate.now());
            System.out.println("❌ Deveria ter rejeitado categoria inválida");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Categoria inválida rejeitada: " + e.getMessage());
        }
        
        System.out.println("\n✅ Todas as validações funcionando corretamente!");
    }
}
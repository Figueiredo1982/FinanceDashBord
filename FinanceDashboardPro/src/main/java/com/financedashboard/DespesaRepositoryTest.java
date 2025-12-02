package com.financedashboard;

import com.financedashboard.config.DBConnection;
import com.financedashboard.model.Categoria;
import com.financedashboard.model.Despesa;
import com.financedashboard.repository.CategoriaRepository;
import com.financedashboard.repository.DespesaRepository;

import java.time.LocalDate;
import java.util.List;

public class DespesaRepositoryTest {
    
    public static void main(String[] args) {
        System.out.println("🧪 TESTANDO REPOSITORIES DE DESPESA E CATEGORIA");
        System.out.println("=" .repeat(60));
        
        // Inicializar banco
        DBConnection.initializeDatabase();
        
        testCategoriaRepository();
        testDespesaRepository();
        
        System.out.println("\n✅ TODOS OS TESTES CONCLUÍDOS!");
        System.out.println("=" .repeat(60));
        
        DBConnection.closeConnection();
    }
    
    private static void testCategoriaRepository() {
        System.out.println("\n📁 TESTE 1: CategoriaRepository");
        System.out.println("-" .repeat(40));
        
        CategoriaRepository categoriaRepo = new CategoriaRepository();
        
        // Buscar categorias de despesa
        List<Categoria> categoriasDespesa = categoriaRepo.findByTipo("DESPESA");
        System.out.println("✅ Categorias de DESPESA encontradas: " + categoriasDespesa.size());
        
        for (Categoria cat : categoriasDespesa) {
            System.out.println("   - " + cat.getNome() + " (ID: " + cat.getId() + ")");
        }
        
        // Buscar uma categoria específica
        if (!categoriasDespesa.isEmpty()) {
            Categoria primeira = categoriasDespesa.get(0);
            Categoria buscada = categoriaRepo.findById(primeira.getId());
            System.out.println("✅ Categoria buscada por ID: " + buscada.getNome());
        }
    }
    
    private static void testDespesaRepository() {
        System.out.println("\n💸 TESTE 2: DespesaRepository");
        System.out.println("-" .repeat(40));
        
        DespesaRepository despesaRepo = new DespesaRepository();
        int userId = 1; // ID do usuário admin
        
        // 1. Inserir despesas de teste
        System.out.println("\n📝 Inserindo despesas de teste...");
        
        Despesa despesa1 = new Despesa(userId, 1, 150.50, "Supermercado", LocalDate.now());
        Despesa despesa2 = new Despesa(userId, 2, 45.00, "Uber", LocalDate.now().minusDays(1));
        Despesa despesa3 = new Despesa(userId, 3, 800.00, "Aluguel", LocalDate.now().minusDays(5));
        
        boolean inserted1 = despesaRepo.insert(despesa1);
        boolean inserted2 = despesaRepo.insert(despesa2);
        boolean inserted3 = despesaRepo.insert(despesa3);
        
        System.out.println(inserted1 ? "✅ Despesa 1 inserida (ID: " + despesa1.getId() + ")" : "❌ Falha ao inserir despesa 1");
        System.out.println(inserted2 ? "✅ Despesa 2 inserida (ID: " + despesa2.getId() + ")" : "❌ Falha ao inserir despesa 2");
        System.out.println(inserted3 ? "✅ Despesa 3 inserida (ID: " + despesa3.getId() + ")" : "❌ Falha ao inserir despesa 3");
        
        // 2. Listar todas as despesas
        System.out.println("\n📋 Listando todas as despesas...");
        List<Despesa> todasDespesas = despesaRepo.findByUserId(userId);
        System.out.println("✅ Total de despesas: " + todasDespesas.size());
        
        for (Despesa d : todasDespesas) {
            System.out.println(String.format("   - ID: %d | %s | %s | R$ %.2f", 
                d.getId(), d.getCategoriaNome(), d.getDescricao(), d.getValor()));
        }
        
        // 3. Calcular total
        double total = despesaRepo.calcularTotalByUserId(userId);
        System.out.println("\n💰 Total de despesas: R$ " + String.format("%.2f", total));
        
        // 4. Atualizar uma despesa
        if (!todasDespesas.isEmpty()) {
            System.out.println("\n✏️ Atualizando despesa...");
            Despesa paraAtualizar = todasDespesas.get(0);
            paraAtualizar.setValor(200.00);
            paraAtualizar.setDescricao("Supermercado (ATUALIZADO)");
            
            boolean updated = despesaRepo.update(paraAtualizar);
            System.out.println(updated ? "✅ Despesa atualizada" : "❌ Falha ao atualizar");
            
            // Buscar novamente para confirmar
            Despesa atualizada = despesaRepo.findById(paraAtualizar.getId());
            System.out.println("   Valor atualizado: R$ " + atualizada.getValor());
        }
        
        // 5. Deletar uma despesa
        if (todasDespesas.size() > 1) {
            System.out.println("\n🗑️ Deletando despesa...");
            Despesa paraDeletar = todasDespesas.get(todasDespesas.size() - 1);
            boolean deleted = despesaRepo.delete(paraDeletar.getId());
            System.out.println(deleted ? "✅ Despesa deletada (ID: " + paraDeletar.getId() + ")" : "❌ Falha ao deletar");
        }
        
        // 6. Contar despesas restantes
        int count = despesaRepo.countByUserId(userId);
        System.out.println("\n📊 Despesas restantes: " + count);
    }
}
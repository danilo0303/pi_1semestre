package com.mycompany.projeto_integrador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TesteConexao {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE CONEXAO E PERGUNTAS ===");
        
        // Teste 1: Conexão
        try {
            Connection conn = Conexao.conectar();
            System.out.println("[OK] Conexao com banco estabelecida");
            conn.close();
        } catch (Exception e) {
            System.out.println("[ERRO] Conexao falhou: " + e.getMessage());
            return;
        }
        
        // Teste 2: Carregar perguntas faceis
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM perguntas WHERE dificuldade = ?")) {
            
            stmt.setString(1, "Fácil");
            ResultSet rs = stmt.executeQuery();
            int count = 0;
            while (rs.next()) {
                if (count == 0) {
                    System.out.println("[OK] Primeira pergunta facil: " + rs.getString("pergunta").substring(0, 30) + "...");
                    System.out.println("     opcao_a: " + rs.getString("opcao_a"));
                    System.out.println("     resposta_correta: " + rs.getString("resposta_correta"));
                }
                count++;
            }
            System.out.println("[OK] Total perguntas faceis: " + count);
        } catch (Exception e) {
            System.out.println("[ERRO] Perguntas faceis: " + e.getMessage());
            e.printStackTrace();
        }

        // Teste 3: Carregar perguntas dificeis
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM perguntas WHERE dificuldade = ?")) {
            
            stmt.setString(1, "Difícil");
            ResultSet rs = stmt.executeQuery();
            int count = 0;
            while (rs.next()) { count++; }
            System.out.println("[OK] Total perguntas dificeis: " + count);
        } catch (Exception e) {
            System.out.println("[ERRO] Perguntas dificeis: " + e.getMessage());
        }

        // Teste 4: Inserir pergunta de teste
        try {
            Conexao.inserirPergunta("Pergunta teste automatico", "Fácil", "Alt A", "Alt B", "Alt C", "Alt D", "A");
            System.out.println("[OK] Pergunta de teste inserida com sucesso");
        } catch (Exception e) {
            System.out.println("[ERRO] Inserir pergunta: " + e.getMessage());
        }

        // Teste 5: Verificar se a pergunta foi inserida
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM perguntas WHERE pergunta = 'Pergunta teste automatico'");
            if (rs.next()) {
                int found = rs.getInt(1);
                System.out.println(found > 0 ? "[OK] Pergunta encontrada no banco!" : "[ERRO] Pergunta NAO encontrada!");
            }
            // Limpar teste
            stmt.execute("DELETE FROM perguntas WHERE pergunta = 'Pergunta teste automatico'");
        } catch (Exception e) {
            System.out.println("[ERRO] Verificar pergunta: " + e.getMessage());
        }
        
        // Teste 6: Verificar usuario logado
        System.out.println("[INFO] Conexao.usuarioLogado = " + Conexao.usuarioLogado);
        
        System.out.println("=== FIM DOS TESTES ===");
    }
}

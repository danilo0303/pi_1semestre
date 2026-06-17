package com.mycompany.projeto_integrador;

public class Projeto_integrador {

    public static void main(String[] args) {
        // Inicializa o banco de dados antes da primeira tela aparecer
        Conexao.inicializarBanco();

        // Abre a tela inicial
        java.awt.EventQueue.invokeLater(() -> {
            new TelaInicio().setVisible(true);
        });
    }
}

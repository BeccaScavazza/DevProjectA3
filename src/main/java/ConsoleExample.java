package com.example.util;

import java.util.ArrayList;
import java.util.List;
import java.util.InputMismatchException;
import java.util.Scanner;

// Exemplo de herança: Gerente e Desenvolvedor herdam de Funcionario
class Funcionario {
    String nome;
    
    public Funcionario(String nome) {
        this.nome = nome;
    }
    
    // Polimorfismo: este método será sobrescrito nas subclasses
    public void trabalhar() {
        System.out.println(nome + " está trabalhando em uma tarefa.");
    }
}

class Gerente extends Funcionario {
    public Gerente(String nome) {
        super(nome);
    }
    
    // Sobrescrita de método (Override)
    @Override
    public void trabalhar() {
        System.out.println(nome + " está gerenciando a equipe.");
    }
}

class Desenvolvedor extends Funcionario {
    public Desenvolvedor(String nome) {
        super(nome);
    }
    
    // Sobrescrita de método (Override)
    @Override
    public void trabalhar() {
        System.out.println(nome + " está escrevendo código.");
    }
}

public class ConsoleExample {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Demonstracao de Funcionalidades ---");
        
        // Exemplo de Coleção (ArrayList)
        List<Funcionario> funcionarios = new ArrayList<>();
        
        // Criando objetos das classes que herdam de Funcionario
        funcionarios.add(new Gerente("Ana"));
        funcionarios.add(new Desenvolvedor("Bruno"));
        
        // Exemplo de Polimorfismo e Herança em ação
        for (Funcionario f : funcionarios) {
            f.trabalhar();
        }

        // Exemplo de Tratamento de Erros (try/catch)
        try {
            System.out.println("\nPor favor, digite um numero para testar o tratamento de erros:");
            int numero = scanner.nextInt();
            System.out.println("Voce digitou o numero: " + numero);
        } catch (InputMismatchException e) {
            System.out.println("Erro: A entrada nao e um numero. Por favor, reinicie e tente novamente.");
        } finally {
            scanner.close();
        }
    }
}
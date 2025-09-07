package com.ebac.reflections;

import java.lang.reflect.AnnotatedElement;

/**
 * Classe principal que demonstra a leitura de uma anotação em tempo de execução
 * usando Java Reflection.
 */
public class Main {
    public static void main(String[] args) {
        // Obtém o objeto Class que representa a classe Cliente.
        Class<?> classeCliente = Cliente.class;

        // Verifica se a anotação @Tabela está presente na classe.
        if (classeCliente.isAnnotationPresent(Tabela.class)) {
            // Se estiver presente, obtém a anotação.
            Tabela tabela = classeCliente.getAnnotation(Tabela.class);

            // Lê o valor da anotação e o imprime no console.
            String nomeDaTabela = tabela.value();
            System.out.println("O nome da tabela para a classe Cliente é: " + nomeDaTabela);

        } else {
            System.out.println("A anotação @Tabela não está presente nesta classe.");
        }
    }
}
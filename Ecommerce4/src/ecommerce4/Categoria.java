/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecommerce4;

import java.util.ArrayList;
import java.util.List;

class Categoria implements Componente {
       private String nome;//armazenando o nome da categoria
       private List<Componente> componentes = new ArrayList<>();  // lista que armazena os componentes (subcategorias ou produtos) da categoria

    public Categoria(String nome) {
        // inicializa o atributo nome com o valor recebido no parâmetro
        this.nome = nome;
    }

    // método para adicionar um componente (subcategoria ou produto) na lista de componentes
    public void adicionar(Componente componente) {
        if (componente == null) {// verifica se o componente é nulo e lança uma exceção caso seja
            throw new IllegalArgumentException("Componente não pode ser nulo.");
        }
        componentes.add(componente);// adiciona o componente na lista de componentes
    }

    // sobrescreve o método exibir da interface componente
    @Override
    public void exibir() {
        exibirComIdentacao(0);// chama o método exibirComIdentacao, iniciando com o nível 0
    }

    // método de exibição/impressão na tela
    // seria melhor apenas ter usado espaços a mais no momento de imprimir?
    private void exibirComIdentacao(int nivel) {
        System.out.println("  ".repeat(nivel) + "Categoria: " + nome);// imprime o nome da categoria com a indentação correspondente ao nível atual
        for (Componente componente : componentes) {// percorre a lista de componentes
            if (componente instanceof Categoria) {// se o componente for uma instância de categoria, chama o método exibirComIdentacao recursivamente
                ((Categoria) componente).exibirComIdentacao(nivel + 1);
            } else {// caso contrário, exibe o componente com a indentação apropriada
                System.out.print("  ".repeat(nivel + 1));
                componente.exibir();
            }
        }
    }
}

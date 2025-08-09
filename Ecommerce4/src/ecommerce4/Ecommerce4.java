/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ecommerce4;

/**
 *
 * @author sophi
 */
public class Ecommerce4 {
   
    public static Categoria criarHierarquia() {
        
        Categoria eletronicos = new Categoria("Eletronicos");// cria uma categoria chamada eletronicos, se acento
        Categoria computadores = new Categoria("Computadores");// cria uma subcategoria chamada computadores
        computadores.adicionar(new Produto("Notebook"));// adiciona um produto chamado notebook na subcategoria computadores
        computadores.adicionar(new Produto("Desktop"));// adiciona um produto chamado desktop na subcategoria computadores

        
        Categoria smartphones = new Categoria("Smartphones");// cria uma subcategoria chamada smartphones
        smartphones.adicionar(new Produto("iPhone"));// adiciona um produto chamado iphone na subcategoria smartphones
        smartphones.adicionar(new Produto("Samsung Galaxy"));// adiciona um produto chamado samsung galaxy na subcategoria smartphones
        eletronicos.adicionar(computadores);// adiciona a subcategoria computadores na categoria eletronicos
        eletronicos.adicionar(smartphones);// adiciona a subcategoria smartphones na categoria eletronicos

        return eletronicos;// retorna a categoria eletronicos, que agora contém todas as subcategorias e produtos

    }

    public static void main(String[] args) {
        Categoria eletronicos = criarHierarquia(); // cria a hierarquia de categorias e produtos chamando o método criarHierarquia
        eletronicos.exibir();// exibe a hierarquia de categorias e produtos no console
    }
}
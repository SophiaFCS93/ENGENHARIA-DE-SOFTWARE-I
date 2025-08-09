/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecommerce4;

// Classe folha: Produto
// define um atributo privado chamado "nome"
// vai inicialiar umatributo que vai receber o NOME como parametro
class Produto implements Componente { 
    private String nome;

    public Produto(String nome) {
        this.nome = nome;
        //inicializando o atributo NOME com o valor recebido no parametro
    }


    @Override
    public void exibir() {
        System.out.println("Produto: " + nome);
        //exibir o nome do produto
    }
}



package caixeiroviajantefb;

import java.util.Scanner;

public class CaixeiroViajanteFB {

    public static void main(String[] args) {
        TempoExecucao tempo = new TempoExecucao();
        Scanner in = new Scanner(System.in);

        tempo.iniciarContagem();
        
//------------------------------------------------------------------------------------------------------------------------------

        
        System.out.println("Escolha a quantidade de cidades do problema do caxeiro viajante (2 a 14 cidades):");
        int cidade = in.nextInt();
        
        Grafo caminho = new Grafo(cidade); 
       
       caminho.geraInstancia();
       caminho.imprimeXY(cidade, cidade, caminho.getGrafo());

       Rota rotas = new Rota(caminho.getGrafo(), cidade);
       rotas.geraMenorRota(cidade);

       
//------------------------------------------------------------------------------------------------------------------------------
        
       tempo.finalizarContagem();
       tempo.calculaTempoTotalMili();
       long convertido = tempo.converteTempoMiliParaS();
       
       System.out.println("Tempo de Execucao: " + convertido + " em segundos");
    }
    
}
 
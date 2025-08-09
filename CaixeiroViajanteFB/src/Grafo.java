package caixeiroviajantefb;

import java.util.Random;

public class Grafo {
    private int tamanhoGrafo;
    private int[][] grafo;
    

    public Grafo(int tamanhoGrafo) {
        this.tamanhoGrafo = tamanhoGrafo;
        this.grafo = new int[tamanhoGrafo][tamanhoGrafo];
    }
    
       
    public void geraInstancia(){    
        Random gerador = new Random(); 
        
        int i, j, contador=0;
        for(i=0; i<this.tamanhoGrafo; i++){
            for(j=0; j<this.tamanhoGrafo; j++){
                if(i==j){   //zera a diagonal pois o caminho de um ponto para ele mesmo e zero
                    this.grafo[i][j]=0;
                }
                else{   //caso nao fizesse parte da diagonal 
                    do{
                        int distanciaAleatoria = gerador.nextInt(); //gera uma distancia aleatoria
                        this.grafo[i][j]=distanciaAleatoria%100; //coloca a distancia aleatoria no caminho do ponto i para j
                        this.grafo[j][i]=this.grafo[i][j]; // coloca a mesma distancia, pois o caminho j-i e igual ao i-j
                    }while(this.grafo[i][j]<=0);    //vai repetir ate a distancia ser positiva e maior que zero
                }
                if(i==this.tamanhoGrafo-1){ //quando termina a linha a coluna tem que ser adiantada para nao sobrescrever os caminhos ja preenchidos
                    contador++;
                    j=contador;
                }
                
            }
        }
    }
    
    public void imprimeXY(int x, int y,int[][] matriz){
        int i, j;
        for(i=0; i<x; i++){
            for(j=0; j<y; j++){
                System.out.print(matriz[i][j]+" ");
            }
            System.out.print("\n");
        }
    }
    
    
    
    
//--------------------------------------------------------------------------

    public int getTamanhoGrafo() {
        return tamanhoGrafo;
    }

    public void setTamanhoGrafo(int tamanhoGrafo) {
        this.tamanhoGrafo = tamanhoGrafo;
    }

    public int[][] getGrafo() {
        return grafo;
    }

    public void setGrafo(int[][] grafo) {
        this.grafo = grafo;
    }
   
    
    
}


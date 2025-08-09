package caixeiroviajantefb;

public class Rota {
    private int[][] todasRotas; //recebe grafo[][]
    private int[] menorRota;    //vetor guarda menor rota
    private int tamanhoMenorRota;   //distância

    public Rota(int[][] todasRotas, int qCidades) {
        this.todasRotas = todasRotas;
        this.menorRota = new int[qCidades]; //tem q ser cidade +1
        this.tamanhoMenorRota = 0;
    }
    
    public void geraMenorRota(int qCidades){
        this.menorRota = geraVetor(qCidades);
        
        determinaRotas();
    }
    
    private static int[] geraVetor(int qCidades){   //tá ok
        int[] vet=new int[qCidades];
        for(int i=0; i<qCidades; i++){
            vet[i]=i;
        }
        return vet;
    }
    
    private void determinaRotas(){
          
    }
    
//--------------------------------------------------------------------------------------
    //getters e setters 

    public int[][] getTodasRotas() {
        return todasRotas;
    }

    public void setTodasRotas(int[][] todasRotas) {
        this.todasRotas = todasRotas;
    }

    public int[] getMenorRota() {
        return menorRota;
    }

    public void setMenorRota(int[] menorRota) {
        this.menorRota = menorRota;
    }

    public int getTamanhoMenorRota() {
        return tamanhoMenorRota;
    }

    public void setTamanhoMenorRota(int tamanhoMenorRota) {
        this.tamanhoMenorRota = tamanhoMenorRota;
    }

}
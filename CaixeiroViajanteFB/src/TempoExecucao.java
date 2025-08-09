package caixeiroviajantefb;

public class TempoExecucao {
    private long tempoInicial;
    private long tempoFinal;
    private long tempoTotal;
    
    public TempoExecucao() {    //construtor da classe
        this.tempoInicial = 0;
        this.tempoFinal = 0;
        this.tempoTotal = 0;
    }
    
    public void iniciarContagem(){  //inicia a contagem do tempo de execução
        this.tempoInicial= System.currentTimeMillis();
    }
    
    public void finalizarContagem(){    //finaliza a contagem do tempo de execução
        this.tempoFinal = System.currentTimeMillis();
    }
    
    public void calculaTempoTotalMili(){    //faz calcula o tempo total de execução em milissegundos
        this.tempoTotal = this.tempoFinal - this.tempoInicial;
    }
    
    public long converteTempoMiliParaS(){ //conveter o tempo de execução de milissegundos para segundos
        this.tempoTotal = this.tempoTotal/1000;
        return this.tempoTotal;
    }

//---------------------------------------------------------------------------------------------------------
    //getter e setter dos campos da classe
    
    public long getTempoInicial() {
        return tempoInicial;
    }

    public void setTempoInicial(long tempoInicial) {
        this.tempoInicial = tempoInicial;
    }

    public long getTempoFinal() {
        return tempoFinal;
    }

    public void setTempoFinal(long tempoFinal) {
        this.tempoFinal = tempoFinal;
    }

    public long getTempoTotal() {
        return tempoTotal;
    }

    public void setTempoTotal(long tempoTotal) {
        this.tempoTotal = tempoTotal;
    }
    
}
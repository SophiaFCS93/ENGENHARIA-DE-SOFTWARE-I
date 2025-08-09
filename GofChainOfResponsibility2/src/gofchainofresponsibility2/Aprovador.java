package gofchainofresponsibility2;

abstract class Aprovador {
    protected Aprovador proximoAprovador;

    public void setProximo(Aprovador aprovador) {
        this.proximoAprovador = aprovador;
    }

    public abstract void processarSolicitacao(SolicitacaoReembolso solicitacao);
}
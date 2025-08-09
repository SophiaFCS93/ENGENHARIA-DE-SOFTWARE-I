package gofchainofresponsibility2;

class Supervisor extends Aprovador {
    @Override
    public void processarSolicitacao(SolicitacaoReembolso solicitacao) {
        if (solicitacao.getValor() <= 1000) {
            System.out.println("Supervisor aprovou o reembolso de R$" + solicitacao.getValor() + ": " + solicitacao.getDescricao());
        } else if (proximoAprovador != null) {
            proximoAprovador.processarSolicitacao(solicitacao);
        }
    }
}

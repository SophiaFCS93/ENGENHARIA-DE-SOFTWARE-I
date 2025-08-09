
package gofchainofresponsibility2;

public class GofChainOfResponsibility2 {
    public static void main(String[] args) {
        // Instancia os aprovadores
        Aprovador supervisor = new Supervisor();
        Aprovador gerente = new Gerente();
        Aprovador diretor = new Diretor();

        // Configura a cadeia de responsabilidade
        supervisor.setProximo(gerente);
        gerente.setProximo(diretor);

        // Cria as solicitações de reembolso
        SolicitacaoReembolso solicitacao1 = new SolicitacaoReembolso(500, "Reembolso de material de escritório");
        SolicitacaoReembolso solicitacao2 = new SolicitacaoReembolso(2000, "Reembolso de treinamento");
        SolicitacaoReembolso solicitacao3 = new SolicitacaoReembolso(7000, "Reembolso de viagem internacional");
        SolicitacaoReembolso solicitacao4 = new SolicitacaoReembolso(50000, "Reembolso de projeto especial");

        // Processa as solicitações
        supervisor.processarSolicitacao(solicitacao1);
        supervisor.processarSolicitacao(solicitacao2);
        supervisor.processarSolicitacao(solicitacao3);
        supervisor.processarSolicitacao(solicitacao4);
    }
}
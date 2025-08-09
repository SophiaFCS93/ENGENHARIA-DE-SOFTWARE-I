/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gofchainofresponsibility2;

class Diretor extends Aprovador {
    @Override
    public void processarSolicitacao(SolicitacaoReembolso solicitacao) {
        if (solicitacao.getValor() > 5000 && solicitacao.getValor() < 50000) {
            System.out.println("Diretor aprovou o reembolso de R$" + solicitacao.getValor() + ": " + solicitacao.getDescricao());
        } else if (proximoAprovador != null) {
            proximoAprovador.processarSolicitacao(solicitacao);
        } else {
            System.out.println("Nenhum aprovador disponível para o reembolso de R$" + solicitacao.getValor() + ": " + solicitacao.getDescricao());
        }
    }
}

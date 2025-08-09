
package gofchainofresponsibility2;

class SolicitacaoReembolso {
    private double valor;
    private String descricao;

    public SolicitacaoReembolso(double valor, String descricao) {
        this.valor = valor;
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public String getDescricao() {
        return descricao;
    }
}

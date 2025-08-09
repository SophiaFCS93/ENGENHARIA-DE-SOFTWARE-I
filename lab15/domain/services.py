from domain.models import NotaFiscal

class NotaFiscalService:

    def __init__(self, db_adapter):
        self.db = db_adapter
    
    def obter_produtos(self):
        query = "SELECT id_produto, descricao, preco_venda FROM produto"
        return self.db.fetch_all(query)

    def obter_vendas(self):
        query = """
                SELECT NF.id_nota_fiscal, P.descricao, P.preco_venda, NFI.quantidade
                FROM NOTA_FISCAL NF JOIN NOTA_FISCAL_ITENS NFI ON NF.id_nota_fiscal = NFI.id_nota_fiscal
	            JOIN PRODUTO P ON P.id_produto = NFI.id_produto
                ORDER BY NF.id_nota_fiscal, NFI.seq_item;
                """
        return self.db.fetch_all(query)
    
    def salvar_nota_fiscal(self, nota_fiscal: NotaFiscal):
        # Salvar nota fiscal
        query_nota = "INSERT INTO nota_fiscal (id_nota_fiscal) VALUES (default) RETURNING id_nota_fiscal"
        nota_id = self.db.execute(query_nota)

        # Salvar itens da nota fiscal
        seq = 0
        for item in nota_fiscal.itens:
            query_item = """
            INSERT INTO nota_fiscal_itens (id_nota_fiscal, seq_item, id_produto, quantidade, preco_venda)
            VALUES (%s, %s, %s, %s, %s)
            """
            seq = seq+1
            self.db.execute(query_item, (nota_id, seq, item.produto.id_produto, item.quantidade, item.produto.preco_venda)) 
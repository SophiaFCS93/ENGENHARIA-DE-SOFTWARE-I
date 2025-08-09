from flask import Flask, request, jsonify

from adapters.database_adapter import DatabaseAdapter
from domain.services import NotaFiscalService
from domain.models import NotaFiscal, NotaFiscalItens, Produto

#cross-origin resouce sharing
from flask_cors import CORS

app = Flask(__name__)
CORS(app)

DATABASE_URL = "postgresql://postgres:postgres@localhost/lab15"
db_adapter = DatabaseAdapter(DATABASE_URL)
nota_service = NotaFiscalService(db_adapter) 

@app.route('/obterProdutos', methods=['GET'])
def obterProdutos():
    try:
        produtos = nota_service.obter_produtos()
        if not produtos:
            return jsonify({"message": "Nenhum produto encontrado."}), 404
        return jsonify(produtos)
    except Exception as e:
        return jsonify({"error": str(e)}), 500 


@app.route('/salvarNotaFiscal', methods=['POST'])
def salvarNotas():
    data = request.json
    itens_data = data['itens']
    nota_fiscal = NotaFiscal()
    itens = []
    
    # Itera sobre cada item em itens_data
    for item in itens_data:
        # Cria um novo objeto Produto com os dados de produto
        produto = Produto(item['produtoId'], descricao=None, preco_venda=item['precoVenda'])

        # Cria um novo objeto ItemNota com os dados do item
        item_nota = NotaFiscalItens(
            produto=produto,
            quantidade=item['qtdeComprada']
        )

        # Adiciona o item criado à lista de itens
        itens.append(item_nota)
        # Agora que todos os itens foram criados, adicionamos à lista de itens da nota fiscal
    nota_fiscal.itens.extend(itens)

    # Salva a nota fiscal e seus itens
    nota_id = nota_service.salvar_nota_fiscal(nota_fiscal)
    return jsonify({"message": "Nota fiscal salva com sucesso!", "nota_id": nota_id}), 201 


@app.route('/obterVendas', methods=['GET'])
def obterVendas():
    try:
        data = nota_service.obter_vendas()
        
        vendas_estruturadas = {}
        for venda in data:
            nota_id = venda["id_nota_fiscal"]
            if nota_id not in vendas_estruturadas:
                vendas_estruturadas[nota_id] = {
                    "id_nota_fiscal": nota_id,
                    "data_emissao": venda["data_emissao"],
                    "itens": []
                }
            
            item = {
                "descricao": venda["descricao"],
                "preco_venda": venda["preco_venda"],
                "quantidade": venda["quantidade"]
            }
            vendas_estruturadas[nota_id]["itens"].append(item)

        vendas_formatadas = list(vendas_estruturadas.values())

        if not vendas_formatadas:
            return jsonify({"message": "Nenhuma venda encontrada."}), 404
        
        return jsonify({"vendas": vendas_formatadas})
    
    except Exception as e:
        return jsonify({"error": str(e)}), 500



if __name__ == '__main__':
    app.run(debug=True) 
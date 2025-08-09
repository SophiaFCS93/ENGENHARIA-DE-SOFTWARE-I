let produtos = [];
let itensNota = [];
let totalCompra = 0;
const apiUrl = "http://127.0.0.1:5000";

// Espera o DOM estar carregado
document.addEventListener("DOMContentLoaded", function () {
    carregarProdutos();
});

// Carrega os produtos do endpoint e popula o select
async function carregarProdutos() {
    try {
        const response = await fetch(`${apiUrl}/obterProdutos`);
        if (!response.ok) {
            throw new Error(`Erro ao carregar produtos: ${response.statusText}`);
        }
        produtos = await response.json();
        if (!Array.isArray(produtos) || produtos.length === 0) {
            throw new Error("Nenhum produto encontrado.");
        }
        const produtoSelect = document.getElementById('produto');
        produtoSelect.innerHTML = ""; // Limpa o select antes de adicionar opções
        produtos.forEach(produto => {
            if (!produto.id_produto || !produto.descricao || !produto.preco_venda) {
                console.warn("Produto com dados inválidos:", produto);
                return; // Ignora produtos inválidos
            }
            const option = document.createElement('option');
            option.value = produto.id_produto;
            option.textContent = produto.descricao; // Exibe apenas a descrição no select

            produtoSelect.appendChild(option);
        });
        // Exibe o preço do primeiro produto no campo readonly
        if (produtos.length > 0) {
            exibirPreco();
        }
    } catch (error) {
        console.error("Erro ao carregar produtos:", error.message);
        alert("Falha ao carregar produtos. Tente novamente mais tarde.");
    }
}

// Atualiza o preço no campo readonly ao selecionar um produto
function exibirPreco() {
    const produtoSelect = document.getElementById('produto');
    const precoInput = document.getElementById('preco');
    const produtoId = produtoSelect.value;
    const produto = produtos.find(p => p.id_produto == produtoId);
    if (produto) {
        const precoVenda = parseFloat(produto.preco_venda);
        precoInput.value = `R$ ${precoVenda.toFixed(2)}`;
    } else {
        precoInput.value = ""; // Limpa o campo se o produto não for encontrado
    }
}

// Adiciona um item à nota fiscal
function addItem() {
    const produtoSelect = document.getElementById('produto');
    const qtdeInput = document.getElementById('qtde');
    const produtoId = produtoSelect.value;
    const qtde = parseInt(qtdeInput.value, 10);
    if (!produtoId || isNaN(qtde) || qtde <= 0) {
        alert("Selecione um produto válido e informe uma quantidade maior que 0.");
        return;
    }
    const produto = produtos.find(p => p.id_produto == produtoId);
    if (!produto) {
        alert("Produto não encontrado.");
        return;
    }
    const precoVenda = parseFloat(produto.preco_venda);
    if (isNaN(precoVenda)) {
        alert("Preço inválido para o produto selecionado.");
        return;
    }
    const item = {
        produto: produto,
        qtdeComprada: qtde,
        preco_venda: precoVenda,
        totalItem: qtde * precoVenda
    };
    itensNota.push(item);
    totalCompra += item.totalItem;
    atualizarItensNota();
    qtdeInput.value = ""; // Limpa o campo de quantidade
}

// Atualiza a exibição dos itens e do total da compra
function atualizarItensNota() {
    const itensContainer = document.getElementById('itens');
    itensContainer.innerHTML = ""; // Limpa os itens anteriores
    itensNota.forEach(item => {
        const itemText = `${item.qtdeComprada} - ${item.produto.descricao} por R$
       ${item.produto.preco_venda} = R$ ${item.totalItem.toFixed(2)}`;
        const itemElement = document.createElement('div');
        itemElement.textContent = itemText;
        itensContainer.appendChild(itemElement);
    });
    const totalElement = document.getElementById('total');
    totalElement.textContent = `Total da Compra: R$ ${totalCompra.toFixed(2)}`;
}

// Finaliza a compra e envia os dados para o backend
function finalizarCompra() {
    if (itensNota.length === 0) {
        alert("Adicione itens à nota antes de finalizar a compra.");
        return;
    }
    const notaFiscal = {
        itens: itensNota.map(item => ({
            produtoId: item.produto.id_produto,
            precoVenda: parseFloat(item.produto.preco_venda), // Ajuste para enviar o preço como número
            qtdeComprada: item.qtdeComprada
        }))
    };
    fetch(`${apiUrl}/salvarNotaFiscal`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(notaFiscal)
    })
        .then(response => {
            if (!response.ok) {
                throw new Error("Erro ao salvar nota fiscal.");
            }
            return response.json();
        })
        .then(data => {
            alert("Compra finalizada com sucesso!");
            itensNota = [];
            totalCompra = 0;
            atualizarItensNota();
        })
        .catch(error => {
            console.error("Erro ao salvar nota fiscal:", error);
            alert("Erro ao finalizar compra. Tente novamente.");
        });
} 
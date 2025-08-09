let produtos = [];
let itensNota = [];
let totalCompra = 0;

const apiUrl = "http://127.0.0.1:5000";

document.addEventListener("DOMContentLoaded", function () {
    carregarVendas();
});


async function carregarVendas() {
    try {
        const response = await fetch(`${apiUrl}/obterVendas`);
        if (!response.ok) {
            throw new Error(`Erro ao carregar vendas: ${response.statusText}`);
        }
        data = await response.json();
        vendas = data["vendas"]

        vendas.forEach(venda => {
            console.log(venda);
        })

        if (!Array.isArray(vendas) || vendas.length === 0) {
            throw new Error("Nenhuma venda encontrado.");
        }

        let tbody = document.querySelector("tbody");

        vendas.forEach(venda => {
            let tr = document.createElement("tr");
            
            let id_cell = document.createElement("td");
            id_cell.textContent = venda.id_nota_fiscal

            let d_cell = document.createElement("td");
            d_cell.textContent = venda.descricao

            let q_cell = document.createElement("td");
            q_cell.textContent = venda.quantidade

            let p_cell = document.createElement("td");
            p_cell.textContent = `R$ ${venda.preco_venda}`

            tr.appendChild(id_cell)
            tr.appendChild(d_cell)
            tr.appendChild(p_cell)
            tr.appendChild(q_cell)

            tbody.appendChild(tr);
        })
        
        
    } catch (error) {
        console.error("Erro ao carregar vendas:", error.message);
        alert("Falha ao carregar vendas. Tente novamente mais tarde.");
    }
}
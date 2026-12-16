package carrinhodecompras.produtos;

import carrinhodecompras.produtos.Produto;
import com.sun.source.doctree.ReturnTree;

public class Pedido {

    private String cliente;
    private Produto[] itens;
    private double total;
    private int qtdItens;

    // Método publico 
    public void adicionarProduto(Produto p) {
        if (this.qtdItens < this.itens.length) {
            if (p.baixarEstoque(1)) {
                this.itens[this.qtdItens] = p;
                this.total += p.getPreco();
                this.qtdItens++;
            }
        } else {
            System.out.println("Carrinho cheio");
        }
    }

    public void fechamentoPedido() {
        System.out.println("================================================");
        System.out.printf(" CLIENTE: %-38s%n", this.getCliente());
        System.out.println("================================================");
        System.out.printf("  %-20s | %10s | %7s%n", "PRODUTO", "PREÇO", "ESTOQUE");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < this.qtdItens; i++) {
            System.out.printf("- %-20s | R$ %7.2f | %7d%n",
                    this.itens[i].getNome(),
                    this.itens[i].getPreco(),
                    this.itens[i].getEstoque()
            );
        }
        System.out.println("================================================");
        System.out.printf("  %-20s | %10s | %7d%n", "QTD NO CARRINHO", "", this.getQtdItens());
        System.out.printf("  %-20s | R$ %7.2f |%n", "TOTAL DA COMPRA", this.total);
        System.out.println("================================================");
    }
    // Método especiais 

    //
    public Pedido(String cliente, int maxItens) {
        this.cliente = cliente;
        this.itens = new Produto[maxItens];
        this.total = 0;
        this.qtdItens = 0;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Produto[] getItens() {
        return itens;
    }

    public void setItens(Produto[] itens) {
        this.itens = itens;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getQtdItens() {
        return qtdItens;
    }

    public void setQtdItens(int qtdItens) {
        this.qtdItens = qtdItens;
    }

}

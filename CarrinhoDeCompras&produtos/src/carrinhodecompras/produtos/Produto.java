package carrinhodecompras.produtos;

public class Produto {

    private String nome;
    private double preco;
    private int estoque;

    // Método Publico 
    public boolean baixarEstoque(int qtd) {
        if (this.estoque >= qtd) {
            this.setEstoque(this.getEstoque() - qtd);
            return true;
        } else {
            System.out.println("Estoque insuficiente ");
            return false; 
        }
    }

    
    
    
    // Método especial 
    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    // Getters e Setters 
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

}

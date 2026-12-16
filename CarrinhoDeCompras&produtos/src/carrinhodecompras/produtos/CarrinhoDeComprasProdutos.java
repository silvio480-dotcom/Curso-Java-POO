package carrinhodecompras.produtos;

public class CarrinhoDeComprasProdutos {

    public static void main(String[] args) {
        
        Produto pr []= new Produto[2];
        
        pr[0]= new Produto("Cafe", 20.5, 2); 
        pr[1]= new Produto("Bombom", 16.4, 2);      
        
        
        Pedido PD [] =new Pedido[2]; 
    
        PD[0]= new Pedido("José", 4); 
        PD[1]= new Pedido("Maria", 0); 
        
        
        PD[0].adicionarProduto(pr[0]);
        PD[0].adicionarProduto(pr[1]);
        PD[0].adicionarProduto(pr[0]);
        PD[0].adicionarProduto(pr[1]);
        //PD[0].adicionarProduto(pr[1]);
        //pr[0].baixarEstoque(1); 
        
        PD[0].fechamentoPedido();
        
        
        
        
        
        
        
    }     
}

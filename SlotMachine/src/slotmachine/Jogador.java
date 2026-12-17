
package slotmachine;

public class Jogador {
    
    private String nome ; 
    private double saldo; 

    public Jogador(String nome, double saldoInicial) {
        this.nome = nome;
        this.saldo = saldoInicial;
    }
    
    public boolean debitar (double valor ){
        if (valor >0 && this.getSaldo() >=valor){
              this.setSaldo(getSaldo()-valor); 
              return true ; 
          }else {
              return false; 
          }
    
    }
    public void creditar (double valor ) {
        if (valor > 0){
            this.setSaldo(getSaldo()+valor ); 
        }
    }       

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    
    
            
    
}

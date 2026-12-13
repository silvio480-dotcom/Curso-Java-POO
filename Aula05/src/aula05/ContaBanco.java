package aula05;

public class ContaBanco {

    // Atributos 
    public int numConta;
    protected String tipo;
    private String dono;
    private double saldo;
    private boolean status;

    // Métodos 
    
    
    public void estadoAtual (){
        System.out.println("-----------------------");
        System.out.println("Conta: "+this.getNumConta());
        System.out.println("Tipo: "+this.getTipo());
        System.out.println("Dono: "+this.getDono());
        System.out.println("Saldo: "+this.getSaldo());
        System.out.println("Status:"+this.isStatus());
    }
    
    
    public void abriConta(String t) {
        this.setTipo(t);
        this.setStatus(true);
        if ("CC".equals(t)) {
            //this.saldo= 50; 
            this.setSaldo(50);
        } else if ("CP".equals(t)) {
            this.setSaldo(150);
        }
        System.out.println("Conta do(a) "+this.dono+" aberta com sucesso ");
    }

    public void fecharConta() {
        if (this.getSaldo() > 0) {
            System.out.println("Conta não pode ser fechada porque ainda tem dinheiro");
        } else if (this.getSaldo() < 0) {
            System.out.println("Conta não pode ser fechada pois ainda tem débito ");
        } else {
            this.setStatus(false);
            System.out.println("Conta fechada com sucesso !");
        }

    }

    public void depositar(float v) {
        if (this.isStatus()) {
            this.setSaldo(this.getSaldo() + v);
            System.out.println("Deposito realizado na conta de: " + this.getDono());
        } else {
            System.out.println("Impossivel depositar em uma conta fechada!");

        }
    }

    public void sacar(float v ) {
       if (this.isStatus()){
           if (this.getSaldo()>= v){ 
               this.setSaldo(this.getSaldo()-v); 
               System.out.println("Saque realizado na conta de "+this.dono);
           }else {
               System.out.println("Saldo insuficiente para saque !");
           } 
       }else {
           System.out.println("Impossivel sacar de uma conta fechada");
       }
    }

    public void pagarMensal(String t) {
            int v = 0 ; 
        if ("CC".equals(this.getTipo())) {
            v = 12 ;     
        } else if ("CP".equals(this.getTipo())){
            v = 20; 
        }
        if (this.isStatus()){
            this.setSaldo(this.getSaldo()-v);
            System.out.println("Mensalidade paga com sucesso! "+this.getDono());
        }else {
            System.out.println("Impossivel pagar uma conta fechada ");
        }
    }

    // contrutor 
    public void ContaBanco() {
        this.setSaldo(0);
        this.setStatus(false);

    }

    // Getters e setters 
    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

}

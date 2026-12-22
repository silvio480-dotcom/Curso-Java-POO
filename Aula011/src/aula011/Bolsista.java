package aula011;

public class Bolsista extends Aluno {
    
    private float bolsa ; 

    public void renovaBolsa() {
        System.out.println("Renovando bolsa de " + this.getNome());
    }

    @Override
    public void pagarMenssalidade() {
        System.out.println(this.getNome()+"é bolsista! Pagamento facilitado");
    }

    public float getBolsa() {
        return bolsa;
    }

    public void setBolsa(float bolsa) {
        this.bolsa = bolsa;
    }

    
     
    
    
    
    
    
}

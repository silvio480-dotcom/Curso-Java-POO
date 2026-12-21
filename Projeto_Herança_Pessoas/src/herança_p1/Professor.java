package herança_p1;
public class Professor extends Pessoa{

private String especialidade ;
private double salario; 

    
public void receberAum (double salario){
    this.salario+=salario; 
    System.out.printf("%s Recebeu Aumento de %.2f \n",this.getNome(),this.salario);
    
    
    
}

    public Professor() {
        
        this.salario = 0;
    }






    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
  


    
}

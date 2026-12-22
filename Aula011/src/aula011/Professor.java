
package aula011;

public class Professor extends Pessoa {
    private String especialidade ; 
    private double Salario ;
    
    
    public void receberAumento(double aum){
        this.Salario+= aum ; 
        
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double Salario) {
        this.Salario = Salario;
    }
    
    
    
}

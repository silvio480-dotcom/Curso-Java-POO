package aula011;
public class Tecnico extends Aluno{
    
    private double registroProfissional; 
    
    public void praticar (){
        System.out.printf("%s tem nivel tecnico",this.getNome());
    }

    public double getRegistroProfissional() {
        return registroProfissional;
    }

    public void setRegistroProfissional(double registroProfissional) {
        this.registroProfissional = registroProfissional;
    }
            
    
    
}

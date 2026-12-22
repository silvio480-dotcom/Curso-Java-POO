package aula12;
public abstract class Animal {
    private double peso ; 
    private double idade ;
    private String menbros; 
    
     public abstract void locomover(); 
     public abstract void alimentar (); 
     public abstract void emitirSom (); 
         
     

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getIdade() {
        return idade;
    }

    public void setIdade(double idade) {
        this.idade = idade;
    }

    public String getMenbros() {
        return menbros;
    }

    public void setMenbros(String menbros) {
        this.menbros = menbros;
    }
    
}

     
    
    
    


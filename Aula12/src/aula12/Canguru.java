package aula12;
public class Canguru extends Mamifero {
    
    
    public void usarBolsa (){
        System.out.println("Usar bolsa ");
        
    }
       

    @Override
    public void emitirSom() {
    }

    @Override
    public void alimentar() {
    }

    @Override
    public void locomover() {
        System.out.println("Pulando");
    }
    
    
    
    
}

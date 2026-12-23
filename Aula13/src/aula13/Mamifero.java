package aula13;
public class Mamifero extends Animal{
    protected String corpelo ; 

    @Override
    public void emitirSom() {
        System.out.println("Som de Mamifero");
    }

    public String getCorpelo() {
        return corpelo;
    }

    public void setCorpelo(String corpelo) {
        this.corpelo = corpelo;
    }
    
    
    
    
    
    
}

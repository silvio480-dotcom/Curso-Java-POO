package aula12;
public class Aula12 {
    public static void main(String[] args) {
      
        //Animal n = new Animal (); // Não intancia pois é abstract 
        Mamifero m = new Mamifero (); 
        Reptil r= new Reptil (); 
        Peixe p = new Peixe (); 
        Ave a = new Ave (); 
        
        
        a.locomover();
        p.locomover();
        r.locomover();
        Canguru c = new Canguru(); 
        Cachorro k = new Cachorro(); 
        Cobra  j = new Cobra () ;      
        Tartatuga t = new Tartatuga();   
        Goldfish g = new Goldfish (); 
        Arara   e = new Arara ();    
        
        c.locomover();
        k.locomover();
        c.emitirSom();
        k.emitirSom();
    }
    
}

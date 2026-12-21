package herança_p1;
public class Funcionario extends Pessoa {
    
    private String setor ; 
    private boolean trabalhando ; 

    
    
    
    public void mudarDeTrabalho (){
        this.trabalhando=true; 
        System.out.printf("%s Mudou de trabalho\n",this.getNome());
    }
    
    

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    
    
    public boolean isTrabalhando() {
        return trabalhando;
    }

    public void setTrabalhando(boolean trabalhando) {
        this.trabalhando = trabalhando;
    }
    
    
    
    
    
    
}

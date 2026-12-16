package projetopaciente;

public class Paciente {
    // Atributos 
    private String nome ; 
    private int Idade ; 
    private boolean convenio ; 
    
   // Método publico 
    
    public void apresentar (){
        
    }
    
    // Método especiais 

    public Paciente(String nome, int Idade, boolean convenio) {//contrutor 
        this.nome = nome;
        this.Idade = Idade;
        this.convenio = convenio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return Idade;
    }

    public void setIdade(int Idade) {
        this.Idade = Idade;
    }

    public boolean isConvenio() {
        return convenio;
    }

    public void setConvenio(boolean convenio) {
        this.convenio = convenio;
    }
    
    
    
}

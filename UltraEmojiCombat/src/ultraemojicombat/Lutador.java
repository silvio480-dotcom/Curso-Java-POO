package ultraemojicombat;

public class Lutador {

    // Atributos 
    private String nome;
    private String nacionalidade;
    private int idade;
    private double altura;
    private double peso;
    private String categoria;
    private int vitorias,derrotas , empates; 

   
    // Métodos públicos 
    public void apresentar (){
        System.out.println("---------------------------------");
        System.out.println("CHEGOU A HORA : Apresentamos o lutador : "+this.getNome());
        System.out.println("Diretamente do "+this.getNacionalidade());
        System.out.println("Com "+this.getIdade()+" anos e "+this.getAltura()+"m");
        System.out.println("Pesando "+this.getPeso()+"Kg");
        System.out.println(this.getVitorias()+" vitórias ");
        System.out.println(this.getDerrotas()+" derrotas ");
        System.out.println(this.getEmpates()+" empates "); 
        
    }
    public void status (){
        System.out.println(this.getNome()+" é um peso "+this.getCategoria());
        System.out.println("Ganhou "+this.getVitorias()+" Vezez ");
        System.out.println("Perdeu "+this.getDerrotas()+" vezes ");
        System.out.println("Empates "+this.getEmpates()+" vezes \n");
        
    }
    public void ganharLuta (){
        this.setVitorias(this.getVitorias()+1);
        //this.vitorias=this.vitorias +1 ;            
    }
    public void perderLuta (){
        this.setDerrotas(this.getDerrotas()+1);
    }
    public void empatarLuta (){
        this.setEmpates(this.getEmpates()+1);
    }
    // Métodos Especias 

    public Lutador(String no, String na, int id, double al, double pe, int vi, int de, int em) {
        this.nome = no;
        this.nacionalidade = na;
        this.idade = id;
        this.altura = al;
        this.setPeso(pe);   
        this.vitorias = vi; 
        this.derrotas = de;
        this.empates = em;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
        this.setCategoria();
    }

    public String getCategoria() {
        return categoria;
    }

    private  void setCategoria() {
        if (this.getPeso()<52.2){
            this.categoria= "inválido"; 
        }else if (this.getPeso()<= 70.3 ) {
            this.categoria = "Leve";
          } else if (this.getPeso()<= 83.9){
              this.categoria = "Médio";           
          } else if (this.getPeso()<=120.2) {
              this.categoria="Pesada"; 
          }else {
              this.categoria="Inválida"; 
          }
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    public void setEmpates(int empates) {
        this.empates = empates;
    }
    
    
    
    
    
}

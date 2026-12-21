package herança_p1;
public class Aluno extends Pessoa{
    
  private String  matr ; 
  private String curso ; 

   
  
  public void cancelarMatr(){
      this.matr = "cancelado"; 
      System.out.printf("Matricula de %s da aula %s %s \n",this.getNome(),this.getCurso(),this.matr);
  }

    public String getMatr() {
        return matr;
    }

    public void setMatr(String matr) {
        this.matr = matr;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
  
  
  
    
}

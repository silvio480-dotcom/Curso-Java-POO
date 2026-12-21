
package herança_p1;
public class Herança_P1 {
    public static void main(String[] args) {
        
        Pessoa p1 = new Pessoa(); 
        Aluno p2 = new Aluno(); 
        Professor p3=new Professor(); 
        Funcionario p4 = new Funcionario(); 
        
        
        p1.setNome("Pedro");
        p2.setNome("Maria");
        p3.setNome("Claudio");
        p4.setNome("Fabiana"); 
        
        p1.setSexo('M');
        p2.setSexo('F');
        p3.setSexo('M');
        p4.setSexo('F');
        
        p2.setIdade(18);
        
        p2.setCurso("Ingles");
        p2.cancelarMatr();  
        p3.setSalario(2500);
        p3.receberAum(550);
        p4.setSetor("Estoque");
        p4.mudarDeTrabalho();
        
        
        
        System.out.println(p1);   
        System.out.println(p2);   
        System.out.println(p3);   
        System.out.println(p4+"\n");         
        
       
        
        
              
        
    }
    
}

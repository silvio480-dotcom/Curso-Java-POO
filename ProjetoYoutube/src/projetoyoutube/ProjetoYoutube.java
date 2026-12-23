package projetoyoutube;
public abstract class ProjetoYoutube {
    public static void main(String[] args) {
        
        Video v[]= new Video[3]; 
        
        v[0]= new Video("Aula 1 de Poo"); 
        v[1]=new Video("Aula 12 de PHP"); 
        v[2]=new Video("Aula 10 HTML5"); 
        
        Gafanhoto g[]=new Gafanhoto[2]; 
        
        g[0]=new Gafanhoto("Jubileu", 22, "M", "juba"); 
        g[1]=new Gafanhoto("Creuza", 12, "F", "Creuzita");    
        
         Visualicao vis [] = new Visualicao [5]; 
         vis[0]=new Visualicao(g[0],v[2]); // Jubileu assite HTML 
         vis[0].avaliar();
         System.out.println(vis[0].toString()); 
        
         
         vis[1]=new Visualicao(g[0],v[1]); // Jubileu assiste PHP 
         vis[1].avaliar(10);
         System.out.println(vis[1].toString()); 
       
         
        /*System.out.println(v[0].toString());
        System.out.println(g[0].toString());*/
        
        
        
        
    }
    
}

package ultraemojicombat;

import java.util.Random;
import javax.sound.midi.SoundbankResource;

public class Luta {

    // Atributos 
    private Lutador desafiado;
    private Lutador desafiante;
    private int rounds;
    private boolean aprovada;
    // Métodos Públicos 

    public void marcarLuta(Lutador l1 , Lutador l2){

        if (l1.getCategoria().equals(l2.getCategoria()) && l1 != l2) {
            this.aprovada=true;
            this.desafiado=l1;
            this.desafiante=l2;
        } else {
            this.aprovada=false;
            this.desafiado=null;
            this.desafiante=null;
        }
    }

    public void lutar() {
        for (int i = 0 ; i < 2 ; i++){
            this.setRounds(this.getRounds()+1) ; 
            System.out.println("=======Round==========="+this.getRounds());
        if (this.isAprovada()) {
            System.out.println("### DESAFIADO ###");
            this.desafiado.apresentar();
            System.out.println("### DESAFIANTE ###");
            this.desafiante.apresentar();
            Random aleatorio = new Random();
            int vencedor = aleatorio.nextInt(3); // 0 1 2
            System.out.println("===== RESULTADO DA LUTA =====");

            switch (vencedor) {
                case 0 -> {
                    // Empate
                    System.out.println("\nEmpatou\n");
                    this.desafiado.empatarLuta();
                    this.desafiante.empatarLuta();
                    }
                case 1 -> {
                    // Ganhou desafiado
                    System.out.println("\nVitoria do "+this.desafiado.getNome()+"\n");
                    this.desafiado.ganharLuta();
                    this.desafiante.perderLuta();
                    }
                case 2 -> {
                    // Ganhou Desafiante
                    System.out.println("\nVitoria do "+this.desafiante.getNome()+"\n");
                    this.desafiante.ganharLuta();
                    this.desafiado.perderLuta();
                    } 
            }
             System.out.println("===================================");
        } else {
            System.out.println("A luta não pode acontercer !");
        }
        }
        
    }
    // Métodos Especiais 

    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }

    public int getRounds() {
        return rounds;
    }

    public void setRounds(int rounds) {
        this.rounds = rounds;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public void setAprovada(boolean aprovada) {
        this.aprovada = aprovada;
    }

}  

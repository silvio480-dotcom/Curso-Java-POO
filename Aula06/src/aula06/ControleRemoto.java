 package aula06;

public class ControleRemoto implements Controlador {

    // Atributos 
    private int volume;
    private boolean ligado;
    private boolean tocando;
    private boolean menuAberto;

    // Metodos especiais 
    public ControleRemoto() {
        this.setVolume(50);
        this.setLigado(false);
        this.setTocando(false);
        this.setmenuAberto(false);

    }

    public boolean ismenuAberto() {
        return menuAberto;
    }

    public void setmenuAberto(boolean menuAberto) {
        this.menuAberto = menuAberto;
    }

    public int getVolume() {
        return volume;
    }

    private void setVolume(int volume) {
        this.volume = volume;
    }

    private boolean isLigado() {
        return ligado;
    }

    private void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    private boolean isTocando() {
        return tocando;
    }

    private void setTocando(boolean tocando) {
        this.tocando = tocando;
    }

    // Métodos Abstrato 
    @Override
    public void ligar() {
        this.setLigado(true);
    }

    @Override
    public void desligar() {
        this.setLigado(false);
    }

    @Override
    public void abrirMenu() {
        if (this.isLigado()) {
            this.setmenuAberto(true);
            System.out.println("******Menu******");
            System.out.println("Está ligago: " + this.isLigado());
            System.out.println("Está tocando: " + this.isTocando());
            System.out.print("Volume: " + this.getVolume() + " - ");
            for (int i = 0; i <= this.getVolume(); i += 10) {
                System.out.print("|");
            }
            System.out.print(" + \n\n");
        } else  {
            this.setmenuAberto(false); 
            System.out.println("Impossivel mostrar Menu , Tv desligada");
            
        }
        
    }

    @Override
    public void fecharMenu() {
        if (this.isLigado() || this.ismenuAberto()) {
            System.out.println("Fechando Menu...");
            this.setmenuAberto(false);
        } else {
            System.out.println("Impossivel fechar Menu , Tv desligada");
        }

    }

    @Override
    public void maisVolume() {
        if (this.isLigado()) {
            this.setVolume(this.getVolume() + 10);
        } else {
            System.out.println("Impossivel aumentar volume ");
        }
    }

    @Override
    public void menosVolume() {
        if (this.isLigado()) {
            this.setVolume(this.getVolume() - 10);
        } else {
            System.out.println("Impossivel diminuir volume");
        }
    }

    @Override
    public void ligarMudo() {
        if (this.isLigado() && this.getVolume() > 0) {
            this.setVolume(0);
        }
    }

    @Override
    public void desligarMudo() {
        if (this.isLigado() && this.getVolume() == 0) {
            this.setVolume(50);
        }
    }

    @Override
    public void play() {
        if (this.isLigado() && !(this.isTocando())) {
            this.setTocando(true);
        } else {
            System.out.println("Não consegui reproduzir !");
        }
    }

    @Override
    public void pause() {
        if (this.isLigado() && this.isTocando()) {
            this.setTocando(false);
        } else {
            System.out.println("Não consegui pausar ");
        }
    }

}

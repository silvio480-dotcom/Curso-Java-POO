package projetopaciente;

import java.util.Random;

public class Consulta {
    // Atributo 

    private Paciente paciente;
    private String especialidade;
    private double valor;
    private boolean realizada;

    // Método publico 
    public void agendar(Paciente p) {
        this.setPaciente(p);
        this.setRealizada(false);
        
        // Cria a lista de especialidades possíveis
        String opcoes [] = {"Clinico Geral ","Cardiologia","Dematorlogia","Pediatria"}; 
        // Sortear um indice de 0 até o tamanho do vertor 1
        Random aleatorio = new Random( ); 
        int indice = aleatorio.nextInt(opcoes.length); 
        String esp = opcoes[indice]; 
        // Salvar a especialidade
        this.setEspecialidade(esp);
       
        switch (esp) {
            case "Clinico Geral " ->
                this.setValor(150.0);
            case "Cardiologia" ->
                this.setValor(300.0);
            case "Dematorlogia" ->
                this.setValor(250.0);
            default ->
                this.setValor(200.0);

        }

        if (p.isConvenio()) {
            this.setValor(this.getValor() * 0.5);
        }

    }

    public void finalizarConsulta() {
        if (this.paciente != null && !this.isRealizada()) {
            this.setRealizada(true);
            //System.out.println("Consulta finalizada com sucesso ");
        }

    }

    public void detalhes() {
        System.out.println("==== Consultoria Médico =======");
        System.out.println("Paciente:" + this.paciente.getNome() + " Idade " + this.paciente.getIdade());
        System.out.println("Especialidade "+this.especialidade);
        if (this.paciente.isConvenio()) {
            System.out.println("Paciente possue um convenio ativo ! ");
            System.out.println("Desconto de 50% " + this.getValor());
        } else {
            System.out.println("Paciente não possue um convenio ");
            System.out.println("Valor integral da consulta " + this.getValor());
        }
        
        if (this.isRealizada()) {
            System.out.printf("Paciente %s finanalizou a consulta \n", this.paciente.getNome());
        } else {
            System.out.printf("Paciente %s não finalizou a consulta \n", this.paciente.getNome());

        }
        System.out.println("\n");

    }
    //Método Especial 

    public Paciente getPaciente() {
        return paciente;
    }

    private void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    private void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getValor() {
        return valor;
    }

    private void setValor(double valor) {
        this.valor = valor;
    }

    public boolean isRealizada() {
        return realizada;
    }

    private void setRealizada(boolean realizada) {
        this.realizada = realizada;
    }

}

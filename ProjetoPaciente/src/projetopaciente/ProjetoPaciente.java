package projetopaciente;

public class ProjetoPaciente {

    public static void main(String[] args) {

        Paciente p[] = new Paciente[2];

        p[0] = new Paciente("Joao", 20, true);
        p[1] = new Paciente("Maria", 30, false);

        Consulta C[] = new Consulta[2];
        C[0] = new Consulta();
        C[1] = new Consulta();

        C[0].agendar(p[0]);
        C[1].agendar(p[1]);
        
        C[0].finalizarConsulta();
        C[1].finalizarConsulta();

        C[0].detalhes();
        C[1].detalhes();

    }

}

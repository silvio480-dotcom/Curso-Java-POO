package slotmachine;

import java.util.Random;

public class MaquinaSlot implements Jogavel {

    private Jogador apostador;
    private String[] simbolos;
    private String[][] grade;
    private int totalRodadas;

    public MaquinaSlot(Jogador j) {
        this.setApostador(j);
        this.setSimbolos(new String[]{"Tigre", "Ouro", "Sino", "Carta"});
        this.setGrade(new String[3][3]);

    }

    public void sortearGrade() {
        Random aleatorio = new Random();
        for (int i = 0; i < 3; i++) {
            for (int n = 0; n < 3; n++) {
                int indiceSorteado = aleatorio.nextInt(this.getSimbolos().length);
                this.getGrade()[i][n] = this.getSimbolos()[indiceSorteado];

            }
        }

    }

        public double calcularPremio(double aposta) {
        double premioTotal = 0.0;

        // 1. Verifica as 3 linhas horizontais (0, 1 e 2)
        for (int i = 0; i < 3; i++) {
            if (this.getGrade()[i][0].equals(this.getGrade()[i][1]) && this.getGrade()[i][1].equals(this.getGrade()[i][2])) {
                if (this.getGrade()[i][0].equalsIgnoreCase("TIGRE")) {
                    premioTotal += aposta * 10;
                    System.out.printf("Ganhou na linha %d (10X) com [%s]!%n", (i + 1), this.getGrade()[i][0]);
                } else {
                    premioTotal += aposta * 3;
                    System.out.printf("Ganhou na linha %d (3X) com [%s]!%n", (i + 1), this.getGrade()[i][0]);
                }
                this.exibirGradePremiada("LINHA", i);
            }
        }

        // 2. Verifica a Diagonal Principal ([0][0], [1][1], [2][2])
        if (this.grade[0][0].equals(this.grade[1][1]) && this.grade[1][1].equals(this.grade[2][2])) {
            if (this.grade[0][0].equalsIgnoreCase("TIGRE")) {
                premioTotal += aposta * 10;
                System.out.printf("Ganhou na Diagonal Principal (\\) 10X com [%s]!%n", this.grade[0][0]);
            } else {
                premioTotal += aposta * 3;
                System.out.printf("Ganhou na Diagonal Principal (\\) 3X com [%s]!%n", this.grade[0][0]);
            }
            this.exibirGradePremiada("PRINCIPAL", -1);
        }

        // 3. Verifica a Diagonal Secundária ([0][2], [1][1], [2][0])
        if (this.grade[0][2].equals(this.grade[1][1]) && this.grade[1][1].equals(this.grade[2][0])) {
            if (this.grade[0][2].equalsIgnoreCase("TIGRE")) {
                premioTotal += aposta * 10;
                System.out.printf("Ganhou na Diagonal Secundária (/) 10X com [%s]!%n", this.grade[0][2]);
            } else {
                premioTotal += aposta * 3;
                System.out.printf("Ganhou na Diagonal Secundária (/) 3X com [%s]!%n", this.grade[0][2]);
            }
            this.exibirGradePremiada("SECUNDARIA", -1);
        }
                // 4. Verifica as 3 colunas verticais (0, 1 e 2)
        for (int n = 0; n < 3; n++) {
            if (this.grade[0][n].equals(this.grade[1][n]) && this.grade[1][n].equals(this.grade[2][n])) {
                if (this.grade[0][n].equalsIgnoreCase("TIGRE")) {
                    premioTotal += aposta * 10;
                    System.out.printf("Ganhou na coluna %d (10X) com [%s]!%n", (n + 1), this.grade[0][n]);
                } else {
                    premioTotal += aposta * 3;
                    System.out.printf("Ganhou na coluna %d (3X) com [%s]!%n", (n + 1), this.grade[0][n]);
                }
                this.exibirGradePremiada("COLUNA", n);
            }
        }


        return premioTotal;
    }

    private void exibirGradePremiada(String tipo, int linhaGanhadora) {
        System.out.println("====================================");
        for (int i = 0; i < 3; i++) {
            for (int n = 0; n < 3; n++) {
                boolean venceu = false;

                if (tipo.equals("LINHA") && i == linhaGanhadora) {
                    venceu = true;
                } else if (tipo.equals("PRINCIPAL") && i == n) {
                    venceu = true;
                } else if (tipo.equals("SECUNDARIA") && (i + n == 2)) {
                    venceu = true;
                }

                if (venceu) {
                    System.out.printf("| [%-6s] ", this.grade[i][n]);
                } else {
                    System.out.printf("|  %-6s  ", this.grade[i][n]);
                }
            }
            System.out.println("|");
        }
        System.out.println("====================================");
    }

    
    

    public Jogador getApostador() {
        return apostador;
    }

    public void setApostador(Jogador apostador) {
        this.apostador = apostador;
    }

    public String[] getSimbolos() {
        return simbolos;
    }

    public void setSimbolos(String[] simbolos) {
        this.simbolos = simbolos;
    }

    public String[][] getGrade() {
        return grade;
    }

    public void setGrade(String[][] grade) {
        this.grade = grade;
    }

    public int getTotalRodadas() {
        return totalRodadas;
    }

    public void setTotalRodadas(int totalRodadas) {
        this.totalRodadas = totalRodadas;
    }

    @Override
    public void girar(double valorAposta) {
        if (!this.getApostador().debitar(valorAposta)) {
            System.out.println("Saldo insuficiente ou valor inválido");
            return;
        }
        // Se chegou aqui, o debitar retornou true:
        this.sortearGrade();
        this.exibirGrade();
        double premio = this.calcularPremio(valorAposta);

        if (premio > 0) {
            this.getApostador().creditar(premio);
            System.out.printf("Parabéns! Você ganhou R$ %.2f!%n", premio);
        } else {
            System.out.println("Não foi dessa vez!");
        }
    }

    @Override
    public void exibirGrade() {
    }

}

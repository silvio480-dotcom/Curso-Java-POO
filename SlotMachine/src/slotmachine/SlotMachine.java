package slotmachine;

import java.util.Scanner;

public class SlotMachine {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Jogador j1 = new Jogador("Silvio", 500);
        MaquinaSlot slot = new MaquinaSlot(j1);

        int opcao = 1;
        while (opcao == 1 && j1.getSaldo() > 0) {
            System.out.println("\nSaldo atual: R$ " + j1.getSaldo());
            System.out.print("Digite o valor da aposta: ");
            double aposta = teclado.nextDouble();

            slot.girar(aposta);

            System.out.print("\nJogar novamente? (1 - Sim / 0 - Sair): ");
            opcao = teclado.nextInt();
        }

    }

}



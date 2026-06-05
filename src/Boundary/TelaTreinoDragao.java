package Boundary;

import java.util.Scanner;

import Control.ControleTreinoDragao;
import Entity.Dragao;

public class TelaTreinoDragao {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		ControleTreinoDragao ctd = new ControleTreinoDragao();
		Dragao dr = new Dragao();
		
		int opc = 0;
		int opcTreino = 0;
		
		String menu = """
					1 - Treinar Dragão
					2 - Exibir Status
					9 - Sair
					""";
		String menuTreino = """
						1 - Voo
						2 - Fogo
						3 - Força
						""";
		while (opc != 9) {
			System.out.print(menu);
			opc = sc.nextInt();
			switch (opc) {
				case 1:
					System.out.print(menuTreino);
					opcTreino = sc.nextInt();
					ctd.iniciarTreino(dr, opcTreino);
					
					if (ctd.iniciarTreino(dr, opcTreino)) {
				        System.out.println("Treino realizado!");
				    } else {
				        System.out.println("Dragão sem energia para treino!");
				    }
					
					break;
				case 2:
					System.out.println(ctd.exibeStatus(dr));
					break;
				case 9:
					System.out.println("Sair..");
					break;
				default:
					System.out.println("Opção invalida");
					break;
			}
			
		}
	}
}

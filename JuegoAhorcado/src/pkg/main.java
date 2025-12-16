package pkg;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Jugador j1 = new Jugador(1);
		Jugador j2 = new Jugador(2);
		
		int r = 1;
		boolean fin = false;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("");
		
		do {
			System.out.println("Ronda " + r);
			
			//Para determinar roles:
			int jugEsc = r%2;
			String njugEsc;
			String njugAd;
			if(jugEsc == 1) {
				njugEsc = "Jugador 1";
				njugAd = "Jugador 2";
			}
			else {
				njugEsc = "Jugador 2";
				njugAd = "Jugador 1";
			}
			
			//Elección de Palabra Secreta:
			System.out.println("");
			System.out.print(njugEsc + "--> Palabra Secreta: ");
			String SecrPsswd = scan.nextLine();			
			Ronda ronda = new Ronda(r, SecrPsswd);
			System.out.println("");
			
			//Adivinar la palabra con letras:
			boolean acierto = false;
			int intento = 1;
			while(acierto == false && intento <= 6) {
				System.out.println("");
				System.out.println(njugAd);
				System.out.println("Intento " + intento);
				System.out.println("Palabra: " + String.valueOf(ronda.getPalabraOcultada()));
				System.out.print("Introduce letra: ");
				String letra = scan.nextLine();
				
				boolean guess = ronda.validarLetra(letra);
				System.out.println("");
				
				if(ronda.palCompletada()) {
					acierto = true;
					System.out.println("Palabra Adivinada!!");
				}
				System.out.println("");
				intento++;
			}
			
			//Asignar Punto
			if(acierto == true) {
				if(jugEsc==1)
					j2.addNumRGanadas();
				else
					j1.addNumRGanadas();
			}
				
			//Siguiente Ronda
			r = r + 1;
			
			//Marcador
			System.out.println("");
			System.out.println("Marcador: ");
			System.out.println("Jugador1: " + j1.getNumRGanadas());
			System.out.println("Jugador2: " + j2.getNumRGanadas());
			System.out.println("");
			
			
		}while(!fin && r<=5);
		
		//Mostrar Ganador
		if(j1.getNumRGanadas() == 3) {
			System.out.println("Ha ganado el Jugador 1");
		}
		else {
			if (j2.getNumRGanadas() == 3) {
				System.out.println("Ha ganado el Jugador 2");
			}
			else {
				System.out.println("Nadie llegó a 3 victorias, resultado:");
				System.out.println("Jugador 1: " + j1.getNumRGanadas());
				System.out.println("Jugador 2: " + j2.getNumRGanadas());
				
			}
		}
		
	}

}

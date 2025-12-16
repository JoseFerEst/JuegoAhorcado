package pkg;

public class Jugador {
	private int numJugador;
	private int numRGanadas = 0;
	
	
	
	public Jugador(int n) {
		numJugador = n;
	}
	
	public int getNumJugador() {
		return numJugador;
	}
	public void setNumJugador(int numJugador) {
		this.numJugador = numJugador;
	}
	public int getNumRGanadas() {
		return numRGanadas;
	}
	public void addNumRGanadas() {
		this.numRGanadas = numRGanadas + 1;
	}
	
	
}

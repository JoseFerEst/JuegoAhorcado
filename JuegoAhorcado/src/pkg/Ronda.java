package pkg;

import java.util.Arrays;

public class Ronda {
	private int Ronda;
	private String PalabraRonda;
	private char[] palabraOcultada;
	
	
	public Ronda(int r, String palabraRonda) {
		Ronda = r;
		this.PalabraRonda = palabraRonda;
		this.palabraOcultada = new char[PalabraRonda.length()];
        Arrays.fill(this.palabraOcultada, '*');
	}
	public int getRonda() {
		return Ronda;
	}
	public void setRonda(int ronda) {
		Ronda = ronda;
	}
	public String getPalabraRonda() {
		return PalabraRonda;
	}
	public void setPalabraRonda(String palabraRonda) {
		PalabraRonda = palabraRonda;
	}
	public char[] getPalabraOcultada() {
	    return palabraOcultada;
	}
	public void setPalabraOcultada(char[] palabraVisible) {
	    this.palabraOcultada = palabraVisible;
	}

	
	
	public boolean validarLetra(String text) {
		if (text == null || text.isEmpty()) {
	        System.out.println("Introduce una letra");
	        return false;
	    }
		
		text = text.toLowerCase();
        boolean acierto = false;

        
        char c = Character.toLowerCase(text.charAt(0));

        // Comprobar que es una letra
        if (!Character.isLetter(c)) {
            System.out.println("No se permiten números ni símbolos. Introduce solo letras.");
            return false;
        }
        
        for (int i = 0; i < PalabraRonda.length(); i++) {
            if (PalabraRonda.charAt(i) == text.charAt(0)) {
                palabraOcultada[i] = text.charAt(0);
                acierto = true;
            }
        }

        System.out.println("Palabra: " + String.valueOf(palabraOcultada));
        return acierto;
	}
	
	public boolean palCompletada() {
	    return !String.valueOf(palabraOcultada).contains("*");
	}

}

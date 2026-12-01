package Tema5;

import java.util.Iterator;
import java.util.Scanner;

public class Juego3EnRaya {
	static final String POSICIONES = "123\n456\n789";
	static final char[] FICHAS = {'X','O'};
	static final char CASILLA_VACÍA = ' ';

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		char[][] tablero = new char[3][3];
		rellenaTablero(tablero,CASILLA_VACÍA);
		boolean seguir = true;
		int turno = 1;
		
		while (seguir) {
			System.out.println("Posiciones:\n" + POSICIONES);
			boolean correcta;
			do {
				int jugada = pideJugada1a9(turno);
				correcta = ponFicha(tablero,jugada,FICHAS[turno-1],CASILLA_VACÍA);
			} while (!correcta);
			
			muestraTablero3R(tablero);
			int ganador = buscaGanador(tablero,FICHAS[0],FICHAS[1],CASILLA_VACÍA);
			if (ganador>0) {
				System.out.println("Ha ganado el jugador" + ganador);
				break;
			}
			int posicionesOcupadas = cuentaCasillasOcupadas(tablero,CASILLA_VACÍA);
			if (posicionesOcupadas==9) {
				System.out.println("Empate");
				break;
			}
			// aumenta el turno y vuelve a 1 si era 2
			if (++turno==3) turno = 1;
		}

	}
	
	private static int cuentaCasillasOcupadas(char[][] tablero, char casillaVacía) {
		// A REALIZAR
		// contar el número de casillas del tablero que son distintas a casillaVacía
		int contador=0; ///como tenemos que contar inicializamos el contador a 0
		for (int fila = 0; fila < tablero.length; fila++) { //recorremos el las filas
			for(int columna=0;columna<tablero[fila].length;columna++) { //recorremos las columnas
				if(tablero[fila][columna]!=casillaVacía) { //ahora aqui si el tablero mirando las filas y las columnas es distinto de la casilla vacia
					contador++; // la contamos 
				}
				
			}
			
		}
		return contador; //despues lo devolvemos
	}

	private static int buscaGanador(char[][] tablero, char ficha1, char ficha2,char casillaVacía ) {
		// A REALIZAR
		// mirar si ya hay 3 en ralla y devolver 1 si con del caracter ficha1,
		// 2 si son del caracter ficha2 y 0 si no hay tres en raya
		
		//comprobamos las filas
		
		for (int i=0;i<3;i++) {
			
			if(tablero[i][0]!= casillaVacía && tablero[i][0] == tablero[i][1] && tablero[i][1] == tablero[i][2]) {
				
				if (tablero[i][0]==ficha1) return 1;
				if (tablero[i][0]==ficha2) return 2;
			}
					
		}
				
				//comprobamos las columnas
				
				for(int j=0;j<3;j++) {
					if (tablero[0][j] != casillaVacía && tablero[0][j] == tablero[1][j] && tablero[1][j] == tablero[2][j]) {
						if (tablero[0][j] == ficha1) return 1;
						if (tablero[0][j] == ficha2) return 2;
					}
				}
				
				//primera diagonal vamos viendo las posiciones y las vamos comparando
				
				if (tablero[0][0] != casillaVacía && tablero[0][0] == tablero[1][1] && tablero[1][1] == tablero[2][2]) {
					if (tablero[0][0] == ficha1) return 1;
					if (tablero[0][0] == ficha2) return 2;
			}
				
			
			//segunda diagonal hacemos lo mismo para ver que hay tres en raya las comprobamos en x 
			if (tablero[0][2] != casillaVacía && tablero[0][2] == tablero[1][1] && tablero[1][1] == tablero[2][0]) {
				if (tablero[0][2] == ficha1) return 1;
				if (tablero[0][2] == ficha2) return 2;
				
			
		}
		return 0; //si no hay ganador
	}

	public static boolean ponFicha(char[][] tablero, int posición, char ficha, char casillaVacía ) {
		// A REALIZAR
		// devolver false si la casilla está ocupada
		// en caso contrario devolver true tras poner el caracter ficha en la casilla
		
		int fila = (posición-1) / 3;
		int columna = (posición-1) % 3;
		
		if(tablero[fila][columna]!=casillaVacía) { //si es ocupada es falso
			return false;
		}
		
		tablero[fila][columna]=ficha;
	
		
		return true; //si no es verdadero
	}
	
	public static int pideJugada1a9(int turno) {
		Scanner entrada = new Scanner(System.in);
		int jugada;
		do {
			jugada=entrada.nextInt();
            if (jugada < 1 || jugada > 9) {
				System.out.println("Jugada incorrecta");
			}
		} while (jugada<1 || jugada>9);
		return jugada;
	}
	
	
	public static void rellenaTablero(char[][] tablero, char carácter) {
		for (int fila=0; fila<tablero.length; fila++) {
			for (int columna=0; columna<tablero[fila].length; columna++) {
				tablero[fila][columna] = carácter;
			}
		}
	}
	
	public static void muestraTablero3R(char[][] tablero) {
		// System.out.println(" 123");
		for (int fila=0; fila<tablero.length; fila++) {
			// System.out.print((fila+1));
			for (int columna=0; columna<tablero[fila].length; columna++) {
				System.out.print(tablero[fila][columna]);
			}
			System.out.println();
		}
	}
	

}

import java.util.Scanner;

public class NotasAlumnos {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		final int NUM_ALUMNOS=6;
		String [] modulos= {"Programación","SSII","Lenguaje","Ipe","Phyton","BBDD","Entornos"};
		
		String[]alumnos=new String[NUM_ALUMNOS];
		double[][]notas=new double[NUM_ALUMNOS][modulos.length];
		
		for(int pos=0;pos<alumnos.length;pos++) {
			System.out.println("Alumno: " + (pos+1));
			System.out.print("Dame el nombre: ");
			String nombre=entrada.next();
			alumnos[pos]=nombre;
			
			System.out.println("Introduce las notas: ");
			for (int pos2 = 0; pos2 < modulos.length; pos2++) {
				System.out.print(modulos[pos2] + ": ");
				double nota = entrada.nextDouble();
				notas[pos][pos2]=nota;
				
			}
			
			System.out.println();
		}
		
		System.out.println("Las notas son: ");
		for (int pos = 0; pos < alumnos.length; pos++) {
			System.out.println(alumnos[pos] + ": ");
			for (int pos2 = 0; pos2 < alumnos[pos].length(); pos2++) {
				System.out.println(notas[pos][pos2] + ": " + notas[pos][pos2]);
				
			}
			
			System.out.println();
			
		}

	}

}

package Actividad6_OrtegaMedrano;

import Actividad6_Orellana.Estudiante;

public class Main {

	public static void main(String[] args) {

		Estudiante estudiante1 = new Estudiante("Juanito","Alcachofa","juanAlchachofa@gmail.com",1165485591,
				"MZN 8,CASA 67",6,2015,"Tecnico Metalurgico",10);
				
		//(String nombre, String apellido, String email, int telefono, String direccion, int legajo,
						//int añoIngreso, String carrera, int materiasAprob)
		
		
		System.out.println("==DATOS DEL ESTUDIANTE==");
		estudiante1.mostrarDatos();
		
		
	}

}

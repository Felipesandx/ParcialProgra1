package com.parcial;

import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner (System.in);

	public static void main(String[] args) {
		int opcion; 
	
		do {
			System.out.println("Menú - Problemas");
			System.out.println("1. Tabla de multiplicar");
			System.out.println("2. Promedio de calificaciones");
			System.out.println("3. Generar correo");
			System.out.println("4. Generar usuario");
			System.out.println("0. Salir");
			opcion = leerEntero("Ingresa un número");
			switch (opcion) {
			case 1:
				tablaDeMultiplicar12();
				break;
			case 2:
				promedioDeCalificaciones();
				break;
			case 3:
				generarCorreo();
				break;
			case 4:
				generarUsuario();
				break;
			case 0:
				System.out.println("Saliendo del sistema...");
				sc.close();
				return;
				default:
					System.out.println("Ingresa una opción valida");
			}
			
		}while (opcion != 0);
		
	//	tablaDeMultiplicar12();
	//	promedioDeCalificaciones();
		generarCorreo();

	}
	//Problema #1
	public static void tablaDeMultiplicar12() {
		System.out.println("Bienvenido! Ingresa un número del (1-12) para concer su tabla de multiplicar hasta el 12");
		int numero = leerEntero("Número");
		if (numero < 1 || numero > 12) {
			System.out.println("Número fuera de rango");
			return;
		}
	
			System.out.println("Tabla de multiplicación de " + numero);
			for (int i = 1; i <= 12; i++) {
				System.out.println(numero + " X " + i + " = " + (numero*i));
		}
	}
	//Problema #2
	public static void promedioDeCalificaciones() {
		System.out.println("Bienvenido! Ingresa 5 calificaciones para conocer su promedio");
		double calificacion1 = leerDouble("Calificación 1 ");
		double calificacion2 = leerDouble("Calificación 2 ");
		double calificacion3 = leerDouble("Calificación 3 ");
		double calificacion4 = leerDouble("Calificación 4 ");
		double calificacion5 = leerDouble("Calificación 5 ");
		
		double suma = (calificacion1+calificacion2+calificacion3+calificacion4+calificacion5);
		double promedio = suma/5;
		
		System.out.println("El promedio de las calificaciones es: " + promedio);
		
	}
	//Validación de decimales
	static double leerDouble (String mensaje) {
		double numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.print(mensaje+":");
				numero = Double.parseDouble(sc.nextLine());
				valido = true;
			} catch (NumberFormatException e) {
				System.out.println("Error: Ingresa Un número valido!");
			}
		}
		return numero;
	}
	// Problema #3
	public static void generarCorreo() {
		System.out.println("Bienvenido! Escre tu nombre y apellido para generar un correo");
		System.out.print("Nombre: ");
		String nombre = sc.nextLine();
		System.out.print("Apellido: ");
		String apellido = sc.nextLine();
		String correo = (nombre+apellido);
		correo = correo.toLowerCase();
		correo = correo.replace(" ", "");
		
		System.out.println(correo + "@umg.edu.gt");
		
		
	}
	//validacion de enteros
	static int leerEntero (String mensaje) {
		int numero = 0;
		boolean valido = false;
		
		while(!valido) {
			try {
				System.out.print(mensaje + ":");
				numero = Integer.parseInt(sc.nextLine());
				valido = true;
			}catch(NumberFormatException e) {
				System.out.println("Error, ingresa un numero válido");
			}
		}
		return numero;
	}
	
	//problema #4
	public static void generarUsuario() {
		System.out.println("Bienvenido! Escre tu nombre y apellido para generar un correo");
		System.out.print("Nombre: ");
		String nombre = sc.nextLine();
		System.out.print("Apellido: ");
		String apellido = sc.nextLine();
		
		String usuario = (nombre+apellido);
		usuario= usuario.toLowerCase();
		usuario = usuario.replace(" ", "");
		
		System.out.println("Su usuario es: " + usuario);
	}

}

//texto.texto.replace (" ", " ");
//texto.texto.tolowercase();
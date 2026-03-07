package com.parcial;

import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner (System.in);

	public static void main(String[] args) {
		
		tablaDeMultiplicar12();
	//	promedioDeCalificaciones();

	}
	//Problema #1
	public static void tablaDeMultiplicar12() {
		System.out.println("Bienvenido! Ingresa un número del (1-12) para concer su tabla de multiplicar hasta el 12");
		System.out.print("Número:");
		int numero = sc.nextInt();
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
		
		System.out.println("El promedio de las calificaciones es: " +(float) promedio);
		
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
	
}

//texto.texto.replace (" ", " ");
//texto.texto.tolowercase();
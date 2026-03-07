package com.parcial;

import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner (System.in);

	public static void main(String[] args) {
		
		tablaDeMultiplicar12();

	}
	
	public static void tablaDeMultiplicar12() {
		System.out.println("Bienvenido! Ingresa un número para concer su tabla de multiplicar hasta el 12");
		System.out.print("Número:");
		int numero = sc.nextInt();
	
			System.out.println("Tabla de multiplicación de " + numero);
			for (int i = 1; i <= 12; i++) {
				System.out.println(numero + " * " + i + " = " + (numero*i));
		}
	}
}

//texto.texto.replace (" ", " ");
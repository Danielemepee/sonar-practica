package com.practica;

public class Calculator {
	// Bug 1 corregido: Validación para evitar la división por cero
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("El divisor no puede ser cero");
        }
        return a / b;
    }

    // Bug 2 corregido: Se inicializa la variable para evitar el NullPointerException
    public String status(int val) {
        String s = "negative or zero"; 
        if (val > 0) {
            s = "positive";
        }
        return s.toUpperCase();
    }

    // Code Smell corregido: Se ha eliminado por completo el método privado unused()
}

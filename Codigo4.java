/*
 * Programa: Juego de "Piedra, Papel o Tijeras" para dos jugadores.
 * Funcionamiento:
 *  - Cada jugador introduce su jugada (piedra, papel o tijeras).
 *  - El programa compara ambas jugadas.
 *  - Se imprime en consola quién ganó o si hay empate.
 * 
 * Buenas prácticas aplicadas:
 *  - Uso de equals() en lugar de "==" para comparar Strings.
 *  - Uso correcto de Scanner (con parámetro System.in).
 *  - Corrección de errores de sintaxis (llaves y paréntesis).
 *  - Optimización del switch con break en cada caso.
 *  - Documentación por comentarios para mayor legibilidad.
 */

 package com.generation;

 import java.util.Scanner; // Import necesario para Scanner
 
 public class Codigo4 {
     public static void main(String[] args) {
         
         // 1 unico Scanner 
         Scanner sc = new Scanner(System.in);
 
         // jugada del jugador 1
         System.out.print("Turno del jugador 1 (introduzca piedra, papel o tijeras): ");
         String j1 = sc.nextLine().toLowerCase(); // Se pasa a minúsculas para evitar errores
 
         // jugada del jugador 2
         System.out.print("Turno del jugador 2 (introduzca piedra, papel o tijeras): ");
         String j2 = sc.nextLine().toLowerCase();
 
         //  empate
         if (j1.equals(j2)) {
             System.out.println("Empate");
         } else {
             int ganador = 2; // Por defecto gana jugador 2
 
             // para definir ganador
             switch(j1) {
                 case "piedra":
                     if (j2.equals("tijeras")) {
                         ganador = 1;
                     }
                     break; 
                 case "papel":
                     if (j2.equals("piedra")) {
                         ganador = 1;
                     }
                     break;
                 case "tijeras": // "tijera"
                     if (j2.equals("papel")) {
                         ganador = 1;
                     }
                     break;
                 default:
                     System.out.println("Entrada inválida. Usa piedra, papel o tijeras.");
                     sc.close();
                     return; // para si la entrada no es válida
             }
 
             // resultado ganador
             System.out.println("Gana el jugador " + ganador);
         }
 
         // Cerrar el Scanner (buena práctica)
         sc.close();
     }
 }
 
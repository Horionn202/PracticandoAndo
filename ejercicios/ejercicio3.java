package ejercicios;

import java.util.ArrayList;

public class ejercicio3 {
  
    public static void main(String[] args) {
        
        int[] numeros = {10,25,3,47,8};

        for (int i = 0; i < numeros.length; i++){
            System.out.println(numeros[i]);
        }

        int mayor = numeros[0];
        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] > mayor ) {
                mayor = numeros[i];
            }
        }
        
        System.out.println("el mayor es: "+ mayor);

        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("pera");
        frutas.add("manzana");
        frutas.add("mandarina");
        frutas.add("platano");

        for (int i = 0; i < frutas.size(); i++){
            System.out.println(frutas.get(i));
        }

        frutas.remove(1);
        
        for (int i=0; i <frutas.size(); i++){
            System.out.println(frutas.get(i));
        }
        
    }
}

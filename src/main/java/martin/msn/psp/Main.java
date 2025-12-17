package martin.msn.psp;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PeticionCrawler peticionPrueba = new PeticionCrawler();
        Scanner scanner = new Scanner(System.in);
        //Menú de selección de película
        System.out.println("Escoge qué película de la saga quieres ver: ");
        int opcion;
        opcion = Integer.parseInt(scanner.nextLine());
        switch(opcion){
            case 1 -> {
                peticionPrueba.queryMovie(opcion);
            }
            default -> System.out.println("No hay más películas disponibles en este momento :(");

        }
        scanner.close();

    }


}
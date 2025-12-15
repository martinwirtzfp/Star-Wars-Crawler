package martin.msn.psp;

import java.net.URI;
import java.net.http.HttpRequest;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PeticionPrueba peticionPrueba = new PeticionPrueba();
        Scanner scanner = new Scanner(System.in);
        //Menú de selección de película
        System.out.println("Escoge qué película de la saga quieres ver: ");
        int opcion;
        opcion = Integer.parseInt(scanner.nextLine());
        switch(opcion){
            case 1 -> {
                peticionPrueba.queryMovie(opcion);
            }
            default -> System.out.println("Error, pringao. Sólo hay una puta peli joder");

        }


    }
}
package octaviocorzo;

import java.util.Scanner;

/**
 *
 * @author Octavio Alejandro Corzo Reyes - 202400983
 */
public class MenuOptions {

    Scanner scanner = new Scanner(System.in);

    String userName;

    WordsOptions wordsOptions = new WordsOptions();
    int option = 0;

    public void menuPrincipal() {
        String menuOption;

        System.out.println("Bienvenido al juego de sopa de letras, antes de comenzar, ingresa tu nombre:");
        userName = scanner.nextLine();

        // Validación nombre del usuario
        do {
            if (userName.isEmpty()) {
                System.out.println("ingresa tu nombre de usuario antes de continuar:");
                userName = scanner.nextLine();
            }

        } while (userName.isEmpty());

        //Menú principal
        do {

            System.out.println("Bienvenido: " + userName);

            System.out.println("|\n----Menu principal ----------|");
            System.out.println("|---1. Menu palabras------------|");
            System.out.println("|-------------------------------|");
            System.out.println("|---2. Jugar--------------------|");
            System.out.println("|-------------------------------|");
            System.out.println("|---3. Terminar partida---------|");
            System.out.println("|-------------------------------|");

            menuOption = scanner.nextLine();

            if (menuOption.isEmpty()) {
                System.out.println("Esta vacío ingrese una opción.");
                continue;
            }

            try {
                option = Integer.parseInt(menuOption);
            } catch (NumberFormatException e) {
                System.err.println("Ingrese el numero de opcion");
                continue;
            }

            switch (option) {
                case 1:
                    wordsMenu();
                    break;
                case 2:
                    System.out.println("Opcion 2");
                    break;
                case 3:
                    System.out.println("Gracias por jugar");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Haz elegido una opcion no valida");
            }

        } while (option != 3);
    }

    //Menu para las palabras
    public void wordsMenu() {
        String wordsMenuOption;
        
        do {
            System.out.println("\n|--- Menu de Palabras ---|");
            System.out.println("1. Insertar palabra");
            System.out.println("2. Modificar palabra");
            System.out.println("3. Eliminar palabra");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opcion: ");

            wordsMenuOption = scanner.nextLine();

            if (wordsMenuOption.isEmpty()) {
                System.out.println("Esta vacío ingrese una opción.");
                continue;
            }

            try {
                option = Integer.parseInt(wordsMenuOption);
            } catch (NumberFormatException e) {
                System.err.println("Ingrese el numero de opcion");
                continue;
            }

            switch (option) {
                case 1:
                    wordsOptions.InsertWord();
                    break;
                case 2:
                    System.out.println("Opcion 2");
                    break;
                case 3:
                    System.out.println("Gracias por jugar");
                    System.exit(0);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Opcion no valida.");

            }

        } while (option != 4);

    }

}

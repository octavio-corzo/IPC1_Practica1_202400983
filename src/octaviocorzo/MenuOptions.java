package octaviocorzo;

import java.util.Scanner;

/**
 *
 * @author Octavio Alejandro Corzo Reyes - 202400983
 */
public class MenuOptions {

    Scanner scanner = new Scanner(System.in);

    String userName;
    int option = 0;

    WordsOptions wordsOptions = new WordsOptions();
    GameOptions gameOptions;

    public void menuPrincipal() {
        String menuOption;

        System.out.println("Bienvenido al juego de sopa de letras, antes de comenzar, ingresa tu nombre:");
        userName = scanner.nextLine();

        // Validación nombre del usuario
        while (userName.isEmpty()) {
            System.out.println("Ingresa tu nombre de usuario antes de continuar:");
            userName = scanner.nextLine();
        }

        gameOptions = new GameOptions(wordsOptions, userName);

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
            System.out.println("|---4. Historial de partidas----|");
            System.out.println("|---5. Puntuaciones mas altas---|");
            System.out.println("|---6. Informacion del alumno---|");
            System.out.println("|-------------------------------|");

            menuOption = scanner.nextLine();

            if (menuOption.isEmpty()) {
                System.out.println("Esta vacío ingrese una opcion.");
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
                    gameOptions.displayWordsAndTarget();
                    break;
                case 3:
                    System.out.println("Gracias por jugar");
                    System.exit(0);
                    break;
                case 4:
                    gameOptions.gameHistory();
                    break;
                case 5:
                    gameOptions.showScores();
                    break;
                case 6:
                    StudentInfo();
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
            System.out.println("4. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            wordsMenuOption = scanner.nextLine();

            if (wordsMenuOption.isEmpty()) {
                System.out.println("Esta vacío ingrese una opcion.");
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
                    wordsOptions.editWord();
                    break;
                case 3:
                    wordsOptions.deleteWord();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Opcion no valida.");

            }

        } while (option != 4);

    }

    public void StudentInfo() {
        System.out.println("|------ Informacion del estudiante ------|");
        System.out.println("Nombre: Octavio Alejandro Corzo Reyes");
        System.out.println("Carnet: 202400983");
        System.out.println("Seccion: A");
    }

}

package octaviocorzo;

import java.util.Scanner;

/**
 *
 * @author Octavio Alejandro Corzo Reyes - 202400983
 */
public class MenuOptions {

    Scanner scanner = new Scanner(System.in);
    int menuOption;
    String userName;

    public void menuPrincipal() {
        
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

            System.out.println("|-------------------------------|");
            System.out.println("|---1. Menu palabras------------|");
            System.out.println("|-------------------------------|");
            System.out.println("|---2. Jugar--------------------|");
            System.out.println("|-------------------------------|");
            System.out.println("|---3. Terminar partida---------|");
            System.out.println("|-------------------------------|");

            menuOption = scanner.nextInt();

            switch (menuOption) {
                case 1:
                    System.out.println("Opcion 1");
                    break;
                case 2:
                    System.out.println("Opcion 2");
                    break;
                case 3:
                    System.out.println("Gracias por jugar");
                    System.exit(0);
                    break;
            }

        } while (menuOption != 3);
    }

}

package octaviocorzo;

import java.util.Random;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Octavio Alejandro Corzo Reyes - 202400983
 */


public class GameOptions {
    
    //Varibale de tipo WordsOptions para cractatr las palabras
    public WordsOptions wordsOptions;
    
    //variable para seleccionar una palabra random para jugar.
    int randomIndex;
    
    String targetWord;
    
    Scanner scanner = new Scanner(System.in);

    public GameOptions(WordsOptions wordsOptions) {
        this.wordsOptions = wordsOptions;
    }

    public void displayWordsAndTarget() {
        if (wordsOptions.wordsCounter == 0) {
            System.out.println("No hay palabras ingresadas aun. Agrega palabras antes de jugar.");
            return;
        }

        // Mostrar todas las palabras ingresadas
        System.out.println("\nPalabras ingresadas:");
        System.out.println(Arrays.toString(wordsOptions.words));

        // Seleccionar una palabra aleatoria para empezar a jugar
        Random random = new Random();
        randomIndex = random.nextInt(wordsOptions.wordsCounter);
        targetWord = wordsOptions.words[randomIndex];

        System.out.println("Palabra a buscar en el tablero: " + targetWord);
        
        System.out.println("\nPresiona ENTER para continuar...");
        scanner.nextLine();
        System.exit(0);
    }
}


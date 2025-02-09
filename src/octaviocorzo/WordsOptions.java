package octaviocorzo;

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author Octavio Alejandro Corzo Reyes
 */
public class WordsOptions {

    Scanner scanner = new Scanner(System.in);
    int numberWords = 0;
    int wordsCounter = 0; 

    public void InsertWord() {

        System.out.println("Ingresa el número de palabras que quieres agregar:");
        numberWords = scanner.nextInt();
        scanner.nextLine();

        String[] words = new String[numberWords]; 
        

        while (wordsCounter < words.length) {
            System.out.print("Ingrese la palabra a agregar: ");
            String word = scanner.nextLine().trim();

            if (wordValidation(word)) {
                words[wordsCounter] = word;
                wordsCounter++;
                System.out.println("Palabra agregada correctamente.");
                System.out.println(Arrays.deepToString(words));
            } else {
                System.out.println("La palabra no cumple con los requisitos.");
            }
        }

        if (wordsCounter >= words.length) {
            System.out.println("No se pueden agregar más palabras (máximo alcanzado).");
        }
    }

    public boolean wordValidation(String word) {
        return word.length() >= 4 && word.length() <= 10;
    }
}

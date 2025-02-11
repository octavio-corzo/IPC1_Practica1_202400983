package octaviocorzo;

import java.awt.BorderLayout;
import java.util.Random;
import java.util.Arrays;
import java.util.Scanner;

public class GameOptions {

    public WordsOptions wordsOptions;
    public Board board;

    //Variable donde guardo la palabra que ingresa el usuario cuando esta jugando
    String foundWord;
    int numberWord = 0;

    //Variable para guardar los puntos conseguidos por el usuario
    int score;
    
    //Variable donde guardo la cantidad de veces que el usuario ha tenido errores.
    int defeat = 0;

    boolean gameActive;

    Scanner scanner = new Scanner(System.in);

    public GameOptions(WordsOptions wordsOptions) {
        this.wordsOptions = wordsOptions;
        this.board = new Board();
        this.score = 25;
        this.gameActive = true;
    }

    public void displayWordsAndTarget() {
        if (wordsOptions.wordsCounter == 0) {
            System.out.println("No hay palabras ingresadas aún. Agrega palabras antes de jugar.");
            return;
        }

        // Mostrar todas las palabras ingresadas
        System.out.println("\nPalabras ingresadas:");
        System.out.println(Arrays.toString(wordsOptions.words));

        // Coloca todas las palabras en el tablero
        for (String word : wordsOptions.words) {
            while (!board.placeWord(word)) {
                // Si no se pudo colocar la palabra, intenta de nuevo
            }
        }

        // Imprime el tablero con las palabras colocadas
        board.printBoard();

        System.out.println("\nIngresa las palabras que encuentres en el tablero:");

        while (gameActive) {
            System.out.print("Ingrese una palabra encontrada (o 'salir' para terminar): ");
            foundWord = scanner.nextLine().trim().toUpperCase();

            if (foundWord.equals("SALIR")) {
                gameActive = false;
                System.out.println("Gracias por jugar.");

                continue;
            }
            
            if(defeat == 4){
                gameActive = false;
                System.out.println("Haz perdido el juego :(");
                continue;
            }

            if (Arrays.asList(wordsOptions.words).contains(foundWord)) {
                board.markWord(foundWord);
                score += 10;
                numberWord++;
                System.out.println("Palabra encontrada, bien hecho!");
                board.printBoard();
                System.out.println("Puntos actuales: " + score);
                gameComplete();
            } else {
                if (score == 0) {
                    score += 0;
                    defeat++;
                    System.out.println("Esa palabra no está en el tablero.");
                    System.out.println("Puntos actuales: " + score);
                    
                } else if (score > 0) {
                    score -= 5;
                    defeat++;
                    System.out.println("Esa palabra no está en el tablero.");
                    System.out.println("Puntos actuales: " + score);
                }

            }

        }
    }

    public void gameComplete() {
        if (wordsOptions.numberWords == numberWord) {
            gameActive = false;
            System.out.println("Felicidades haz encontrado todas las palabras!");
            System.out.println("Punteo final: " + score);
        }
    }

}

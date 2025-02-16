package octaviocorzo;

import java.util.Arrays;
import java.util.Scanner;

public class GameOptions {

    public WordsOptions wordsOptions;
    public Board board;
    public MenuOptions menuOptions = new MenuOptions();

    //Variable donde guardo la palabra que ingresa el usuario cuando esta jugando
    String foundWord;
    int numberWord = 0;

    //Variable para guardar los puntos conseguidos por el usuario
    int score;

    //Variable donde guardo la cantidad de veces que el usuario ha tenido errores.
    int defeat = 0;

    boolean gameActive;

    String userName;

    // Lista con las mayores puntuaciones
    String[][] players = {
        {"Manuel", "30"},
        {"Juan", "25"},
        {"Orlando", "45"},
        {"Luis", "40"},};

    Scanner scanner = new Scanner(System.in);

    public GameOptions(WordsOptions wordsOptions, String userName) {
        this.wordsOptions = wordsOptions;
        this.board = new Board();
        this.score = 25;
        this.gameActive = true;
        this.userName = userName;
    }

    public void displayWordsAndTarget() {
        if (wordsOptions.wordsCounter == 0) {
            System.out.println("No hay palabras ingresadas aun. Agrega palabras antes de jugar.");
            return;
        }

        board.resetBoard();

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

            if (defeat == 4) {
                gameActive = false;
                System.out.println("Haz perdido el juego :(");
                continue;
            }

            if (Arrays.asList(wordsOptions.words).contains(foundWord)) {
                board.markWord(foundWord);
                score += foundWord.length();
                numberWord++;
                System.out.println("Palabra encontrada, bien hecho!");
                board.printBoard();
                System.out.println("Puntos actuales: " + score);

                if (gameComplete()) {
                    numberWord = 0;
                    displayWordsAndTarget(); 
                    break;
                }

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

    public void showScores() {
        for (int i = 0; i < players.length - 1; i++) {
            for (int j = 0; j < players.length - 1 - i; j++) {
                int score1 = Integer.parseInt(players[j][1]);
                int score2 = Integer.parseInt(players[j + 1][1]);

                if (score1 < score2) {
                    String[] temp = players[j];
                    players[j] = players[j + 1];
                    players[j + 1] = temp;
                }

            }
        }

        addPlayerScore();

        System.out.println("Lista de mayores punteos:");
        for (String[] player : players) {
            System.out.println("Jugador: " + player[0] + " Puntaje: " + player[1]);
        }
    }

    public void addPlayerScore() {
        String[][] newPlayers = new String[players.length + 1][2];

        // Copiar jugadores existentes
        for (int i = 0; i < players.length; i++) {
            newPlayers[i] = players[i];
        }

        // Agregar el nuevo jugador
        newPlayers[players.length] = new String[]{userName, String.valueOf(score)};
        players = newPlayers;

    }

    public void gameHistory() {
        System.out.println("El historial de partidas es el siguiente:");
        System.out.println("Usuario: " + userName);
        System.out.println("Puntos obtenidos: " + score);
        System.out.println("Cantidad de fallos: " + defeat);
        System.out.println("Palabras encontradas: " + numberWord);
    }

    public boolean gameComplete() {
        if (wordsOptions.numberWords == numberWord) {
            wordsOptions.clearWords();
            board.resetBoard();
            System.out.println("Felicidades haz encontrado todas las palabras!");
            System.out.println("Punteo final: " + score);
            return true;
        }
        return false; 
    }

}

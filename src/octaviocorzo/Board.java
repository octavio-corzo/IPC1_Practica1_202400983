package octaviocorzo;

import java.util.Random;

public class Board {
    
    // Matriz donde se mostrara el tablero de sopa de letras de 17x17
    char[][] board = new char[17][17];
    Random random = new Random();

    public Board() {
        // Inicializar el tablero con letras aleatorias
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = (char) ('A' + random.nextInt(26)); 
            }
        }
    }

    public boolean placeWord(String word) {
        int direction = random.nextInt(2); 
        int row = random.nextInt(17);
        int col = random.nextInt(17);

        // Verificar si la palabra cabe en el tablero
        if (direction == 0) { 
            if (col + word.length() > 17) return false;

            for (int i = 0; i < word.length(); i++) {
                if (board[row][col + i] != word.charAt(i) && board[row][col + i] != (char) ('A' + random.nextInt(26))) {
                    return false;
                }
            }

            // Colocar la palabra
            for (int i = 0; i < word.length(); i++) {
                board[row][col + i] = word.charAt(i);
            }
        } else { // Vertical
            if (row + word.length() > 17) return false; 

            for (int i = 0; i < word.length(); i++) {
                if (board[row + i][col] != word.charAt(i) && board[row + i][col] != (char) ('A' + random.nextInt(26))) {
                    return false; 
                }
            }

            // Colocar la palabra
            for (int i = 0; i < word.length(); i++) {
                board[row + i][col] = word.charAt(i);
            }
        }

        return true; 
    }

    public void printBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + "|");
            }
            System.out.println();
        }
    }

    // Método para reemplazar las letras de la palabra encontrada con '#'
    public void markWord(String word) {
        // Buscar la palabra en el tablero (tanto en horizontal como en vertical)
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                
                // Buscar palabra horizontal
                if (j + word.length() <= 17) {
                    boolean match = true;
                    for (int k = 0; k < word.length(); k++) {
                        if (board[i][j + k] != word.charAt(k)) {
                            match = false;
                            break;
                        }
                    }
                    if (match) {
                        // Si la palabra coincide, se reemplazan las letras con '#'
                        for (int k = 0; k < word.length(); k++) {
                            board[i][j + k] = '#';
                        }
                        return;
                    }
                }

                // Buscar palabra vertical
                if (i + word.length() <= 17) {
                    boolean match = true;
                    for (int k = 0; k < word.length(); k++) {
                        if (board[i + k][j] != word.charAt(k)) {
                            match = false;
                            break;
                        }
                    }
                    if (match) {
                        // Si la palabra coincide, se reemplazan las letras con '#'
                        for (int k = 0; k < word.length(); k++) {
                            board[i + k][j] = '#';
                        }
                        return;
                    }
                }
            }
        }
    }
    
    public void resetBoard() {
    // Volver a llenar el tablero con letras aleatorias
    for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board[i].length; j++) {
            board[i][j] = (char) ('A' + random.nextInt(26));
        }
    }
    System.out.println("El tablero ha sido reiniciado.");
}
}

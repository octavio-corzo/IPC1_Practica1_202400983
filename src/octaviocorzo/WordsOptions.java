package octaviocorzo;

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author Octavio Alejandro Corzo Reyes
 */
public class WordsOptions {

    int numberWords = 0;
    int wordsCounter = 0;
    String[] words;

    Scanner scanner = new Scanner(System.in);

    public void InsertWord() {
        System.out.println("Ingresa el numero de palabras que quieres agregar:");

        while (true) {
            String input = scanner.nextLine().trim();

            try {
                numberWords = Integer.parseInt(input);
                if (numberWords <= 0) {
                    System.out.println("Por favor, ingrese un numero mayor a 0.");
                } else {
                    break; 
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no valida. Debe ingresar un numero entero.");
            }
        }

        words = new String[numberWords];

        while (wordsCounter < words.length) {
            System.out.print("Ingrese la palabra a agregar: ");
            String word = scanner.nextLine().trim().toUpperCase();

            if (wordValidation(word)) {
                words[wordsCounter] = word;
                wordsCounter++;
                System.out.println("Palabra agregada correctamente.");
                System.out.println(Arrays.deepToString(words));
            } else {
                System.out.println("La palabra no cumple con los requisitos.");
            }
        }

        System.out.println("No se pueden agregar mas palabras (maximo alcanzado).");
    }

    public void editWord() {
        //Variable para encontrar la palabra que se desea modificar.
        String oldWord;

        //Variable para buscar la palabra en la matriz.
        int index;

        //Variable para guardar la nueva palabra.
        String newWord;

        // Verificar que haya palabras para editar.
        if (wordsCounter == 0) {
            System.err.println("No hay palabras para editar, primero ingresa una palabra antes de editarla.");
            return;
        }

        System.out.print("Ingrese la palabra que desea modificar: ");
        oldWord = scanner.nextLine().trim().toUpperCase();

        index = findWord(oldWord);

        if (index == -1) {
            System.out.println("La palabra que ingreso no esta en la lista.");
            return;
        }

        System.out.print("Ingrese la nueva palabra: ");
        newWord = scanner.nextLine().trim().toUpperCase();

        // Reemplazar la palabra en el array
        if (wordValidation(newWord)) {
            words[index] = newWord;
            System.out.println("Palabra editada correctamente.");
            System.out.println("Lista actualizada con la nueva palabra: " + Arrays.toString(words));
        } else {
            System.out.println("La nueva palabra no cumple con los requisitos.");
        }

    }

    // Funcion para eliminar la palabra.
    public void deleteWord() {
        // Variable para la palabra que se quiere eliminar
        String wordToDelete;
        // Variable para buscar la palabra en la matriz.
        int index;

        if (wordsCounter == 0) {
            System.err.println("No hay palabras para eliminar, primero ingresa una palabra.");
            return;
        }

        System.out.print("Ingrese la palabra que desea eliminar: ");
        wordToDelete = scanner.nextLine().trim();

        index = findWord(wordToDelete);
        if (index == -1) {
            System.out.println("La palabra que ingresó no está en la lista.");
            return;
        }

        // Crear un nuevo arreglo con tamaño reducido
        String[] newWords = new String[words.length - 1];

        // Copiar elementos al nuevo arreglo, excluyendo la palabra eliminada
        for (int i = 0, j = 0; i < wordsCounter; i++) {
            if (i != index) {
                newWords[j++] = words[i];
            }
        }

        // Actualizar el arreglo de palabras y el contador
        words = newWords;
        wordsCounter--;

        System.out.println("Palabra eliminada correctamente.");
        System.out.println("Lista actualizada: " + Arrays.toString(words));
    }

    // Función para encontrar la palabra que se quiere modificar.
    public int findWord(String word) {
        for (int i = 0; i < wordsCounter; i++) {
            if (words[i].equalsIgnoreCase(word)) {
                return i; // Retorna la posición de la palabra encontrada.
            }
        }
        return -1; // Retorna -1 si no se encuentra.
    }

    // Función para validar que la palabra cumpla con la cantidad de caracteres.
    public boolean wordValidation(String word) {
        return word.length() >= 4 && word.length() <= 10;
    }
       
    //Función que resetea las palabras.
    public void clearWords(){
        words = new String[0];
        wordsCounter = 0;
        numberWords = 0;
    }
}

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

        System.out.println("Ingresa el número de palabras que quieres agregar:");
        numberWords = scanner.nextInt();
        scanner.nextLine();
        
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

        if (wordsCounter >= words.length) {
            System.out.println("No se pueden agregar más palabras (máximo alcanzado).");
        }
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
        
        if(index == -1){
            System.out.println("La palabra que ingreso no esta en la lista.");
            return;
        }
        
        System.out.print("Ingrese la nueva palabra: ");
        newWord = scanner.nextLine().trim();
        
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
    public void deleteWord(){
        //Variable para la palabra que se quiere eliminar
        String wordToDelete;
        //Variable para buscar la palabra en la matriz.
        int index;
        
        if (wordsCounter == 0) {
            System.err.println("No hay palabras para editar, primero ingresa una palabra antes de editarla.");
        }
        
        System.out.print("Ingrese la palabra que desea eliminar: ");
        wordToDelete = scanner.nextLine().trim();
        
        index = findWord(wordToDelete);
        if(index == -1){
            System.out.println("La palabra que ingreso no esta en la lista.");
            return;
        }
        
        for (int i = index; i < wordsCounter - 1; i++) {
            words[i] = words[i + 1];
        }
        words[wordsCounter - 1] = null;
        wordsCounter--;

        System.out.println("Palabra fue eliminada correctamente.");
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
}

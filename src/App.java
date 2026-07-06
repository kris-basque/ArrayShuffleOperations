import java.util.Arrays;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        
        //Declarando um array com os números pedidos no exercício
        int[] numbers = {12, 43, 56, 78, 34, 23, 89, 90, 65, 31};
        //Classe do Java que para gerar números aleatórios

        //Exibindo a array da forma que ela foi criada
        System.out.println("Array na Ordem correta: " + Arrays.toString(numbers));

        //Gerando um array aleatório
        Random rand = new Random();
        for (int i = numbers.length - 1; i > 0; i--) {
            //Gera um número randômico sem excluir ele da array guardando ele em J
            int j = rand.nextInt(i + 1);
            int temp = numbers[i];
            numbers[i] = numbers[j];
            numbers[j] = temp;     
        }
        //Imprimindo o array aleatorio 
        System.out.println("Array aleatória: " + Arrays.toString(numbers));  

        //Encontrando o valor máximo e o minimo detro da Array
        int min = numbers[0];
        int max = numbers[0];

        //Loop para percorrer a array buscando pelo maior e pelo menor número
        for (int i = 1; i < numbers.length; i++) {
            //Encontra o número Menor dentro da Array
            if (numbers[1] < min) {
                min = numbers[i];
            }
            //Encontra o número Maior dentro da Array
            if (numbers[1] > max) {
                max = numbers[i];
            }
            
        }
        //Imprime o que foi verificado no FOR
        System.out.println("Valor Mínimo (Jeito Difícil): " + min);
        System.out.println("Valor Máximo(Jeito Difícil): " + max);

        //Buscando o Valor MIN e MAX utilizando a calsse "Arrays.stream(numbers).min().getAsInt();""
        int minFacil = Arrays.stream(numbers).min().getAsInt();
        int maxFacil = Arrays.stream(numbers).max().getAsInt();

        System.out.println("Valor Mínimo (Jeito Fácil): " + minFacil);
        System.out.println("Valor Máximo(Jeito Fácil): " + maxFacil);

        int soma = 0;
        for (int i = 0; i < numbers.length; i++) {
            soma += numbers[i];
        }
        System.out.println("Soma de todos os números da Array: " + soma);

        //Ordenando a Array com a classe SORT
        Arrays.sort(numbers);
        System.out.println("Exibindo o array ordenada: " + Arrays.toString(numbers));




    }
}

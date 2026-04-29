// Josué Luís Pimenta Alecrim
// 1261948087
public class App {

    public static double calcularMedia(int[] numeros) {
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }
        return (double) soma / numeros.length;
    }
    public static void main(String[] args) {

        int[] valores = {10, 20, 30, 40, 50};

        double media = calcularMedia(valores);

        System.out.printf("A média é: %.2f", media);
    }
}
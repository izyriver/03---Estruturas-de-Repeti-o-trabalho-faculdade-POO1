//15. Mostre e calcule a série S = (37*38)/1 + (36*37)/2 + (35*36)/3 + ... + (1*2)/37.

public class Serie {
    public static void main(String[] args) {
        int numerador1 = 37;
        int numerador2 = 38;
        int denominador = 1;
        double soma = 0;

        do {
            double termo = (double)(numerador1 * numerador2) / denominador;
            System.out.println("(" + numerador1 + " * " + numerador2 + ") / " + denominador + " = " + termo);
            soma += termo;

            numerador1--;       // decrementa o primeiro numerador
            numerador2--;       // decrementa o segundo numerador
            denominador++;      // incrementa o denominador
        } while (denominador <= 37);

        System.out.println("Soma da série S = " + soma);
    }
}

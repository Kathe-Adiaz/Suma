package sumadigitos;
public class MainSuma {
    public static void main(String[] args) {
        SumaDigitos sd = new SumaDigitos();
        int numero = 12345;

        System.out.println("Entrada: " + numero);
        System.out.println("Descomposición: " + sd.descomponer(numero));
        System.out.println("Suma: " + sd.sumar(numero));
    }
}

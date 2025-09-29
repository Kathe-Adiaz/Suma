package sumadigitos;

public class SumaDigitos {

    public int sumar(int numero) {
        if (numero == 0) {
            return 0;
        }
        return (numero % 10) + sumar(numero / 10);
    }
    public String descomponer(int numero) {
        if (numero < 10) {
            return String.valueOf(numero);
        }
        return descomponer(numero / 10) + "+" + (numero % 10);
    }
}

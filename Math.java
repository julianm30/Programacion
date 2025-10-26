package apuntes;

public class Math {
    public static void main(String[] args) {

        // Op básicas.
        int absValue = Math.abs(-10); // Valor absoluto: 10
        double power = Math.pow(2, 3); // Potencia: 8.0
        double sqrt = Math.sqrt(16); // Raíz cuadrada: 4.0

        // Num ramdon.
        double random = Math.random(); // Número aleatorio entre 0.0 y 1.0

        // Redondeo.
        long round = Math.round(3.6); // Redondea a 4
        double floor = Math.floor(3.6); // Redondea hacia abajo: 3.0
        double ceil = Math.ceil(3.2); // Redondea hacia arriba: 4.0

        // Comparaciones.
        int max = Math.max(5, 9); // 9
        int min = Math.min(5, 9); // 5

    }

}

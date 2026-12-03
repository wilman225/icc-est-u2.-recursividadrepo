public class App {
    public static void main(String[] args) throws Exception {
        runEjemplo1();

    }
    //suma enteres consecutivos
    //Vamos a llamar a un met recursivo
    //sumaEnteros
    //5-> 5+4+3+2+1=15

    private static void runEjemplo1() {
        int num = 5;
        int res = sumaEnteros(num);
        System.out.println("La suma de los enteros consecutivos hasta " + num + " es: " + res);
    }

    private static int sumaEnteros(int num) {
        if (num == 0) {
            return 0;
        } else {
            return num + sumaEnteros(num - 1);
        }
    }
}

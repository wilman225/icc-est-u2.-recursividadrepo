public class App {
    public static void main(String[] args) throws Exception {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();

    }

    //Metodo para validar un texto palindrom


    private static void runEjemplo4(){
        String text = "radar";
        boolean res = isPalindromo(text, 0 ,text.length()-1);
        System.out.println("El texto es palindromo" + (res ? "Si" : "No"));


    }
    private static boolean isPalindromo(String text, int inicio, int fin){
        if(inicio >= fin)
            return true;

        if(text.charAt(inicio) != text.charAt(fin))
            return false;

        return isPalindromo(text, inicio + 1, fin -1)

    }



    private static void runEjemplo3(){
        int[]arr = new int[]{10, 0 ,5, 6, 3, 11, 22, 3};
        int indice = 0;
        int max = maximo(arr, indice);
        System.out.println("El numero maximo del arreglo es"  + max);
    }

    private static int maximo(int[] arr, int indice){
        if(arr == null  || arr.length == 0){
            throw new IllegalAccessError("arreglo no debe estar vacio");
        }
        if(indice == arr.length-1)
            return arr[indice];
        
        int maxRestante = maximo(arr, indice +1 );
        return Math.max(arr[indice], maxRestante);

         
    }







    //Contar los digitos
    //Vamos a llamar a un met recursivo
    //contarDigitos(num)
    // 7531-> 4


   

    private static void runEjemplo2() {
        int num = 7351;
        int res = contarDigitos(num);
        System.out.println("La cantidad de digitios" + num + " es: " + res);
    }


     private static int contarDigitos(int num) {
        if(num >=0 && num <10)
            return 1;
        return 1 + contarDigitos(num / 10);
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
        if (num == 0) 
            return 1;

        int res = num + sumaEnteros(num - 1);
        System.out.println(res);
        return num + sumaEnteros(num - 1);
        }
    }

//
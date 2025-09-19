package data1109;

public class Aula5 {
    public static void main(String []args){

        // int x = 10;
        // long x = 9_007_199_254_740_993L;
        
        int x = 10;
        double y = x;

        System.out.println("Valor de x: "+ x);
        System.out.println("Valor de y: "+ y);

        Boolean ehIgual = (x == y);
        System.out.println("X é igual a Y " + ehIgual);
    }

    void testeConversao02(){
        double d = 50.35;
        int i = d;

        System.out.println("Valor de d: "+ d);
        System.out.println("Valor de i: "+ i);
    }
}


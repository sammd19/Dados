import java.util.Random;
public class Main {
    public static void main(String[] args) {
        int d1 = 0  , d2 = 1, t1 = 0, t2 = 0 ;
        Random rand = new Random();
        while (d1 != d2) {

            d1 = rand.nextInt(6) + 1;
            d2 = rand.nextInt(6) + 1;

            System.out.println("Dado 1: " + d1 + ", Dado 2: " + d2);
            t1 = t1 + d1;
            t2 = t2 + d2;
        }
        if (d1 == d2){
            System.out.println("La sumatoria del dado 1 es: " + t1 + " y la sumatoria del dado 2 es :" + t2);
        }
        if (t1 > t2){
            System.out.println("El Dado 1 gana");
        }
        if (t1 < t2){
            System.out.println("El Dado 2 gana");
        }
        if (t1 == t2){
            System.out.println("Empate");
        }
        }
        }
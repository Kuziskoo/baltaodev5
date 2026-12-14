import java.util.Random;
public class Main {
        void main() {
                int[] sayilar = new int[50];
                Random randomsayilar = new Random();
                for (int i = 0; i < sayilar.length; i++) {
                        sayilar[i] = randomsayilar.nextInt(100);}
                siralama(sayilar);            //degisken kismi
                for (int i = 0; i < sayilar.length; i++) {
                        System.out.print(sayilar[i] + " ");}
                System.out.println();}

        public static void siralama(int[] sayilar) {         //degisken kismi
                for (int i = 0; i < sayilar.length; i++) {
                        for (int j = 0; j < sayilar.length - 1; j++) {
                                if (sayilar[j] > sayilar[j + 1]) {
                                        int kenardakisayilar = sayilar[j];
                                        sayilar[j] = sayilar[j + 1];
                                        sayilar[j + 1] = kenardakisayilar;
                                }}}}}
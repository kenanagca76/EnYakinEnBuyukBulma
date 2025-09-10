package org.example;

public class Main {
    public static void main(String[] args) {
        int[] dizi = {15, 12, 788, 1, -1, -778, 2, 0};
        int girilenSayi = 5;

        Integer kucukEnYakin = null;
        Integer buyukEnYakin = null;

        for (int eleman : dizi) {
            if (eleman < girilenSayi) {
                if (kucukEnYakin == null || eleman > kucukEnYakin) {
                    kucukEnYakin = eleman;
                }
            }
            if (eleman > girilenSayi) {
                if (buyukEnYakin == null || eleman < buyukEnYakin) {
                    buyukEnYakin = eleman;
                }
            }
        }

        System.out.println("Girilen Sayı : " + girilenSayi);
        System.out.println("Girilen sayıdan küçük en yakın sayı : " + kucukEnYakin);
        System.out.println("Girilen sayıdan büyük en yakın sayı : " + buyukEnYakin);

    }
}
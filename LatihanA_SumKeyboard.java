import java.util.Scanner;

public class LatihanA_SumKeyboard {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan bilangan pertama: ");
            int a = Integer.parseInt(input.nextLine());

            System.out.print("Masukkan bilangan kedua: ");
            int b = Integer.parseInt(input.nextLine());

            int sum = a + b;
            System.out.println("Hasil penjumlahan: " + sum);
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka!");
        } finally {
            input.close();
        }
    }
}

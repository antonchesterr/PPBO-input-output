import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LatihanB_HitungKata {
    public static void main(String[] args) {
        System.out.print("Masukkan satu baris teks: ");
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line = br.readLine().trim();
            if (line.isEmpty()) {
                System.out.println("Jumlah kata: 0");
            } else {
                String[] words = line.split("\\s+"); // split berdasarkan satu atau lebih spasi
                System.out.println("Jumlah kata: " + words.length);
            }
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan input: " + e.getMessage());
        }
    }
}

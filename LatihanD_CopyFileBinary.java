import java.io.*;

public class LatihanD_CopyFileBinary {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Penggunaan: java LatihanD_CopyFileBinary sumber tujuan");
            return;
        }

        String source = args[0];
        String destination = args[1];

        try (InputStream input = new FileInputStream(source);
             OutputStream output = new FileOutputStream(destination)) {

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }

            System.out.println("File berhasil disalin dari " + source + " ke " + destination);
        } catch (IOException e) {
            System.out.println("Gagal menyalin file: " + e.getMessage());
        }
    }
}

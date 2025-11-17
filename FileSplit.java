import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan nama file (misal: input.txt): ");
            String fileName = input.nextLine();

            System.out.print("Masukkan jumlah baris per file hasil: ");
            int linesPerFile = input.nextInt();

            Queue<String> queue = new LinkedList<>();

            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = reader.readLine()) != null) {
                queue.add(line);
            }
            reader.close();

            int fileCounter = 1;

            while (!queue.isEmpty()) {
                String outputFile = "output_" + fileCounter + ".txt";
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

                for (int i = 0; i < linesPerFile && !queue.isEmpty(); i++) {
                    writer.write(queue.poll());
                    writer.newLine();
                }

                writer.close();
                System.out.println("Membuat file: " + outputFile);

                fileCounter++;
            }

            System.out.println("\nProses selesai! File berhasil dipotong.");

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}


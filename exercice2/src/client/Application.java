package client;

import framework.ImageFramework;
import framework.FilterStrategy;
import framework.Compressor;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        ImageFramework framework = new ImageFramework();
        Scanner scanner = new Scanner(System.in);
        int[] data = {1, 2, 3, 4, 5};

        try {
            System.out.print("Enter Filter class name (e.g., client.DefaultFilter or adapter.FilterAdapter): ");
            String filterClass = scanner.nextLine();
            FilterStrategy filter = (FilterStrategy) Class.forName(filterClass).getConstructor().newInstance();
            framework.setFilterStrategy(filter);

            System.out.print("Enter Compressor class name (e.g., client.MyCompressor): ");
            String compressorClass = scanner.nextLine();
            Compressor compressor = (Compressor) Class.forName(compressorClass).getConstructor().newInstance();
            framework.setCompressor(compressor);

            System.out.println("Processing filter...");
            framework.processFilter(data);
            
            System.out.println("Processing compression...");
            framework.processCompress(data);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

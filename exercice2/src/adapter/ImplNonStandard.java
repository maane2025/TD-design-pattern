package adapter;

public class ImplNonStandard {
    public int[] appliquerFiltre(String filterName, int[] data) {
        System.out.println("Executing non-standard filter: " + filterName);
        for (int i = 0; i < data.length; i++) {
            data[i] = data[i] * 2; // Dummy operation
        }
        return data;
    }
}

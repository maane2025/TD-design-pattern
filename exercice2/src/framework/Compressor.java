package framework;

public abstract class Compressor {
    // Template Method
    public final int[] compresser(int[] data) {
        System.out.println("Starting compression skeleton...");
        data = part1(data);
        data = part2(data);
        System.out.println("Compression finished.");
        return data;
    }

    protected abstract int[] part1(int[] data);
    protected abstract int[] part2(int[] data);
}

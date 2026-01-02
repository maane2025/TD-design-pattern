package framework;

public class ImageFramework {
    private FilterStrategy filterStrategy;
    private Compressor compressor;

    public void setFilterStrategy(FilterStrategy filterStrategy) {
        this.filterStrategy = filterStrategy;
    }

    public void setCompressor(Compressor compressor) {
        this.compressor = compressor;
    }

    public int[] processFilter(int[] data) {
        if (filterStrategy == null) throw new IllegalStateException("Filter strategy not set");
        return filterStrategy.filter(data);
    }

    public int[] processCompress(int[] data) {
        if (compressor == null) throw new IllegalStateException("Compressor not set");
        return compressor.compresser(data);
    }
}

package adapter;

import framework.FilterStrategy;

public class FilterAdapter implements FilterStrategy {
    private ImplNonStandard oldImpl = new ImplNonStandard();

    @Override
    public int[] filter(int[] data) {
        return oldImpl.appliquerFiltre("LegacyFilter", data);
    }
}

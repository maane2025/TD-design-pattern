package client;

import framework.FilterStrategy;

public class DefaultFilter implements FilterStrategy {
    @Override
    public int[] filter(int[] data) {
        System.out.println("Applying default filter...");
        return data;
    }
}

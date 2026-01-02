package client;

import framework.Compressor;

public class MyCompressor extends Compressor {
    @Override
    protected int[] part1(int[] data) {
        System.out.println("MyCompressor: Part 1");
        return data;
    }

    @Override
    protected int[] part2(int[] data) {
        System.out.println("MyCompressor: Part 2");
        return data;
    }
}

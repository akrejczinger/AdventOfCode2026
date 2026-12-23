package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.FancyMicrowave;
import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day5 {
    static final Path INPUT_PATH = Path.of("./data/day5.txt");

    public static void main(String[] args) {
        List<String> lines = Util.readLines(INPUT_PATH);

        List<String> buttons = new ArrayList<>(List.of("[12]", "[*5]"));
        FancyMicrowave m = new FancyMicrowave(buttons);
        m.doOperations("[1] [2] [bksp] [3] [*5]");
        System.out.println("-----------------");
        System.out.println(m);
    }
}

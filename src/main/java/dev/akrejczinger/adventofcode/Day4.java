package dev.akrejczinger.adventofcode;

public class Day4 {
    final String CHARS = "roygbv";

    // Test inputs:
    //    rgbrgbrgbr
    //    ?rv
    //    o??v???y
    //    ??bg?v??
    //    ??b?????
    //    ???

    public static void main(String[] args) {
        System.out.println("Test");
    }

    private static String getShortestMatch(String pattern) {
        // For exact chars: need to match the pattern with the chars
        // questionmarks: any char is accepted
        // Overlay the pattern sub-strings with eachother? Detect repeating runs?
        // Exact chars in the string will be **guaranteed** runs within the final pattern
        // Except:
        // * repeated chars may be handled by the repeat mechanism itself
        // * Chars may be shifted between end/beginning of the pattern

        // Test input: rgbrgbrgbr
        // Longest run found from start: "rgb"
        // Try repeat-matching the pattern: it works

        // Test input: ?rv
        // QUestion marks jumped over, longest run: "rv"
        // Last char can be shifted to beginning: "vr"

        // Test input: o??v???y
        // pattern has to be at least length 3 because 3 unique exact chars exist
        // What lengths are possible?
        // pattern length 3 would make "o" land over "v"
        // pattern length 4 would make "v" land over "y"
        // So pattern length at least 5
        // Let's try overlaying the pattern with itself with 5-shift Merging it:
        // idx 12345
        // pat o??v?
        // pat ??y
        // res o?yv?
        // Final res can be filled with any char, e.g. oyyvv

        // Test input: ??bg?v??
        // Pattern length at least 3 (unique chars)
        // Overlay with 3-shift:
        // 123
        // ??b
        // g?v
        // ??
        // Currently "b" and "v" are clashing
        // Question marks at the ends can be shifted freely (if needed)
        // 123
        // ?bg
        // ?v?
        // ???
        // Now b and v clashing, shift once more
        // 123
        // bg?
        // v??
        // ???
        // b and v still clash -> pattern 3 not possible?
        // Let's try pattern length 4
        // 1234
        // ??bg
        // ?v??
        // ----
        // ?vbg, whith ? replaced by any char

        // Test input: ??b?????
        // Only one unique char -> single "b" can fill this
        // Test input: ??? -> no unique char, any single letter works

        // TODO test input with many exact chars?
        // Naive idea: matching string will have at least "boyoy" length. But in some cases there will be repeats.
        // ?b?boyoy
        // oy?b?
        // boy

        // smart way to detect whether letters will overlap with a given pattern length?
        // ?o?????r
        // (indexOf(r) - indexOf(o)) % patternLength == 0

        return "";
    }
}

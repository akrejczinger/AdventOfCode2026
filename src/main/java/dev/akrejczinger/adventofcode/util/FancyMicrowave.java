package dev.akrejczinger.adventofcode.util;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.*;

public class FancyMicrowave {
    private List<Integer> currentDisplay;
    private List<String> buttons;

    public FancyMicrowave(List<String> buttons) {
        this.currentDisplay = new ArrayList<>(List.of(0));
        this.buttons = buttons;
    }

    public int toInteger() {
        // Join the display digits
        int result = 0;
        for (Integer digit : currentDisplay) {
            result *= 10;
            result += digit;
        }
        return result;
    }

    private void setFromString(String input) {
        setFromInteger(Integer.parseInt(input));
    }

    private void setFromInteger(int number) {
        // Split the digits and store in currentDisplay
        List<Integer> result = Integer.toString(number)
            .chars()
            .mapToObj(c -> String.valueOf((char) c))
            .map(Integer::valueOf)
            .toList();
        this.currentDisplay = new ArrayList<>(result);
    }

    public void appendNumber(int number) {
        // button [A]
        if (currentDisplay.equals(List.of(0))) {
            currentDisplay = new ArrayList<>(List.of(number));
        } else {
            currentDisplay.add(number);
        }
    }

    public void multiply(int number) {
        // button [*A]
        this.setFromInteger(this.toInteger() * number);
    }

    public void divide(int number) {
        // button [/A]
        this.setFromInteger(this.toInteger() / number);
    }

    public void replace(int from, int to) {
        // button [A->B]
        List<Integer> result = this.currentDisplay.stream()
            .map(x -> x == from ? to : x)
            .toList();
        this.currentDisplay = new ArrayList<>(result);
    }

    public void oct() {
        // button [oct]
        String numStr = Integer.toOctalString(this.toInteger());
        this.setFromString(numStr);
    }

    public void backspace() {
        if (this.currentDisplay.size() > 1) {
            this.currentDisplay.removeLast();
        } else {
            this.currentDisplay = new ArrayList<>(List.of(0));
        }
    }

    private int getoperationInt(String operation) {
        return Integer.parseInt(operation, 1, operation.length(), 10);
    }

    public void doOperation(String operation) {
        if (operation.startsWith("*")) {
//            System.out.println(operation + " - mult");
            int number = getoperationInt(operation);
            multiply(number);
        } else if (operation.startsWith("/")) {
//            System.out.println(operation + " - div");
            int number = getoperationInt(operation);
            divide(number);
        } else if (operation.equals("oct")) {
//            System.out.println(operation + " - oct");
            oct();
        } else if (operation.equals("bksp")) {
//            System.out.println(operation + " - bksp");
            backspace();
        } else if (operation.contains("->")) {
//            System.out.println(operation + " - replace");
            String[] operands = operation.split("->");
            int from = Integer.parseInt(operands[0]);
            int to = Integer.parseInt(operands[1]);
            replace(from, to);
        } else {
//            System.out.println(operation + " - add digit");
            // single integer
            appendNumber(Integer.parseInt(operation));
        }
    }

    public void reset() {
        this.currentDisplay = new ArrayList<>(List.of(0));
    }

    public void doOperations(List<String> operations) {
        doOperations(String.join(" ", operations));
    }

    public void doOperations(String operations) {
        List<String> ops = splitOperations(operations);
        for (String operation : ops) {
            doOperation(operation);
        }
    }

    public static List<String> splitOperations(String operations) {
        // Matches any non-whitespace in [squarebrackets]
        Pattern p = Pattern.compile("\\[(\\S+)\\]");
        Matcher m = p.matcher(operations);

        List<String> result = new ArrayList<>();
        while (m.find()) {
            result.add(m.group(1));
        }
        return result;
    }

    @Override
    public String toString() {
        return this.currentDisplay.toString();
    }

    public List<String> getButtons() {
        return buttons;
    }

    public List<Integer> getCurrentDisplay() {
        return currentDisplay;
    }
}

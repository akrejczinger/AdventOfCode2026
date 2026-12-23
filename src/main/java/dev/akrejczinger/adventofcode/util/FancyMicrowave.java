package dev.akrejczinger.adventofcode.util;

import java.util.ArrayList;
import java.util.List;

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

    public void setFromString(String input) {
        setFromInteger(Integer.parseInt(input));
    }

    public void setFromInteger(int number) {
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
        } else if (currentDisplay.size() < 4) {
            currentDisplay.add(number);
        }
    }

    public void multiply(int number) {
        // button [*A]
        int result = this.toInteger() * number;
        if (result < 10000) {
            this.setFromInteger(result);
        }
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
        int result = Integer.parseInt(numStr);
        if (result < 10000) {
            this.setFromInteger(result);
        }
    }

    public void backspace() {
        if (this.currentDisplay.size() > 1) {
            this.currentDisplay.removeLast();
        } else {
            this.currentDisplay = new ArrayList<>(List.of(0));
        }
    }

    private int getOperationInt(String operation) {
        return Integer.parseInt(operation, 1, operation.length(), 10);
    }

    public void pressButton(String buttonText) {
        // Strip the surrounding brackets: "[*5]" -> "*5"
        String operation = buttonText.substring(1, buttonText.length() - 1);
        if (operation.startsWith("*")) {
//            System.out.println(operation + " - mult");
            int number = getOperationInt(operation);
            multiply(number);
        } else if (operation.startsWith("/")) {
//            System.out.println(operation + " - div");
            int number = getOperationInt(operation);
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
        for (String operation : operations) {
            pressButton(operation);
        }
    }

    public void doOperations(String operations) {
        doOperations(splitOperations(operations));
    }

    public static List<String> splitOperations(String operations) {
        return List.of(operations.split(" "));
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

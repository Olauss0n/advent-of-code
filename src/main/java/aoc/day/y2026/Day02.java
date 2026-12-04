package aoc.day.y2026;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import aoc.day.AdventOfCodeSolver;
import aoc.util.parse.Parser;

public class Day02 implements AdventOfCodeSolver {

    @Override
    public Object solvePartOne(String input, boolean isExample) {
        List<String> inputList = Parser.toList(input, "");
        return calculateTotalDistance(inputList);
    }

    @Override
    public Object solvePartTwo(String input, boolean isExample) {
        List<String> sortedInputList = Parser.toList(input, "").stream()
                .sorted(Comparator.comparingInt(ORDER::get))
                .toList();
        return calculateTotalDistance(sortedInputList);
    }

    private Integer calculateTotalDistance(List<String> inputList) {
        int totalDistance = 0;
        String current = "r";
        for (String next : inputList) {
            totalDistance += calculateDistance(current, next);
            current = next;
        }
        return totalDistance;
    }

    private Integer calculateDistance(String firstLetter, String secondLetter) {
        Integer first = getPosition(firstLetter);
        Integer second = getPosition(secondLetter);
        return (first < second) ? second - first : 6 - first + second;
    }

    private Integer getPosition(String letter) {
        return switch (letter) {
            case "r" -> 1;
            case "o" -> 2;
            case "y" -> 3;
            case "g" -> 4;
            case "b" -> 5;
            case "v" -> 6;
            default -> throw new IllegalStateException();
        };
    }

    private static final Map<String, Integer> ORDER = Map.of(
            "r", 1,
            "v", 2,
            "b", 3,
            "g", 4,
            "y", 5,
            "o", 6);
}

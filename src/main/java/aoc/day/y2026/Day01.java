package aoc.day.y2026;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import aoc.day.AdventOfCodeSolver;
import aoc.util.parse.Parser;

public class Day01 implements AdventOfCodeSolver {
    @Override
    public Object solvePartOne(String input, boolean isExample) {
        return populateMap(input).entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    @Override
    public Object solvePartTwo(String input, boolean isExample) {
        return populateMap(input).entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    private HashMap<Integer, Integer> populateMap(String input) {
        List<Integer> inputList =
                Parser.toList(input).stream().map(Integer::parseInt).toList();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (Integer number : inputList) {
            if (!map.containsKey(number)) {
                map.put(number, 1);
            } else {
                map.replace(number, map.get(number), map.get(number) + 1);
            }
        }
        return map;
    }
}

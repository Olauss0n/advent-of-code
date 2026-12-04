package aoc.day.y2026;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import aoc.day.AdventOfCodeSolver;
import aoc.util.parse.Parser;

public class Day01 implements AdventOfCodeSolver {

    @Override
    public Object solvePartOne(String input, boolean isExample) {
        return solve(input, Comparator.reverseOrder());
    }

    @Override
    public Object solvePartTwo(String input, boolean isExample) {
        return solve(input, Comparator.naturalOrder());
    }

    private long solve(String input, Comparator<Long> order) {
        return Parser.toList(input).stream()
                .map(Long::parseLong)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(order))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }
}

package aoc.day.y2024;

import aoc.day.AdventOfCodeBaseTest;
import aoc.day.exceptions.NoExampleSolutionGivenException;

public class Day17Test extends AdventOfCodeBaseTest {
    @Override
    protected Object getExampleSolutionPartOne() {
        return "4,6,3,5,6,3,5,2,1,0";
    }

    @Override
    protected Object getExampleSolutionPartTwo() {
        throw new NoExampleSolutionGivenException();
    }

    @Override
    protected Object getExpectedSolutionPartOne() {
        return "1,6,7,4,3,0,5,0,6";
    }
}

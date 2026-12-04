package aoc.day;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import aoc.day.exceptions.NoExampleGivenException;
import aoc.day.exceptions.NoExampleSolutionGivenException;
import aoc.util.exception.FileNotFoundException;
import aoc.util.exception.IncorrectExampleException;
import aoc.util.exception.NoPuzzleAvailableException;
import aoc.util.exception.NotImplementedException;
import aoc.util.io.Reader;
import lombok.RequiredArgsConstructor;

import static org.junit.jupiter.api.Assertions.assertEquals;

public abstract class AdventOfCodeBaseTest {

    private AdventOfCodeSolver solver;

    protected AdventOfCodeSolver getSolver() {
        if (solver == null) {
            try {
                String solverClassName = getClass().getName().replaceFirst("Test$", "");
                Class<?> solverClass = Class.forName(solverClassName);
                solver = (AdventOfCodeSolver)
                        solverClass.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new IllegalStateException(
                        "Could not instantiate solver for " + getClass().getSimpleName(), e);
            }
        }
        return solver;
    }

    protected abstract Object getExampleSolutionPartOne();

    protected abstract Object getExampleSolutionPartTwo();

    protected Object getExpectedSolutionPartOne() {
        return null;
    }

    protected Object getExpectedSolutionPartTwo() {
        return null;
    }

    protected String getInput() {
        return Reader.readInput(getSolver().getClass());
    }

    protected String getExampleInput() {
        return Reader.readExampleInput(getSolver().getClass());
    }

    protected String getExampleInputPartTwo() {
        try {
            return Reader.readExampleInputPartTwo(getSolver().getClass());
        } catch (FileNotFoundException e) {
            return getExampleInput();
        }
    }

    @BeforeEach
    public void setup() {
        getSolver().setup();
    }

    @Test
    public void testPartOne() {
        runAndVerifyPart(Part.ONE);
    }

    @Test
    public void testPartTwo() {
        runAndVerifyPart(Part.TWO);
    }

    private void runAndVerifyPart(Part part) {
        try {
            String input = getInput();
            Object actual = switch (part) {
                case ONE -> getSolver().solvePartOne(input, false);
                case TWO -> getSolver().solvePartTwo(input, false);
            };
            System.out.printf("Part %d: \n%s\n", part.number, actual);

            Object expected = switch (part) {
                case ONE -> getExpectedSolutionPartOne();
                case TWO -> getExpectedSolutionPartTwo();
            };
            if (expected != null) {
                assertSolutionMatches(expected, actual, "Part " + part.number + " real solution mismatch.");
            }
        } catch (FileNotFoundException e) {
            Assumptions.abort("Real input file missing: " + e.getMessage());
        } catch (NotImplementedException e) {
            System.out.printf("Part %d: \nNot implemented.\n", part.number);
        } catch (NoPuzzleAvailableException e) {
            System.out.printf("Part %d: \nNo puzzle available.\n", part.number);
        }
    }

    @Test
    public void verifyExamplePartOne() {
        verifyExample(Part.ONE);
    }

    @Test
    public void verifyExamplePartTwo() {
        verifyExample(Part.TWO);
    }

    private void verifyExample(Part part) {
        try {
            String input = switch (part) {
                case ONE -> getExampleInput();
                case TWO -> getExampleInputPartTwo();
            };
            Object expected = switch (part) {
                case ONE -> getExampleSolutionPartOne();
                case TWO -> getExampleSolutionPartTwo();
            };
            if (expected == null) {
                System.out.printf("Example part %d: No solution provided to verify against.", part.number);
                return;
            }
            Object actual = switch (part) {
                case ONE -> getSolver().solvePartOne(input, true);
                case TWO -> getSolver().solvePartTwo(input, true);
            };

            System.out.printf("Example part %d: \n%s\n", part.number, actual);
            assertSolutionMatches(expected, actual, "Part " + part + " example solution mismatch.");
        } catch (NoExampleGivenException e) {
            System.out.printf("No example was given for part %d. \n", part.number);
        } catch (NoExampleSolutionGivenException e) {
            System.out.printf("No example solution was given for part %d.\n", part.number);
        } catch (NotImplementedException e) {
            System.out.printf("Part %d is not implemented.\n", part.number);
        } catch (NoPuzzleAvailableException e) {
            System.out.printf("No puzzle is available for part %d.\n", part.number);
        } catch (IncorrectExampleException e) {
            System.out.printf("There is no correct example solution for part %d.\n", part.number);
        } catch (FileNotFoundException e) {
            Assumptions.abort("Missing example file: " + e.getMessage());
        }
    }

    private void assertSolutionMatches(Object expected, Object actual, String errorMessage) {
        if (expected instanceof Number expectedNumber && actual instanceof Number actualNumber) {
            assertEquals(expectedNumber.longValue(), actualNumber.longValue(), errorMessage);
        } else {
            assertEquals(expected, actual, errorMessage);
        }
    }

    @RequiredArgsConstructor
    private enum Part {
        ONE(1),
        TWO(2);

        private final int number;
    }
}

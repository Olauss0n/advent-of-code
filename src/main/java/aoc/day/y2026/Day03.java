package aoc.day.y2026;

import java.util.List;

import aoc.day.AdventOfCodeSolver;
import aoc.util.grid.Matrix;
import aoc.util.grid.Position;
import aoc.util.parse.Parser;

public class Day03 implements AdventOfCodeSolver {

    @Override
    public Object solvePartOne(String input, boolean isExample) {
        Matrix<String> matrix = Parser.toStringMatrix(input);
        List<Position> positions = matrix.findPositions("#");
        int numberOfSquares = 0;
        for (int i = 0; i < positions.size() - 1; i++) {
            for (int j = i + 1; j < positions.size(); j++) {
                Position first = positions.get(i);
                Position second = positions.get(j);

                int dx = Math.abs(first.xPos() - second.xPos());
                int dy = Math.abs(first.yPos() - second.yPos());

                if (dx > 0 && dx == dy) {
                    Position firstMirror = new Position(first.xPos(), second.yPos());
                    Position secondMirror = new Position(second.xPos(), first.yPos());
                    if (positions.contains(firstMirror) && positions.contains(secondMirror)) {
                        numberOfSquares += 1;
                    }
                }
            }
        }
        return numberOfSquares / 2;
    }

    @Override
    public Object solvePartTwo(String input, boolean isExample) {
        Matrix<String> matrix = Parser.toStringMatrix(input);
        List<Position> positions = matrix.findPositions("#");
        int numberOfSquares = 0;
        for (Position first : positions) {
            for (Position second : positions) {
                if (first == second) {
                    continue;
                }
                int dx = second.xPos() - first.xPos();
                int dy = second.yPos() - first.yPos();

                Position firstRotated = new Position(second.xPos() - dy, second.yPos() + dx);
                Position secondRotated = new Position(first.xPos() - dy, first.yPos() + dx);

                if (positions.contains(firstRotated) && positions.contains(secondRotated)) {
                    numberOfSquares += 1;
                }
            }
        }
        return numberOfSquares / 4;
    }
}

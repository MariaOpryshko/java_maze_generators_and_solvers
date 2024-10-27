package backend.academy.logic.generators;

import backend.academy.data.Cell;
import backend.academy.data.Maze;
import backend.academy.logic.generators.intefaces.Generator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class KruskalGenerate implements Generator {

    Map<Integer, Set<Cell>> componentsByNum = new HashMap<Integer, Set<Cell>>();
    Map<Cell, Integer> numByComponent = new HashMap<Cell, Integer>();
    ArrayList<Cell> wallsWaitList = new ArrayList<Cell>();

    @Override
    public Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);
        mazeFirstInit(maze);

        while (componentsByNum.size() != 1) {

            Cell pickedWall = wallsWaitList.remove(0);
            Collections.shuffle(wallsWaitList);

            wallsWaitList.remove(pickedWall);
            Cell pickedPassageCell = new Cell(pickedWall.row(), pickedWall.col(), Cell.Type.PASSAGE);

            unionComponents(pickedPassageCell, maze);

        }
        return maze;
    }

    public void mazeFirstInit(Maze maze) {
        int componentNum = 1;

        for (int i = 0; i < maze.height(); i++) {
            for (int j = 0; j < maze.width(); j++) {
                if (i % 2 == 0 && j % 2 == 0) {
                    Cell cell = new Cell(i, j, Cell.Type.PASSAGE);

                    maze.setCell(cell);
                    componentsByNum.computeIfAbsent(componentNum, key -> new HashSet<>()).add(cell);
                    numByComponent.put(cell, componentNum);

                    componentNum++;
                } else if (i % 2 != j % 2) {
                    Cell cell = new Cell(i, j, Cell.Type.WALL);
                    wallsWaitList.add(cell);
                }
            }
        }
    }

    /**
     * Refactor components that are unioned after pickedCell will be a PASSAGE.
     * If pickedCell connects one component to itself, then pickedCell remains WALL cell.
     */
    public void unionComponents(Cell pickedCell, Maze maze) {
        ArrayList<Cell> neighbors = maze.getPassageNeighbors(pickedCell);
        neighbors.removeIf((cell) -> cell.isEmpty() || cell.type() != Cell.Type.PASSAGE);

        Set<Integer> unionedComponents = new HashSet<Integer>();

        unionedComponents.addAll(
            neighbors.stream()
                .map(cell -> numByComponent.get(cell))
                .collect(Collectors.toSet())
        );

        int newComponentNum = unionedComponents.iterator().next();
        unionedComponents.remove(newComponentNum);

        // проверка, что pickedCell не обьединяла один компонент сам с собой
        if (!unionedComponents.isEmpty()) {

            maze.setCell(pickedCell);

            componentsByNum.get(newComponentNum).add(pickedCell);
            numByComponent.put(pickedCell, newComponentNum);

            for (int componentNum : unionedComponents) {
                Set<Cell> cellsInUnionedComponent = componentsByNum.get(componentNum);
                componentsByNum.get(newComponentNum).addAll(cellsInUnionedComponent);

                componentsByNum.remove(componentNum);

                for (Cell cell : cellsInUnionedComponent) {
                    numByComponent.remove(cell);
                    numByComponent.put(cell, newComponentNum);
                }
            }
        }
    }
}

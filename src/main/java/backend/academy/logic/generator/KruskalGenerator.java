package backend.academy.logic.generator;

import backend.academy.data.Cell;
import backend.academy.data.Maze;
import backend.academy.logic.generator.api.Generator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class KruskalGenerator implements Generator {
    private final Map<Integer, Set<Cell>> componentsByNum;
    private final Map<Cell, Integer> numByComponent;
    private final List<Cell> wallsWaitList;

    public KruskalGenerator() {
        componentsByNum = new HashMap<>();
        numByComponent = new HashMap<>();
        wallsWaitList = new ArrayList<>();
    }

    @Override
    public Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);
        mazeFirstInit(maze);

        while (componentsByNum.size() != 1) {

            Cell pickedWall = wallsWaitList.removeFirst();
            Collections.shuffle(wallsWaitList);

            wallsWaitList.remove(pickedWall);
            Cell pickedPassageCell = new Cell(pickedWall.row(), pickedWall.col(), Cell.Type.PASSAGE);

            unionComponents(pickedPassageCell, maze);

        }
        return maze;
    }

    private void mazeFirstInit(Maze maze) {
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

    // Обьединение компонент после превращения выбранной ячейки pickedCell в проход
    // Если выбранная ячейка соединяет компоненту саму с собой, то ячейка остается стеной
    public void unionComponents(Cell pickedCell, Maze maze) {
        List<Cell> neighbors = maze.getPassageNeighbors(pickedCell);

        Set<Integer> numsOfUnionedComponents = neighbors.stream()
            .map(numByComponent::get).collect(Collectors.toSet());

        int newComponentNum = numsOfUnionedComponents.iterator().next();
        numsOfUnionedComponents.remove(newComponentNum);

        // проверка, что pickedCell не обьединяла один компонент сам с собой
        if (!numsOfUnionedComponents.isEmpty()) {

            maze.setCell(pickedCell);

            componentsByNum.get(newComponentNum).add(pickedCell);
            numByComponent.put(pickedCell, newComponentNum);

            for (int componentNum : numsOfUnionedComponents) {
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

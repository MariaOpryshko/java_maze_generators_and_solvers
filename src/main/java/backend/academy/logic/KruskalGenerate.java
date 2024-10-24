package backend.academy.logic;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.interfaces.Generator;
import backend.academy.presentation.RenderImpl;

public class KruskalGenerate implements Generator{
    int height;
    int width;
    Cell[][] grid;

    Map<Integer, Set<Cell>> componentsByNum = new HashMap<Integer, Set<Cell>>();
    Map<Cell, Integer> numByComponent = new HashMap<Cell, Integer>();
    ArrayList<Cell> walls = new ArrayList<Cell>();

    @Override
    public Maze generate(int height, int width){
        this.height = height;
        this.width = width;
        this.grid = new Cell[height][width];

        componentsInit();
    
        while(componentsByNum.size() != 1) {

            Cell pickedWall = pickRandCell(walls);

            walls.remove(pickedWall);
            Cell newPassageCell = new Cell(pickedWall.row(), pickedWall.col(), Cell.Type.PASSAGE);

            ArrayList<Cell> neighbors = getNeighbors(newPassageCell);
            neighbors.removeIf((cell) -> cell.type().equals(Cell.Type.WALL));

            unionComponents(neighbors, newPassageCell);

        }
        return new Maze(height, width, grid);
    }

    private void setCell(Cell cell) {
        grid[cell.row()][cell.col()] = cell;
    }

    private Cell pickRandCell(ArrayList<Cell> cells) {
        Random random = new Random();

        int randIndex = random.nextInt(cells.size());

        return cells.get(randIndex);
    }

    public void componentsInit(){
        int componentNum = 1;

        for (int i = 0; i < height; i ++) {    
            for (int j = 0; j < width; j ++) {
                if(i % 2 == 0 && j % 2 == 0) {
                    Cell cell = new Cell(i, j, Cell.Type.PASSAGE);
                
                    setCell(cell);
                    componentsByNum.computeIfAbsent(componentNum, _ -> new HashSet<>()).add(cell);
                    numByComponent.put(cell, componentNum);

                    componentNum++;
                } else  if (i % 2 != j % 2){
                    Cell cell = new Cell(i, j, Cell.Type.WALL);
                    walls.add(cell);
                }
            }
        }
    }

    public ArrayList<Cell> getNeighbors(Cell cell) {
        ArrayList<Cell> neighbors = new ArrayList<Cell>();

        if (cell.row() > 0 && grid[cell.row() - 1][cell.col()] != null) {
            Cell up = grid[cell.row() - 1][cell.col()];
            neighbors.add(up);
        }

        if (cell.row() < height - 1 && grid[cell.row() + 1][cell.col()] != null) {
            Cell down = grid[cell.row() + 1][cell.col()];
            neighbors.add(down);
        }

        if (cell.col() > 0 && grid[cell.row()][cell.col() - 1] != null) {
            Cell left = grid[cell.row()][cell.col() - 1];
            neighbors.add(left);
        }

        if (cell.col() < width - 1 && grid[cell.row()][cell.col() + 1] != null) {
            Cell right = grid[cell.row()][cell.col() + 1];
            neighbors.add(right);
        }

        return neighbors;
    }

    public void unionComponents(ArrayList<Cell> cells, Cell pickedCell) {
        Set<Integer> componentsNum = new HashSet<Integer>();

        componentsNum.addAll(
            cells.stream()
                .map(cell -> numByComponent.get(cell))
                .collect(Collectors.toSet())
        );

        int newComponentNum = componentsNum.iterator().next();
        
        if (componentsNum.size() > 1) {
            setCell(pickedCell);
            componentsByNum.get(newComponentNum).add(pickedCell);
            numByComponent.put(pickedCell, newComponentNum);
        }
        
        componentsNum.remove(newComponentNum);

        for (int componentNum : componentsNum) {
            Set<Cell> unionedComponents = componentsByNum.get(componentNum);
            componentsByNum.get(newComponentNum).addAll(unionedComponents);

            componentsByNum.remove(componentNum);

            for (Cell unionedComponent : unionedComponents) {
                numByComponent.remove(unionedComponent);
                numByComponent.put(unionedComponent, newComponentNum);
            }
        }
        
    }
}

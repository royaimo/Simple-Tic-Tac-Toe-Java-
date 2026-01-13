package tictactoe;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static char[][] theGrid = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        printEmptyGrid(theGrid);
//        fillGrid(listWithSymbol, theGrid);
//        analyzePlayState(theGrid);
//        printGrid(theGrid);
        fillGrid(theGrid);
        playGame(theGrid);
    }


    static void playGame(char[][] grid) {
        Scanner sc = new Scanner(System.in);
        char playerMode = 'X';
        while (true) {
            try {
                System.out.println("Ingrese coordenadas: ");
                int rowInput = sc.nextInt() - 1;
                int colInput = sc.nextInt() - 1;

                if ((rowInput < 0 || rowInput > 2) || (colInput < 0 || colInput > 2)) {
                    System.out.println("Coordinates should be from 1 to 3!");
                    continue;
                }

                if (grid[rowInput][colInput] == ' ') {
                    grid[rowInput][colInput] = playerMode;
                    playerMode = (playerMode == 'X') ? 'O' : 'X';
                } else {
                    System.out.println("This cell is occupied! Choose another one!");
                }

            } catch (InputMismatchException e) {
                System.out.println("You should enter numbers!");
                sc.nextLine();
            }

            analyzePlayState(theGrid);
            printGrid(theGrid);
            if (xWin || oWin || emptyPlaces ==0) break;
        }
    }

    static boolean xWin = false;
    static boolean oWin = false;
    static int emptyPlaces = 0;
    static boolean thereIsWinner = false;

    static void analyzePlayState(char[][] grid) {
        xWin = false;
        oWin = false;
        emptyPlaces = 0;
        int playerX = 0;
        int playerO = 0;
        //busqueda horinzontal de ganadores
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == ' ') {
                    emptyPlaces++;
                }
                //linea de 3 horizontal X
                if (grid[row][column] == 'X') {
                    playerX++;
                    if (column == 2 && playerX == 3) {
                        xWin = true;
                        playerX = 0;
                        //thereIsWinner = true;
                        break;
                    }
                }
                //reseteo a 0 jugador X si la linea no tiene ganador
                if (column == 2 && !xWin) {
                    playerX = 0;
                }
                //linea de 3 horizontal O
                if (grid[row][column] == 'O') {
                    playerO++;
                    if (column == 2 && playerO == 3) {
                        oWin = true;
                        playerO = 0;
                        // thereIsWinner = true;
                        break;
                    }
                }
                //linea de 3 horizontal O
                if (column == 2 && !oWin) {
                    playerO = 0;
                }
            }
        }

        //busqueda vertical de ganadores
        for (int column = 0; column < grid.length; column++) {
            for (int row = 0; row < grid[column].length; row++) {
                //linea de 3 horizontal X
                if (grid[row][column] == 'X') {
                    playerX++;
                    if (row == 2 && playerX == 3) {
                        xWin = true;
                        playerX = 0;
                        // thereIsWinner = true;
                        break;
                    }
                }
                //reseteo a 0 jugador X si la linea no tiene ganador
                if (row == 2 && !xWin) {
                    playerX = 0;
                }
                //linea de 3 VERTICAL O
                if (grid[row][column] == 'O') {
                    playerO++;
                    if (row == 2 && playerO == 3) {
                        oWin = true;
                        playerO = 0;
                        // thereIsWinner = true;
                        break;
                    }
                }
                //reseteo a 0 jugador O si la linea no tiene ganador
                if (row == 2 && !oWin) {
                    playerO = 0;
                }
            }
        }

        //busqueda DIAGONAL de ganadores DE [0,0] a [2,2]
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                //linea de 3 horizontal X
                if (row == column && grid[row][column] == 'X') {
                    playerX++;
                    if (row == 2 && playerX == 3) {
                        xWin = true;
                        playerX = 0;
                        //thereIsWinner = true;
                        break;
                    }
                }
                //reseteo a 0 jugador X si la linea no tiene ganador
                if (row == 2 && column == 2 && !xWin) {
                    playerX = 0;
                }

                //linea de 3 horizontal O
                if (row == column && grid[row][column] == 'O') {
                    playerO++;
                    if (row == 2 && column == 2 && playerO == 3) {
                        oWin = true;
                        playerO = 0;
                        //thereIsWinner = true;
                        break;
                    }
                }
                //reseteo a 0 jugador O si la linea no tiene ganador
                if (row == 2 && column == 2 && !oWin) {
                    playerO = 0;
                }
            }
        }

        //busqueda DIAGONAL de ganadores DE [0,2] a [2,0]
        //puntos cardinales [0,2] [1,1] [2,0]
        int index = 2;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                //linea de 3 horizontal X
                if (column == index && grid[row][column] == 'X') {
                    playerX++;
                    index--;
                    if (row == 2 && playerX == 3) {
                        xWin = true;
                        playerX = 0;
                        //thereIsWinner = true;
                        break;
                    }
                }
                //reseteo a 0 jugador X si la linea no tiene ganador
                if (row == 2 && column == 0 && !xWin) {
                    playerX = 0;
                }

                if (column == index && grid[row][column] == 'O') {
                    playerO++;
                    index--;
                    if (row == 2 && playerO == 3) {
                        oWin = true;
                        playerO = 0;
                        //thereIsWinner = true;
                        break;
                    }
                }
                //reseteo a 0 jugador O si la linea no tiene ganador
                if (row == 2 && column == 0 && !oWin) {
                    playerO = 0;
                }
            }
        }
    }


    static void printGrid(char[][] grid) {
        System.out.println("---------");
        for (int row = 0; row < grid.length; row++) {
            System.out.print("| ");
            for (int column = 0; column < grid[row].length; column++) {
                System.out.print(grid[row][column] + " ");
            }
            System.out.print("|\n");
        }
        System.out.println("---------");

        if (xWin) {
            System.out.println("X wins");
        } else if (oWin) {
            System.out.println("O wins");
        } else if (emptyPlaces == 0) {
            System.out.println("Draw");
        }

    }

    static void printEmptyGrid(char[][] grid) {
        System.out.println("---------");
        for (int row = 0; row < grid.length; row++) {
            System.out.print("| ");
            for (int column = 0; column < grid[row].length; column++) {
                System.out.print(grid[row][column] + " ");
            }
            System.out.print("|\n");
        }
        System.out.println("---------");
    }

    static void fillGrid(char[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                grid[i][j] = ' ';
            }
        }
    }
}

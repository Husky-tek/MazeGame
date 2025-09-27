/*
James Catbagan
CL2
[CS1101] Comprehensive Lab 2
This work is to be done individually. It is not permitted to.
share, reproduce, or alter any part of this assignment for any
purpose. Students are not permitted to share code, upload
this assignment online in any form, or view/receive/
modifying code written by anyone else. This assignment is part.
of an academic course at The University of Texas at El Paso and
a grade will be assigned for the work produced individually by
the student.
*/
import java.io.FileReader;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class CL2_Catbagan {
    public static boolean gameStart;
    public static boolean gameOpen = true;
    public static char[][] mazeCreate;
    public static Scanner userinput = new Scanner(System.in);
    public static int positionX;
    public static int positionY;
    public static void main(String[] args) throws FileNotFoundException {
        while (gameOpen) {
            try {
                System.out.println("please input path of maze file");
                String mapInput = userinput.next();
                mazeCreate = new char[createSquareMaze(mapInput)][createSquareMaze(mapInput)]; //creates the maze and calculates size from the file
                loadMaze(mapInput);
                findStartPosition();
                gameStart = true;  
            } catch (Exception e) {
                System.out.println("File not found, please check if file path is correct\n" + e);
            }
            while (gameStart) {
                displayMaze();
                System.out.println("Move controls \nw = up, a = left, s = down, d = right\nP = you, # = wall, F = exit, S = starting point");
                boolean validmove = movePlayer(userinput.nextLine());
            while (!validmove) {
                validmove = movePlayer(userinput.nextLine());
            }//will keep looping until user makes a valid move
            if (mazeCreate[positionY][positionX] == 'F') { 
                System.out.println("Escaped!,\nWould you like to play another?\n(1 = yes/2 = exit game)");
                String lastInput = userinput.next();
                if (Integer.parseInt(lastInput) == 1) {
                    gameStart = false;
                }else{
                    System.exit(0);
                }
            }//win condition
            }//end of while loop
            
        }
        
    }//end of main
   
    public static int createSquareMaze(String mapInput)throws FileNotFoundException{ 
        int mazeSize = 0;
        FileReader mazeReader = new FileReader(mapInput);
        Scanner mazeScanner = new Scanner(mazeReader);
        try {
            while (mazeScanner.hasNextLine()) {
                mazeScanner.nextLine();
                mazeSize++; //Since all of the mazes are square, it is only necessary to count how many rows are there
            }
            mazeScanner.close();
        } 
        catch (Exception e) {
            System.out.println("something went wrong when creating the maze: " + e);
        }
        return mazeSize;
    }//end of createSquareMaze method

    public static void loadMaze(String mapInput) throws FileNotFoundException{
        try {
            FileReader mazeReader = new FileReader(mapInput);
            Scanner mazeScanner = new Scanner(mazeReader);
            for (int i = 0; i < mazeCreate.length; i++ ){
                if(mazeScanner.hasNextLine()){
                    String line = mazeScanner.nextLine();
                    char [] chars = line.toCharArray(); //Will only take the first letter as an input
                    for (int j = 0; j < mazeCreate[i].length; j++) {
                        mazeCreate[i][j] = chars[j];
                    }   
                }
            }
            mazeScanner.close();
        } catch (Exception e) {
            System.out.println("LoadMaze error!\n" + e);
        }
    }//end of loadMaze Method

    public static void findStartPosition (){
        for (int i = 0; i < mazeCreate.length; i++) {
            for (int j = 0; j < mazeCreate[i].length; j++) {
                if (mazeCreate[i][j] == 'S') {
                    positionX = j;
                    positionY = i;
                }//Sets players position to the starting point
            }
        }
    }//end of findStartPosition
    
    public static void displayMaze(){
        char[][] displayedMaze = new char[mazeCreate.length][mazeCreate.length]; //Made a seprate array to make sure it the players position will not affect the original.
        for (int i = 0; i < displayedMaze.length; i++) {
            for (int j = 0; j < displayedMaze[i].length; j++) {
                displayedMaze[i][j] = mazeCreate[i][j];
                if (j == positionX && i == positionY) {
                    displayedMaze[i][j] = 'P';
                }
            }    
        }
        for (int i = 0; i < displayedMaze.length; i++) {
            System.out.println(displayedMaze[i]);
        }
    }//end of displayMaze

    public static boolean movePlayer(String a){
        int newRow = positionX;
        int newCol = positionY;
        switch (a) {
            case "w":
                newCol--;
                break;
            case "a":
                newRow--;
                break;
            case "s":
                newCol++;
                break;
            case "d":
                newRow++;
                break;
            default:
                System.out.println("Please make a valid input");
                break;
        }//end of switch
        if (newRow < 0 || newRow >= mazeCreate.length || newCol < 0 || newCol >= mazeCreate.length) {
            System.out.println("Out of bounds!"); //prints when player goes out of bounds
            return false; 
        }
        if (mazeCreate[newCol][newRow] == '#') {
            System.out.println("you hit a wall"); //prints if player moves into a wall
            return false;
        }else{ 
            positionX = newRow;
            positionY = newCol;
            return true;
        }
    }//end of moveplayer
}//end of class
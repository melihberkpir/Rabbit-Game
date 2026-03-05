/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author melih
 */
import java.util.Scanner;

public class RabbitGamePart1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Rabbit Game!!");
        System.out.println("GAME RULES:");
        System.out.println("1: You have to get correct answer to get a carrot");
        System.out.println("2: If you get to the place where the mouse is, you are going to lose all the carrots.");
        System.out.println("3: You can move around the playing field ");
        System.out.println("Please enter the Size :");
        int area_size = input.nextInt();
        int gamePoints = 0;
        int carrot = 0;
        int count = 0;

        int x_axis_player = (int) (Math.random() * (area_size) + 1);
        int y_axis_player = (int) (Math.random() * ((x_axis_player * 2) - 1) + 1);

        int x_axis_rabbit1 = (int) (Math.random() * (area_size) + 1);
        int y_axis_rabbit1 = (int) (Math.random() * ((x_axis_rabbit1 * 2) - 1) + 1);

        int x_axis_rabbit2 = (int) (Math.random() * (area_size) + 1);
        int y_axis_rabbit2 = (int) (Math.random() * ((x_axis_rabbit2 * 2) - 1) + 1);

        int x_axis_rabbit3 = (int) (Math.random() * (area_size) + 1);
        int y_axis_rabbit3 = (int) (Math.random() * ((x_axis_rabbit3 * 2) - 1) + 1);

        int x_axis_mouse1 = (int) (Math.random() * (area_size) + 1);
        int y_axis_mouse1 = (int) (Math.random() * ((x_axis_mouse1 * 2) - 1) + 1);

        int x_axis_mouse2 = (int) (Math.random() * (area_size) + 1);
        int y_axis_mouse2 = (int) (Math.random() * ((x_axis_mouse2 * 2) - 1) + 1);

        int x_axis_heaven = (int) (Math.random() * (area_size) + 1);
        int y_axis_heaven = (int) (Math.random() * ((x_axis_heaven * 2) - 1) + 1);

        int x_axis_hell = (int) (Math.random() * (area_size) + 1);
        int y_axis_hell = (int) (Math.random() * ((x_axis_hell * 2) - 1) + 1);

        if (!isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player,
                y_axis_player).equals("null")) {
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player,
                y_axis_player).equals("x_axis_rabbit1")) {
                x_axis_rabbit1 = (int) (Math.random() * area_size + 1);
                y_axis_rabbit1 = (int) (Math.random() * (x_axis_rabbit1 * 2) - 1) + 1;
            }
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player,
                y_axis_player).equals("x_axis_rabbit2")) {
                x_axis_rabbit2 = (int) (Math.random() * area_size + 1);
                y_axis_rabbit2 = (int) (Math.random() * (x_axis_rabbit2 * 2) - 1) + 1;
            }
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player,
                y_axis_player).equals("x_axis_mouse1")) {
                x_axis_mouse1 = (int) (Math.random() * area_size + 1);
                y_axis_mouse1 = ((int) (Math.random() * (x_axis_mouse1 * 2) - 1) + 1);
            }
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player,
                y_axis_player).equals("heavenx")) {
                x_axis_heaven = (int) (Math.random() * area_size + 1);
                y_axis_heaven = (int) (Math.random() * (x_axis_heaven * 2) - 1 + 1);
            }
        }

        boolean continue_game = true;
        while (continue_game) {
            showPlayer(area_size, x_axis_player, y_axis_player);
            System.out.println("Enter your move (8: up, 2: down, 6: right, 4: left): ");
            int selectmove = input.nextInt();
            if (canMove(x_axis_player,y_axis_player,selectmove,area_size)==true) {
                switch (selectmove) {
                case 8: // up
                    x_axis_player--;
                    break;
                case 2: // down
                    x_axis_player++;
                    break;
                case 6: // right
                    y_axis_player++;
                    break;
                case 4: // left
                    y_axis_player--;
                    break;
                default:
                    System.out.println("Invalid move. Try again.");

            }
            }
            else{System.out.println("You can't go to this direction from where you are");}
            
            if (exitToHeaven(x_axis_heaven, y_axis_heaven, x_axis_player, y_axis_player) == true) {
                System.out.println("You reached to Heaven Exit!!! ");
                System.out.println("Total carrot : " + carrot);
                System.out.println("Total points : " + gamePoints);
                showPlayer(area_size, x_axis_player, y_axis_player);
                continue_game = false;
                break;
            }
            if (exitToHell(x_axis_hell, y_axis_hell, x_axis_player, y_axis_player) == true) {
                System.out.println("You reached to Hell Exit!!! :((  You are lose ");
                showPlayer(area_size, x_axis_player, y_axis_player);
                continue_game = false;
                break;
            }
            if (isThereARat(x_axis_player, y_axis_player, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, carrot) == true) {
                if (carrot > 0) {
                    int rat_eaten_carrot = (int) (Math.random() * (carrot + 1));
                    carrot -= rat_eaten_carrot;
                    System.out.println("You met the rat. Amount of carrot eaten: "+ rat_eaten_carrot + "Total points: "+gamePoints + "Remaining carrot: "+ carrot);
                } 
            }
            if (isThereARabbit(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_player, y_axis_player, carrot) == true) {
                    int rabbit_eaten_carrot = (int) (Math.random() * (carrot + 1));
                    if (rabbit_eaten_carrot>carrot) {
                        carrot -= rabbit_eaten_carrot;
                        gamePoints+=5;
                        System.out.println("You met the rabbit and rabbit eat some of your carrots and you got 5 point");
                        System.out.println("Amount of carrot eaten: " + rabbit_eaten_carrot + "Total points: "+gamePoints + "Remaining carrot: "+ carrot); 
                    }
                    else{
                        System.out.println("You met the rabbit but your carrots not enough to feed the rabbit you lost 5 point");
                        gamePoints-=5;
                    }                  
                }
            if (isThereACarrot(x_axis_player, y_axis_player) == true) {
                if (GenerationAQuestion(gamePoints) == true) {
                    carrot++;
                    gamePoints += 5;
                    System.out.println("Your answer is correct");
                    System.out.println("Total carrot : " + carrot);
                    System.out.println("Total points : " + gamePoints);
                } else {
                    System.out.println("Your answer is not correct");
                    System.out.println("Total carrot : " + carrot);
                    System.out.println("Total points : " + gamePoints);
                }

            }

        }
    }
   
    public static void showPlayer(int area_size, int x_axis_player, int y_axis_player) {
        for (int a = 1; a <= area_size; a++) {
            for (int b = a; b < area_size; b++) {
                System.out.print(" ");
            }
            for (int c = 0; c < 2 * a - 1; c++) {
                if (a == x_axis_player && c + 1 == y_axis_player) {
                    System.out.print("P1");
                } 
                else{System.out.print("*");}
            }
            System.out.println();
        }
    }

    public static String isThereSamePlace(int x_axis_rabbit1, int y_axis_rabbit1, int x_axis_rabbit2, int y_axis_rabbit2, int x_axis_rabbit3, int y_axis_rabbit3, int x_axis_mouse1, int y_axis_mouse1,
            int x_axis_mouse2, int y_axis_mouse2, int x_axis_heaven, int y_axis_heaven, int x_axis_hell, int y_axis_hell, int x_axis_player, int y_axis_player) {
        if (x_axis_rabbit1 == x_axis_rabbit2 || x_axis_rabbit1 == x_axis_rabbit3) {
            if (y_axis_rabbit1 == y_axis_rabbit2 ||y_axis_rabbit1 == y_axis_rabbit3) {
                return "x_axis_rabbit1";
            }
        }
        if (x_axis_rabbit2 == x_axis_rabbit3) {
            if (y_axis_rabbit2 == y_axis_rabbit3) {
                return "x_axis_rabbit2";
            }
        }
        if (x_axis_mouse1 == x_axis_mouse2) {
            if (y_axis_mouse1 == y_axis_mouse2) {
                return "x_axis_mouse1";
            }
        }
        if (x_axis_heaven == x_axis_hell) {
            if (y_axis_heaven == y_axis_hell) {
                return "heavenx";
            }
        }
        return "null";
    }
    public static boolean isThereACarrot(int x_axis_player, int y_axis_player) {
        if (x_axis_player % 2 == 0 && y_axis_player % 2 == 0) {
            return true;
        }
        return false;
    }

    public static boolean exitToHeaven(int x_axis_heaven, int y_axis_heaven, int x_axis_player, int y_axis_player) {
        if (x_axis_heaven == x_axis_player && y_axis_heaven == y_axis_player) {
            return true;
        }
        else{return false;}
    }

    public static boolean exitToHell(int x_axis_hell, int y_axis_hell, int x_axis_player, int y_axis_player) {
        if(x_axis_hell == x_axis_player && y_axis_hell == y_axis_player) {
            return true;
        }
        else{return false;}    
    }

    public static boolean isThereARabbit(int x_axis_rabbit1, int y_axis_rabbit1, int x_axis_rabbit2, int y_axis_rabbit2, int x_axis_rabbit3, int y_axis_rabbit3, int x_axis_player, int y_axis_player, int carrot) {
        if ((x_axis_rabbit1 == x_axis_player && y_axis_rabbit1 == y_axis_player) || (x_axis_rabbit2 == x_axis_player && y_axis_rabbit2 == y_axis_player) || (x_axis_rabbit3 == x_axis_player && y_axis_rabbit3 == y_axis_player)) {
            return true;
        }
        else{return false;}
    }

    public static boolean isThereARat(int x_axis_player, int y_axis_player, int x_axis_mouse1, int y_axis_mouse1, int x_axis_mouse2, int y_axis_mouse2, int carrot) {
        if ((x_axis_player == x_axis_mouse1 && y_axis_player == y_axis_mouse1) || (x_axis_player == x_axis_mouse2 && y_axis_player == y_axis_mouse2)) {
            return true;
        }
        else{return false;}
    }
    
    public static boolean canMove(int x_axis_player,int y_axis_player,int selectmove,int area_size){
    switch (selectmove) {
            case 8:  // Up
            return x_axis_player > 0;
        case 2:  // Down
            return x_axis_player < area_size - 1 && y_axis_player <= area_size - 1 - x_axis_player;
        case 6:  // Right
            return y_axis_player < area_size - 1 && y_axis_player < x_axis_player;
        case 4:  // Left
            return y_axis_player > 0 && y_axis_player <= x_axis_player;
        default:
            return false;
    }
    }
    public static boolean GenerationAQuestion(int gamePoints) {
        Scanner scn = new Scanner(System.in);
        int question_number = (int) (Math.random() * 4 );
        switch (question_number) {
            case 0:
                int sum1 = (int) (Math.random() * 4);
                int sum2 = (int) (Math.random() * 4);
                System.out.print("What is " + sum1 + " + " + sum2 + " ? :");
                int answer1 = scn.nextInt();
                if (answer1 == sum1 + sum2) {
                    gamePoints += 5;
                    System.out.println("Correct +5 points!!");
                    return true;
                } else {
                    System.out.println("False :(");
                    return false;
                }

            case 1:
                int decal1 = (int) (Math.random() * 4);
                int decal2 = (int) (Math.random() * 4);
                System.out.print("What is " + decal1 + " - " + decal2 + " ? :");
                int answer2 = scn.nextInt();
                if (answer2 == decal1 - decal2) {
                    gamePoints += 5;
                    System.out.println("Correct  +5 points!!");
                    return true;
                } else {
                    System.out.println("False :(");
                    return false;
                }

            case 2:
                int multiply1 = (int) (Math.random() * 4);
                int multiply2 = (int) (Math.random() * 4);
                System.out.print("What is " + multiply1 + " * " + multiply2 + " ? :");
                int answer3 = scn.nextInt();
                if (answer3 == multiply1 * multiply2) {
                    gamePoints += 5;
                    System.out.println("Correct +5 points!!");
                    return true;
                } else {
                    System.out.println("False :(");
                    return false;
                }

            case 3:
                int division1 = (int) (Math.random() * 4);
                int division2 = (int) (Math.random() * 4);
                System.out.print("What is " + division1 + " / " + division2 + " ? :");
                double answer4 = scn.nextInt();
                if (answer4 == division1 / division2) {       
                    gamePoints += 5;
                    System.out.println("Correct +5 points!!");
                    return true;
                } else {
                    System.out.println("False :(");
                    return false;
                }

            default:
                return false;

        }

    }

}

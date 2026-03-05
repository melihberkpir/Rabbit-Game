/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author melih
 */
import java.util.Scanner;

public class RabbitGamePart2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Rabbit Game!!");
        System.out.println("GAME RULES:");
        System.out.println("1: You have to get correct answer to get a carrot");
        System.out.println("2: If you get to the place where the mouse is, you are going to lose all the carrots.");
        System.out.println("3: You can move around the playing field ");
        System.out.println("4: If one player reached to Hell or Heaven the game will over");
        System.out.println("5: Game is for two player and players will move in rows");
        System.out.println("Please enter the Size :");
        int area_size = input.nextInt();
        int count = 0;
        /*[0]--> players points
        [1]--> carrot number
        [2]-->number of feeding rabits
        [3]-->number of visiting rats
        */
        int[] player1 = new int[4];
        int[] player2 = new int[4];

        int x_axis_player1 = (int) (Math.random() * (area_size) + 1);
        int y_axis_player1 = (int) (Math.random() * ((x_axis_player1 * 2) - 1) + 1);
        
        int x_axis_player2=(int) (Math.random() * (area_size) + 1);
        int y_axis_player2=(int) (Math.random() * ((x_axis_player1 * 2) - 1) + 1);
        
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

        if (!isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player1,
                y_axis_player1,x_axis_player2,y_axis_player2).equals("null")) {
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player1,
                y_axis_player1,x_axis_player2,y_axis_player2).equals("x_axis_rabbit1")) {
                x_axis_rabbit1 = (int) (Math.random() * area_size + 1);
                y_axis_rabbit1 = (int) (Math.random() * (x_axis_rabbit1 * 2) - 1) + 1;
            }
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player1,
                y_axis_player1,x_axis_player2,y_axis_player2).equals("x_axis_rabbit2")) {
                x_axis_rabbit2 = (int) (Math.random() * area_size + 1);
                y_axis_rabbit2 = (int) (Math.random() * (x_axis_rabbit2 * 2) - 1) + 1;
            }
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player1,
                y_axis_player1,x_axis_player2,y_axis_player2).equals("x_axis_mouse1")) {
                x_axis_mouse1 = (int) (Math.random() * area_size + 1);
                y_axis_mouse1 = ((int) (Math.random() * (x_axis_mouse1 * 2) - 1) + 1);
            }
            if (isThereSamePlace(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, x_axis_heaven, y_axis_heaven, x_axis_hell, y_axis_hell, x_axis_player1,
                y_axis_player1,x_axis_player2,y_axis_player2).equals("heavenx")) {
                x_axis_heaven = (int) (Math.random() * area_size + 1);
                y_axis_heaven = (int) (Math.random() * (x_axis_heaven * 2) - 1 + 1);
            }
        }

        boolean continue_game = true;
        while (continue_game) {
            if(count%2==0){
            count++;
            showPlayer(area_size, x_axis_player1, y_axis_player1,x_axis_player2,y_axis_player2);
            System.out.println("Player 1 Enter your move (8: up, 2: down, 6: right, 4: left): ");
            int selectmove = input.nextInt();
            if (canMove(x_axis_player1,y_axis_player1,selectmove,area_size)==true) {
                switch (selectmove) {
                case 8: // up
                    x_axis_player1--;
                    break;
                case 2: // down
                    x_axis_player1++;
                    break;
                case 6: // right
                    y_axis_player1++;
                    break;
                case 4: // left
                    y_axis_player1--;
                    break;
                default:
                    System.out.println("Invalid move. Try again.");

            }
            }
            else{System.out.println("You can't go to this direction from where you are");}
            
            if (exitToHeaven(x_axis_heaven, y_axis_heaven, x_axis_player1, y_axis_player1) == true) {
                System.out.println("You reached to Heaven Exit!!! ");
                System.out.println("Total carrot of Player1 : " + player1[1]);
                System.out.println("Total points of Player1: " + player1[0]);
                System.out.println("Total carrot of Player2: " + player2[1]);
                System.out.println("Total points of Player2: " + player2[0]);
                showPlayer(area_size, x_axis_player1, y_axis_player1,x_axis_player2,y_axis_player2);
                findWinner(player1,player2);
                findCarrotCollector(player1,player2);
                findRabbitFeeder(player1,player2);
                findRatVisitor(player1,player2);
                continue_game = false;
                break;
            }
            if (exitToHell(x_axis_hell, y_axis_hell, x_axis_player1, y_axis_player1) == true) {
                player1[0]=0;
                player1[1]=0;
                System.out.println("You reached to Hell Exit!!! :((  You are lose ");
                System.out.println("Total carrot of Player1 : " + player1[1]);
                System.out.println("Total points of Player1: " + player1[0]);
                System.out.println("Total carrot of Player2: " + player2[1]);
                System.out.println("Total points of Player2: " + player2[0]);
                showPlayer(area_size, x_axis_player1, y_axis_player1,x_axis_player2,y_axis_player2);
                findWinner(player1,player2);
                findCarrotCollector(player1,player2);
                findRabbitFeeder(player1,player2);
                findRatVisitor(player1,player2);
                continue_game = false;
                break;
            }
            if (isThereARat(x_axis_player1, y_axis_player1, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, player1[1]) == true) {
                if (player1[1] > 0) {
                    int rat_eaten_carrot = (int) (Math.random() * (player1[1] + 1));
                    player1[1] -= rat_eaten_carrot;
                    player1[3]++;
                    System.out.println("You met the rat. Amount of carrot eaten: "+ rat_eaten_carrot + "Total points: "+player1[0] + "Remaining carrot: "+ player1[1]);
                } 
            }
            if (isThereARabbit(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_player1, y_axis_player1, player1[1]) == true) {
                    int rabbit_eaten_carrot = (int) (Math.random() * (player1[1] + 1));
                    if (rabbit_eaten_carrot>player1[1]) {
                        player1[1] -= rabbit_eaten_carrot;
                        player1[0]+=5;
                        player1[2]++;
                        System.out.println("You met the rabbit and rabbit eat some of your carrots and you got 5 point");
                        System.out.println("Amount of carrot eaten: " + rabbit_eaten_carrot + "Total points: "+player1[0] + "Remaining carrot: "+ player1[1]); 
                    }
                    else{
                        System.out.println("You met the rabbit but your carrots not enough to feed the rabbit you lost 5 point");
                        player1[0]-=5;
                    }                  
                }
            if (isThereACarrot(x_axis_player1, y_axis_player1) == true) {
                if (GenerationAQuestion() == true) {
                    player1[1]++;
                    player1[0] += 5;
                    System.out.println("Your answer is correct");
                    System.out.println("Total carrot : " + player1[1]);
                    System.out.println("Total points : " + player1[0]);
                } else {
                    System.out.println("Your answer is not correct");
                    System.out.println("Total carrot : " + player1[1]);
                    System.out.println("Total points : " + player1[0]);
                }

            }
            }
            
            
            
            else{
                count++;
            showPlayer(area_size, x_axis_player1, y_axis_player1,x_axis_player2,y_axis_player2);
            System.out.println("Player 2 Enter your move (8: up, 2: down, 6: right, 4: left): ");
            int selectmove = input.nextInt();
            if (canMove(x_axis_player2,y_axis_player2,selectmove,area_size)==true) {
                switch (selectmove) {
                case 8: // up
                    x_axis_player2--;
                    break;
                case 2: // down
                    x_axis_player2++;
                    break;
                case 6: // right
                    y_axis_player2++;
                    break;
                case 4: // left
                    y_axis_player2--;
                    break;
                default:
                    System.out.println("Invalid move. Try again.");

            }
            }
            else{System.out.println("You can't go to this direction from where you are");}
            
            if (exitToHeaven(x_axis_heaven, y_axis_heaven, x_axis_player2, y_axis_player2) == true) {
                System.out.println("You reached to Heaven Exit!!! ");
                System.out.println("Total carrot of Player1 : " + player1[1]);
                System.out.println("Total points of Player1: " + player1[0]);
                System.out.println("Total carrot of Player2: " + player2[1]);
                System.out.println("Total points of Player2: " + player2[0]);
                showPlayer(area_size, x_axis_player1, y_axis_player1,x_axis_player2,y_axis_player2);
                findWinner(player1,player2);
                findCarrotCollector(player1,player2);
                findRabbitFeeder(player1,player2);
                findRatVisitor(player1,player2);
                continue_game = false;
                break;
            }
            if (exitToHell(x_axis_hell, y_axis_hell, x_axis_player1, y_axis_player1) == true) {
                player2[0]=0;
                player2[1]=0;
                System.out.println("You reached to Hell Exit!!! :((  You are lose ");
                System.out.println("Total carrot of Player1 : " + player1[1]);
                System.out.println("Total points of Player1: " + player1[0]);
                System.out.println("Total carrot of Player2: " + player2[1]);
                System.out.println("Total points of Player2: " + player2[0]);
                showPlayer(area_size, x_axis_player1, y_axis_player1,x_axis_player2,y_axis_player2);
                findWinner(player1,player2);
                findCarrotCollector(player1,player2);
                findRabbitFeeder(player1,player2);
                findRatVisitor(player1,player2);
                continue_game = false;
                break;
            }
            if (isThereARat(x_axis_player2, y_axis_player2, x_axis_mouse1, y_axis_mouse1, x_axis_mouse2, y_axis_mouse2, player2[1]) == true) {
                if (player2[1] > 0) {
                    int rat_eaten_carrot = (int) (Math.random() * (player2[1] + 1));
                    player2[1] -= rat_eaten_carrot;
                    player2[3]++;
                    System.out.println("You met the rat. Amount of carrot eaten: "+ rat_eaten_carrot + "Total points: "+player2[0] + "Remaining carrot: "+ player2[1]);
                } 
            }
            if (isThereARabbit(x_axis_rabbit1, y_axis_rabbit1, x_axis_rabbit2, y_axis_rabbit2, x_axis_rabbit3, y_axis_rabbit3, x_axis_player2, y_axis_player2, player2[1]) == true) {
                    int rabbit_eaten_carrot = (int) (Math.random() * (player2[1] + 1));
                    if (rabbit_eaten_carrot>player2[1]) {
                        player2[1] -= rabbit_eaten_carrot;
                        player2[0]+=5;
                        player2[2]++;
                        System.out.println("You met the rabbit and rabbit eat some of your carrots and you got 5 point");
                        System.out.println("Amount of carrot eaten: " + rabbit_eaten_carrot + "Total points: "+player2[0] + "Remaining carrot: "+ player2[1]); 
                    }
                    else{
                        System.out.println("You met the rabbit but your carrots not enough to feed the rabbit you lost 5 point");
                        player2[0]-=5;
                    }                  
                }
            if (isThereACarrot(x_axis_player2, y_axis_player2) == true) {
                if (GenerationAQuestion() == true) {
                    player2[1]++;
                    player2[0] += 5;
                    System.out.println("Your answer is correct");
                    System.out.println("Total carrot : " + player2[1]);
                    System.out.println("Total points : " + player2[0]);
                } else {
                    System.out.println("Your answer is not correct");
                    System.out.println("Total carrot : " + player2[1]);
                    System.out.println("Total points : " + player2[0]);
                }

            }
            }
            

        }
    }
   
    public static void showPlayer(int area_size, int x_axis_player1, int y_axis_player1,int x_axis_player2,int y_axis_player2) {
        for (int a = 1; a <= area_size; a++) {
            for (int b = a; b < area_size; b++) {
                System.out.print(" ");
            }
            for (int c = 0; c < 2 * a - 1; c++) {
                if (a == x_axis_player1 && c + 1 == y_axis_player1) {
                    System.out.print("P1");
                }
                else if(a == x_axis_player2 && c + 1 == y_axis_player2){
                    System.out.print("P2");
                }
                else {System.out.print("*");}
            }
            System.out.println();
        }
    }
     
    public static String isThereSamePlace(int x_axis_rabbit1, int y_axis_rabbit1, int x_axis_rabbit2, int y_axis_rabbit2, int x_axis_rabbit3, int y_axis_rabbit3, int x_axis_mouse1, int y_axis_mouse1,
            int x_axis_mouse2, int y_axis_mouse2, int x_axis_heaven, int y_axis_heaven, int x_axis_hell, int y_axis_hell, int x_axis_player1, int y_axis_player1,int x_axis_player2,int y_axis_player2) {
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
                return "x_axis_heaven";
            }
        }
        return "null";
    }
    public static boolean isThereACarrot(int x_axis_player1, int y_axis_player1) {
        if (x_axis_player1 % 2 == 0 && y_axis_player1 % 2 == 0) {
            return true;
        }
        return false;
    }

    public static boolean exitToHeaven(int x_axis_heaven, int y_axis_heaven, int x_axis_player1, int y_axis_player1) {
        if (x_axis_heaven == x_axis_player1 && y_axis_heaven == y_axis_player1) {
            return true;
        }
        else{return false;}
    }

    public static boolean exitToHell(int x_axis_hell, int y_axis_hell, int x_axis_player1, int y_axis_player1) {
        if(x_axis_hell == x_axis_player1 && y_axis_hell == y_axis_player1) {
            return true;
        }
        else{return false;}    
    }

    public static boolean isThereARabbit(int x_axis_rabbit1, int y_axis_rabbit1, int x_axis_rabbit2, int y_axis_rabbit2, int x_axis_rabbit3, int y_axis_rabbit3, int x_axis_player1, int y_axis_player1, int carrot) {
        if ((x_axis_rabbit1 == x_axis_player1 && y_axis_rabbit1 == y_axis_player1) || (x_axis_rabbit2 == x_axis_player1 && y_axis_rabbit2 == y_axis_player1) || (x_axis_rabbit3 == x_axis_player1 && y_axis_rabbit3 == y_axis_player1)) {
            return true;
        }
        else{return false;}
    }

    public static boolean isThereARat(int x_axis_player1, int y_axis_player1, int x_axis_mouse1, int y_axis_mouse1, int x_axis_mouse2, int y_axis_mouse2, int carrot) {
        if ((x_axis_player1 == x_axis_mouse1 && y_axis_player1 == y_axis_mouse1) || (x_axis_player1 == x_axis_mouse2 && y_axis_player1 == y_axis_mouse2)) {
            return true;
        }
        else{return false;}
    }
    
    public static boolean canMove(int x_axis_player1,int y_axis_player1,int selectmove,int area_size){
    switch (selectmove) {
            case 8:  // Up
            return x_axis_player1 > 0;
        case 2:  // Down
            return x_axis_player1 < area_size - 1 && y_axis_player1 <= area_size - 1 - x_axis_player1;
        case 6:  // Right
            return y_axis_player1 < area_size - 1 && y_axis_player1 < x_axis_player1;
        case 4:  // Left
            return y_axis_player1 > 0 && y_axis_player1 <= x_axis_player1;
        default:
            return false;
    }
    }
    public static boolean GenerationAQuestion() {
        Scanner scn = new Scanner(System.in);
        int question_number = (int) (Math.random() * 4 );
        switch (question_number) {
            case 0:
                int sum1 = (int) (Math.random() * 4);
                int sum2 = (int) (Math.random() * 4);
                System.out.print("What is " + sum1 + " + " + sum2 + " ? :");
                int answer1 = scn.nextInt();
                if (answer1 == sum1 + sum2) {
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
    public static void findWinner(int[] player1,int[] player2){
            if (player1[0]>player2[0]) {
                System.out.println("Winner is Player1");
            }
            else if(player1[0]==player2[0]){
                System.out.println("The game has not a winner the points are equal");
            }
            else{System.out.println("Winner is Player2");}
    }
    public static void findCarrotCollector(int[] player1,int[] player2){
            if (player1[1]>player2[1]) {
                System.out.println("Player1 collected most carrots");
            }
            else if(player1[1]==player2[1]){
                System.out.println("Player1 and Player2 collected same number of carrot");
            }
            else{System.out.println("Player2 collected most carrots");}
    }
    public static void findRabbitFeeder(int[] player1,int[] player2){
            if (player1[2]>player2[2]) {
                System.out.println("Player1 feed most rabbits");
            }
            else if(player1[2]==player2[2]){
                System.out.println("Player1 and Player2 feed same number of rabbit");
            }
            else{System.out.println("Player 2 feed most rabbits");}
    }
    public static void findRatVisitor(int[] player1,int[] player2){
            if (player1[3]>player2[3]) {
                System.out.println("Player1 visited most rats");
            }
            else if(player1[3]==player2[3]){
                System.out.println("Player1 and Player2 visited same number of rat");
            }
            else{System.out.println("Player2 visited most rats");}
    }

}


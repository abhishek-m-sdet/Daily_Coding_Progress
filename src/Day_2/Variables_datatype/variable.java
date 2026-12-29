package Day_2.Variables_datatype;

/*
 * public class variable { public static void main(String[] args) { int balance;
 * // declaration balance = 500; // initialization
 * System.out.println("Opening balance       : Rs " + balance); balance = 350;
 * // re-assignment System.out.println("After paying chai shop: Rs " + balance);
 * int cashback = 20; // declare + initialize balance = balance + cashback; //
 * read, add, store System.out.println("After cashback        : Rs " + balance);
 * } }
 * 
 * Opening balance : Rs 500 After paying chai shop: Rs 350 After cashback : Rs
 * 370
 */


/*
 * public class variable{ public static void main(String[] args) { final int
 * TARGET = 30; int runs = 14, ballsLeft = 6; // two variables in one line int
 * lastBall; // declared, value comes later
 * System.out.println("Last over. Score " + runs + ", target " + TARGET);
 * 
 * lastBall = 4; runs = runs + lastBall; ballsLeft = ballsLeft - 1;
 * System.out.println("Ball: " + lastBall + " -> score " + runs + ", need " +
 * (TARGET - runs));
 * 
 * lastBall = 6; runs = runs + lastBall; ballsLeft = ballsLeft - 1;
 * System.out.println("Ball: " + lastBall + " -> score " + runs + ", need " +
 * (TARGET - runs));
 * 
 * lastBall = 1; runs = runs + lastBall; ballsLeft = ballsLeft - 1;
 * System.out.println("Ball: " + lastBall + " -> score " + runs + ", need " +
 * (TARGET - runs));
 * 
 * lastBall = 6; runs = runs + lastBall; ballsLeft = ballsLeft - 1;
 * System.out.println("Ball: " + lastBall + " -> score " + runs + ", need " +
 * (TARGET - runs));
 * 
 * boolean won = runs >= TARGET; System.out.println("Won: " + won +
 * ", balls to spare: " + ballsLeft); } }
 * 
 * 
 * Last over. Score 14, target 30 Ball: 4 -> score 18, need 12 Ball: 6 -> score
 * 24, need 6 Ball: 1 -> score 25, need 5 Ball: 6 -> score 31, need -1 Won:
 * true, balls to spare: 2
 */
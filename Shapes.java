public class Shapes {
    public static void main(String[] args) {
        // Task 1: Draw a regular shape
         int turnNum = 0;
         Turtle t1 = new Turtle();
         for (int i = 0; i < 4; i++) {
         t1.forward(100);
         t1.right(90);
         turnNum++;
         }
         
        // Task 2: Draw a regular shape many times
         for (int r = 0; r < 10; r++) {
            for (int n = 0; n < 4; n++) {
         t1.forward(100);
         t1.right(90);
         turnNum++;
         }
         t1.right(36);
         turnNum++;
         }

        // Task 3: How many times does Turtle turn!
         System.out.print("# of turns: " + turnNum);

        // Extension 1:


        // Extension 2:
   
    }
}

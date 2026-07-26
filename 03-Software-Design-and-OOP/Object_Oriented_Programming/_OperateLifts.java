/*
 * 
 * This program receives instructions on two
 * lifts and move them from one level to another.
 * 
 */

import java.util.*;

class OperateLifts {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many instructions? ");
        int numInstructions = scanner.nextInt();
        System.out.println("Enter " + numInstructions + " instructions:");

        Lift lift1 = new Lift();
        Lift lift2 = new Lift();

        ArrayList<int[]> lift1Instructions = new ArrayList<>();
        ArrayList<int[]> lift2Instructions = new ArrayList<>();

        for (int i = 0; i < numInstructions; i++) {
            int liftNumber = scanner.nextInt();
            int fromLevel = scanner.nextInt();
            int toLevel = scanner.nextInt();

            if (liftNumber == 1) {
                lift1Instructions.add(new int[] { fromLevel, toLevel });
            } else if (liftNumber == 2) {
                lift2Instructions.add(new int[] { fromLevel, toLevel });
            }
        }

        for (int[] instruction : lift1Instructions) {
            lift1.move(instruction[0], instruction[1]);
        }
        System.out.println("lift 1 took " + lift1.getTime() + " seconds and ended at level " + lift1.getLevel());
        
        for (int[] instruction : lift2Instructions) {
            lift2.move(instruction[0], instruction[1]);
        }
        System.out.println("lift 2 took " + lift2.getTime() + " seconds and ended at level " + lift2.getLevel());

        scanner.close();
    }
}

package com.naveen.oop.basics;

/**
 * <b>Loops and recursion.</b>
 *
 * <p>Every loop needs a condition that eventually becomes false (or a {@code break}),
 * and every recursive method needs a <i>base case</i>; otherwise the loop runs forever
 * and the recursion ends with a {@link StackOverflowError}.
 */
public class Loops {

    /** Recursion with a base case: prints the message {@code count} times. */
    static void printMessage(int count) {
        if (count == 0) {
            return; // base case stops the recursion
        }
        System.out.println("recursion, remaining " + count);
        printMessage(count - 1);
    }

    public static void main(String[] args) {
        printMessage(3);

        // while loop: post-decrement in the condition, prints 2, 1, 0
        int i = 3;
        while (i-- > 0) {
            System.out.println("while " + i);
        }

        // do-while: the body runs at least once
        int j = 3;
        do {
            System.out.println("do-while " + j);
            j--;
        } while (j > 0);

        // for(;;) has no condition, so it needs an explicit break
        int k = 1;
        for (;;) {
            System.out.println("for(;;) " + k);
            if (k == 3) {
                break;
            }
            k++;
        }

        // What happens WITHOUT a base case: the call stack overflows.
        try {
            recurseForever(0);
        } catch (StackOverflowError e) {
            System.out.println("recursion without a base case -> StackOverflowError");
        }
    }

    private static int recurseForever(int depth) {
        return recurseForever(depth + 1);
    }
}

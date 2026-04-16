import java.util.Scanner;

public class NotationConverter {

    
    static final char[] OPERATORS = {'+', '-', '*', '/'};

   
    static double evaluate(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) throw new ArithmeticException("Division by zero!");
                return a / b;
            default:  throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }
\
    static String toInfix(double a, double b, char op) {
        return a + " " + op + " " + b;
    }


    static String toPrefix(double a, double b, char op) {
        return op + " " + a + " " + b;
    }

    static String toPostfix(double a, double b, char op) {
        return a + " " + b + " " + op;
    }

    static void displayAll(double a, double b, char op) {
        double result = evaluate(a, b, op);
        System.out.println("\n========================================");
        System.out.printf("  Infix   : %s = %.4f%n", toInfix(a, b, op),   result);
        System.out.printf("  Prefix  : %s = %.4f%n", toPrefix(a, b, op),  result);
        System.out.printf("  Postfix : %s = %.4f%n", toPostfix(a, b, op), result);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================");
        System.out.println("   Infix / Prefix / Postfix Converter");
        System.out.println("============================================");

        boolean keepRunning = true;

        while (keepRunning) {
            // --- Input: a and b ---
            System.out.print("\nEnter value a: ");
            while (!scanner.hasNextDouble()) {
                System.out.print("  Invalid. Enter a number for a: ");
                scanner.next();
            }
            double a = scanner.nextDouble();

            System.out.print("Enter value b: ");
            while (!scanner.hasNextDouble()) {
                System.out.print("  Invalid. Enter a number for b: ");
                scanner.next();
            }
            double b = scanner.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            char op = ' ';
            boolean validOp = false;
            while (!validOp) {
                String opStr = scanner.next().trim();
                if (opStr.length() == 1) {
                    char candidate = opStr.charAt(0);
                    for (char c : OPERATORS) {
                        if (c == candidate) { op = candidate; validOp = true; break; }
                    }
                }
                if (!validOp) System.out.print("  Invalid operator. Enter one of (+, -, *, /): ");
            }

            System.out.println("\nChoose output mode:");
            System.out.println("  1 - Infix");
            System.out.println("  2 - Prefix");
            System.out.println("  3 - Postfix");
            System.out.println("  4 - Show ALL three");
            System.out.print("Your choice: ");

            int mode = 0;
            while (mode < 1 || mode > 4) {
                if (scanner.hasNextInt()) {
                    mode = scanner.nextInt();
                    if (mode < 1 || mode > 4) System.out.print("  Enter 1-4: ");
                } else {
                    scanner.next();
                    System.out.print("  Enter 1-4: ");
                }
            }

            try {
                double result = evaluate(a, b, op);
                System.out.println();
                switch (mode) {
                    case 1:
                        System.out.printf("  Infix   : %s = %.4f%n", toInfix(a, b, op), result);
                        break;
                    case 2:
                        System.out.printf("  Prefix  : %s = %.4f%n", toPrefix(a, b, op), result);
                        break;
                    case 3:
                        System.out.printf("  Postfix : %s = %.4f%n", toPostfix(a, b, op), result);
                        break;
                    case 4:
                        displayAll(a, b, op);
                        break;
                }
            } catch (ArithmeticException e) {
                System.out.println("  Error: " + e.getMessage());
            }

            // --- Continue? ---
            System.out.print("\nConvert another expression? (y/n): ");
            String again = scanner.next().trim().toLowerCase();
            keepRunning = again.equals("y") || again.equals("yes");
        }

        System.out.println("\nGoodbye!");
        scanner.close();
    }
}

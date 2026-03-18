public class uc4 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello Guest");
        } else {
            System.out.print("Hello ");

            for (int i = 0; i < args.length; i++) {
                System.out.print(args[i]);

                // Add comma between names, and 'and' before last name
                if (i < args.length - 2) {
                    System.out.print(", ");
                } else if (i == args.length - 2) {
                    System.out.print(" and ");
                }
            }

            System.out.println();
        }
    }
}
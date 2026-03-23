public class uc5 {
    public static void main(String[] args) {

        // Check if arguments are provided
        if (args.length > 0) {
            System.out.print("Hello, ");

            int count = 0;

            // Enhanced for loop
            for (String name : args) {
                System.out.print(name);
                count++;

                // Add comma if not the last element
                if (count < args.length) {
                    System.out.print(", ");
                }
            }

            System.out.println("!");
        } else {
            // Default message
            System.out.println("Hello, World!");
        }
    }
}
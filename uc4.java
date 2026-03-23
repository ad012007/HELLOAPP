public class uc4 {
    public static void main(String[] args) {

        // Check if any arguments are provided
        if (args.length > 0) {
            System.out.print("Hello, ");
            
            // Loop through all arguments
            for (int i = 0; i < args.length; i++) {
                System.out.print(args[i]);
                
                // Add comma between names (except last)
                if (i < args.length - 1) {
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
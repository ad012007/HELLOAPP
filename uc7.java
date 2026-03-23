public class uc7 {
    public static void main(String[] args) {

        // Check if arguments are provided
        if (args.length > 0) {
            String result = "Hello, ";

            // Build the string using normal String concatenation
            for (int i = 0; i < args.length; i++) {
                result = result + args[i];

                // Add comma and space if not the last element
                if (i < args.length - 1) {
                    result = result + ", ";
                }
            }

            result = result + "!";
            System.out.println(result);
        } else {
            // Default message
            System.out.println("Hello, World!");
        }
    }
}
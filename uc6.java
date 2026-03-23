public class uc6 {
    public static void main(String[] args) {

        // Check if arguments are provided
        if (args.length > 0) {
            String result = "Hello, ";

            // Append all names with a comma and space
            for (String name : args) {
                result += name + ", ";
            }

            // Remove the trailing ", " using substring
            result = result.substring(0, result.length() - 2);

            // Add exclamation mark
            result += "!";

            System.out.println(result);
        } else {
            // Default message
            System.out.println("Hello, World!");
        }
    }
}
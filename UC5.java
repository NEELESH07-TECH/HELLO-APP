public class HelloApp {
    public static void main(String[] args) {

        StringBuilder message = new StringBuilder("Hello, ");

        // Check if no arguments are provided
        if (args.length == 0) {
            message.append("World!");
        } else {
            // Enhanced for loop to iterate through names
            int count = 0;
            for (String name : args) {
                message.append(name);
                count++;

                // Add comma and space except after last name
                if (count < args.length) {
                    message.append(", ");
                }
            }
            message.append("!");
        }

        // Print final message
        System.out.println(message.toString());
    }
}
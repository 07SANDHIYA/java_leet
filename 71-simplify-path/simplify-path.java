
import java.util.*;

class Solution {
    public String simplifyPath(String path) {

        Stack<String> stack = new Stack<>();

        // Split the path using slash
        String[] parts = path.split("/");

        for (String part : parts) {

            // Ignore empty strings and current directory
            if (part.equals("") || part.equals(".")) {
                continue;
            }

            // Move to the parent directory
            else if (part.equals("..")) {

                // Remove the last directory if available
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // Store valid directory names
            else {
                stack.push(part);
            }
        }

        // Construct the simplified path
        StringBuilder result = new StringBuilder();

        for (String folder : stack) {
            result.append("/");
            result.append(folder);
        }

        // If stack is empty, return root
        if (result.length() == 0) {
            return "/";
        }

        return result.toString();
    }
}

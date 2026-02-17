import java.io.*;
import java.util.*;

public class StringTasks {

    public static String generateUsername(String name) {
        String username = name.toLowerCase().replaceAll("[^a-z]", "")
                .replaceAll("[aeiou]", "");
        return username.length() > 8 ? username.substring(0, 8) : username;
    }

    public static boolean isValidURL(String url) {
        return url.startsWith("http://") || url.startsWith("https://");
    }

    public static String csvToFormatted(String csv) {
        String[] parts = csv.split(",");
        return "ID:" + parts[0] + " Name:" + parts[1] + " Salary:" + parts[2];
    }

    public static String removeHTMLTags(String html) {
        return html.replaceAll("<[^>]*>", "");
    }

    public static List<String> findRepeatedWords(String text) {
        String[] words = text.toLowerCase().split("\\W+");
        Map<String, Integer> count = new HashMap<>();
        List<String> repeated = new ArrayList<>();
        for (String word : words) {
            count.put(word, count.getOrDefault(word, 0) + 1);
            if (count.get(word) == 2)
                repeated.add(word);
        }
        return repeated;
    }

    public static String verifyOTP(String userInput, String otp) {
        return userInput.equals(otp) ? "Verified" : "Incorrect OTP";
    }

    public static String generateInvoice(int id, String name, double amount) {
        StringBuilder sb = new StringBuilder();
        sb.append("----- INVOICE -----\n");
        sb.append("ID: ").append(id).append("\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Amount: $").append(amount).append("\n");
        sb.append("------------------");
        return sb.toString();
    }

    public static String getFileExtension(String filename) {
        return filename.substring(filename.lastIndexOf('.') + 1);
    }

    public static String toCamelCase(String sentence) {
        String[] words = sentence.split("\\s+");
        if (words.length == 0)
            return "";
        StringBuilder camel = new StringBuilder(words[0].toLowerCase());
        for (int i = 1; i < words.length; i++) {
            camel.append(words[i].substring(0, 1).toUpperCase())
                    .append(words[i].substring(1).toLowerCase());
        }
        return camel.toString();
    }

    public static int countErrors(String logs) {
        String[] lines = logs.split("\n");
        int count = 0;
        for (String line : lines) {
            if (line.contains("ERROR"))
                count++;
        }
        return count;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== 16th Feb String Tasks ===");
        System.out.println("1. Generate username");
        System.out.println("2. Validate URL");
        System.out.println("3. CSV to formatted");
        System.out.println("4. Remove HTML tags");
        System.out.println("5. Find repeated words");
        System.out.println("6. OTP verification");
        System.out.println("7. Generate invoice");
        System.out.println("8. Extract file extension");
        System.out.println("9. Convert to camelCase");
        System.out.println("10. Log analyzer (count ERROR lines)");
        System.out.print("Choose task (1-10): ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter full name: ");
                String name = sc.nextLine();
                System.out.println("Username: " + generateUsername(name));
                break;
            case 2:
                System.out.print("Enter URL: ");
                String url = sc.nextLine();
                System.out.println(isValidURL(url) ? "Valid URL" : "Invalid URL");
                break;
            case 3:
                System.out.print("Enter CSV (ID,Name,Salary): ");
                String csv = sc.nextLine();
                System.out.println(csvToFormatted(csv));
                break;
            case 4:
                System.out.print("Enter HTML text: ");
                String html = sc.nextLine();
                System.out.println("Clean text: " + removeHTMLTags(html));
                break;
            case 5:
                System.out.print("Enter paragraph: ");
                String para = sc.nextLine();
                System.out.println("Repeated words: " + findRepeatedWords(para));
                break;
            case 6:
                System.out.print("Enter OTP to verify: ");
                String otpInput = sc.nextLine();
                System.out.print("Enter actual OTP: ");
                String otp = sc.nextLine();
                System.out.println(verifyOTP(otpInput, otp));
                break;
            case 7:
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String custName = sc.nextLine();
                System.out.print("Enter Amount: ");
                double amt = sc.nextDouble();
                System.out.println(generateInvoice(id, custName, amt));
                break;
            case 8:
                System.out.print("Enter filename: ");
                String file = sc.nextLine();
                System.out.println("File extension: " + getFileExtension(file));
                break;
            case 9:
                System.out.print("Enter sentence: ");
                String sentence = sc.nextLine();
                System.out.println("CamelCase: " + toCamelCase(sentence));
                break;
            case 10:
                System.out.println("Enter logs (end with empty line):");
                StringBuilder logs = new StringBuilder();
                String line;
                while (!(line = sc.nextLine()).isEmpty()) {
                    logs.append(line).append("\n");
                }
                System.out.println("ERROR count: " + countErrors(logs.toString()));
                break;
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}

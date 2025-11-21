import java.io.*;
import java.util.*;
class Constats {
    public static final String EMPLOYEE_FILE = "employees.txt";
    public static final String COMMA = ",";
    public static final String COMMA_SPACE = ", ";
    public static final String SPACE = " ";

    public static final String ARG_LOAD = "l";
    public static final String ARG_SHOW = "s";
    public static final String ARG_ADD = "+";
    public static final String ARG_SEARCH = "?";
    public static final String ARG_COUNT = "c";
    public static final String ARG_UPDATE = "u";
    public static final String ARG_DELETE = "d";

    public static final String MSG_NO_ARGS = "No arguments provided.";
    public static final String MSG_INVALID_ARGS = "Invalid arguments provided.";
    public static final String MSG_LOADING = "Loading data ...";
    public static final String MSG_DATA_LOADED = "Data Loaded.";
    public static final String MSG_DATA_UPDATED = "Data Updated.";
    public static final String MSG_DATA_DELETED = "Data Deleted.";
    public static final String MSG_EMPLOYEE_FOUND = "Employee found!";
    public static final String MSG_EMPLOYEE_NOT_FOUND = "Employee not found!";
    public static final String MSG_WORDS_FOUND = " word(s) found ";
}
public class EmployeeManager {

    private static String readFile() {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream("employees.txt")))) {
            return reader.readLine();
        } catch (Exception e) {
            return "";
        }
    }

    private static void writeFile(String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"))) {
            writer.write(content);
        } catch (Exception e) {
        }
    }

    private static void appendToFile(String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt", true))) {
            writer.write(content);
        } catch (Exception e) {
        }
    }

    private static String[] readEmployees() {
        String line = readFile();
        if (line == null || line.isEmpty()) return new String[0];
        return line.split(",");
    }

    private static void writeEmployees(String[] arr) {
        writeFile(String.join(",", arr));
    }

    private static void addEmployee(String name) {
        File file = new File(Constats.EMPLOYEE_FILE);
        if (file.length() > 0) appendToFile(Constats.COMMA_SPACE + name);
        else appendToFile(name);
    }

    public static void main(String[] args) {

        if (args.length == 0){
            System.out.println(Constats.MSG_NO_ARGS);
            return;
        }
        else if (args[0].equals("l")) {
            System.out.println(Constats.MSG_LOADING);
            try {
                String read = readFile();
                String splitted[] = read.split(",");
                for (String emp : splitted) {
                    System.out.println(emp);
                }
            }
            catch (Exception e) {
            }
            System.out.println(Constats.MSG_DATA_LOADED);
        } else if (args[0].equals("s")) {
            System.out.println(Constats.MSG_LOADING);
            try {
                String read = readFile();
                System.out.println(read);
                String splitted[] = read.split(",");
                Random rand = new Random();
                int idx = rand.nextInt(splitted.length);
                System.out.println(splitted[idx]);
                System.out.println(Constats.MSG_DATA_LOADED);
            } catch (Exception e) {
            }

        } else if (args[0].contains("+")) {
            System.out.println(Constats.MSG_LOADING);
            try {
                String name = args[0].substring(1);
                addEmployee(name);
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");

        } else if (args[0].contains("?")) {
            System.out.println("Loading data ...");
            try {
                String[] splitted = readEmployees();
                boolean found = false;
                for (int i = 0; i < splitted.length && !found; i++) {
                    if (splitted[i].equals(args[0].substring(1).trim())) {
                        System.out.println(Constats.MSG_EMPLOYEE_FOUND);
                        found = true;
                    }else {
                        found = false;
                    }
                }if (!found){
                    System.out.println(Constats.MSG_EMPLOYEE_NOT_FOUND);
                }
            } catch (Exception e) {
            }
            System.out.println(Constats.MSG_DATA_LOADED);

        } else if (args[0].contains("c")) {
            System.out.println(Constats.MSG_LOADING);
            try {
                String read = readFile();
                char[] chars = read.toCharArray();
                boolean inWord = false;
                int count = 0;
                for (char c : chars) {
                    if (c == ',') {
                        if (!inWord) {
                            count++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    }
                }count++;
                System.out.println(count + Constats.MSG_WORDS_FOUND);
            } catch (Exception e) {
            }
            System.out.println(Constats.MSG_DATA_LOADED);

        } else if (args[0].contains("u")) {
            System.out.println(Constats.MSG_LOADING);
            try {
                String[] splitted = readEmployees();
                String substring = args[0].substring(1);
                for (int i = 0; i < splitted.length; i++) {
                    if (splitted[i].equals(substring)) {
                        splitted[i] = Constats.MSG_DATA_UPDATED;
                    }
                }
                writeEmployees(splitted);
            } catch (Exception e) {
            }
            System.out.println(Constats.MSG_DATA_UPDATED);

        } else if (args[0].contains("d")) {
            System.out.println(Constats.MSG_LOADING);
            try {
                String[] splitted = readEmployees();
                String substring = args[0].substring(1);
                List<String> list = new ArrayList<>(Arrays.asList(splitted));
                list.remove(substring);
                writeEmployees(list.toArray(new String[0]));
            } catch (Exception e) {

            }
            System.out.println(Constats.MSG_DATA_DELETED);
        }else {
            System.out.println(Constats.MSG_INVALID_ARGS);
        }
    }
}

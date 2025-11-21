//File Name EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {
    public static void main(String[] args) {
        
        if (args.length == 0){
            System.out.println("No arguments provided.");
            return;
        }
        else if (args[0].equals("l")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                        new FileInputStream("employees.txt")));
                String read = reader.readLine();
                String splitted[] = read.split(",");
                for (String emp : splitted) {
                    System.out.println(emp);
                }
            }
            catch (Exception e) {

            }
            System.out.println("Data Loaded.");
        } else if (args[0].equals("s")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                        new FileInputStream("employees.txt")));
                    String read = reader.readLine();
                    System.out.println(read);
                    String splitted[] = read.split(",");
                    Random rand = new Random();
                    int idx = rand.nextInt(splitted.length);
                    System.out.println(splitted[idx]);
            } catch (Exception e) {

            }
                System.out.println("Data Loaded.");
        } else if (args[0].contains("+")) {
            System.out.println("Loading data ...");
            try {
                BufferedWriter fileWriter = new BufferedWriter(
                    new FileWriter("employees.txt", true));
                    String name = args[0].substring(1);
                fileWriter.write(", " + name);
                fileWriter.close();
            } catch (Exception e) {

            }
            System.out.println("Data Loaded.");
        } else if (args[0].contains("?")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                        new FileInputStream("employees.txt")));
                String read = reader.readLine();
                String splitted[] = read.split(",");
                boolean found = false;
                String substring = args[0].substring(1);
                for (int i = 0; i < splitted.length && !found; i++) {
                    if (splitted[i].equals(substring)) {
                        System.out.println("Employee found!");
                        found = true;
                    }
                }
            } catch (Exception e) {

            }
            System.out.println("Data Loaded.");
        } else if (args[0].contains("c")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                        new FileInputStream("employees.txt")));
                String read = reader.readLine();
                char[] chars = read.toCharArray();
                boolean inWord = false;
                int count = 0;
                for (char c : chars) {
                    if (c == ' ') {
                        if (!inWord) {
                            count++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    }
                }
                System.out.println(count + " word(s) found " + chars.length);
            } catch (Exception e) {

            }
            System.out.println("Data Loaded.");
        } else if (args[0].contains("u")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                        new FileInputStream("employees.txt")));
                String read = reader.readLine();
                String splitted[] = read.split(",");
                String substring = args[0].substring(1);
                for (int i = 0; i < splitted.length; i++) {
                    if (splitted[i].equals(substring)) {
                        splitted[i] = "Updated";
                    }
                }
                BufferedWriter fileWriter = new BufferedWriter(
                    new FileWriter("employees.txt"));
                fileWriter.write(String.join(",", splitted));
                fileWriter.close();
            } catch (Exception e) {

            }
            System.out.println("Data Updated.");
        } else if (args[0].contains("d")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                        new FileInputStream("employees.txt")));
                String read = reader.readLine();
                String splitted[] = read.split(",");
                String substring = args[0].substring(1);
                List<String> list = new ArrayList<>(Arrays.asList(splitted));
                list.remove(substring);
        
                BufferedWriter fileWriter = new BufferedWriter(
                    new FileWriter("employees.txt"));
                fileWriter.write(String.join(",", list));
                fileWriter.close();
            } catch (Exception e) {

            }
            System.out.println("Data Deleted.");
        }
    }
}

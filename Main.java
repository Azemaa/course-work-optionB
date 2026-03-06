import java.util.*;

public class Main {


    static HashMap<String, HashSet<String>> coursePrereqs = new HashMap<>();
    static HashSet<String> completedCourses = new HashSet<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        addCourse("Programming1", null); 
        addCourse("Programming2", "Programming1");
        addCourse("DataStructures", "Programming2");
        addCourse("Algorithms", "DataStructures");
        addCourse("AI", "Algorithms");

        printHelp();

        while (true) {
            System.out.print("\nEnter command > ");
            String input = scanner.nextLine();


            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }


            if (input.equalsIgnoreCase("list")) {
                listCourses();
            }

            else if (input.equalsIgnoreCase("help")) {
                printHelp();
            }

            else if (input.startsWith("complete ")) {
                String course = input.substring(9);
                completeCourse(course);
            }
            else if (input.startsWith("canTake ")) {
                String course = input.substring(8);
                canTake(course);
            }

            else if (input.equalsIgnoreCase("test")) {
                runSimpleTest();
            }
            else {
                System.out.println("Unknown command. Type 'help' for list of commands.");
            }
        }
    }

    static void addCourse(String course, String prereq) {
        if (!coursePrereqs.containsKey(course)) {
            coursePrereqs.put(course, new HashSet<>());
        }
        if (prereq != null) {
            coursePrereqs.get(course).add(prereq);
        }
    }

    static void completeCourse(String course) {

        if (!coursePrereqs.containsKey(course)) {
            System.out.println("Error: Course '" + course + "' does not exist.");
            return;
        }

        HashSet<String> needed = coursePrereqs.get(course);

        if (completedCourses.containsAll(needed)) {
            completedCourses.add(course);
            System.out.println("Success! You have completed: " + course);
        } else {

            HashSet<String> missing = new HashSet<>(needed);
            missing.removeAll(completedCourses);
            System.out.println("Cannot complete " + course + ". You must first finish: " + missing);
        }
    }

    static void canTake(String course) {
        if (!coursePrereqs.containsKey(course)) {
            System.out.println("Error: This course is not in our list.");
            return;
        }

        HashSet<String> needed = coursePrereqs.get(course);

        if (completedCourses.containsAll(needed)) {
            System.out.println("Yes, you can enroll in " + course);
        } else {
            System.out.println("No, you need to finish these first: " + needed);
        }
    }

    static void listCourses() {
        System.out.println("Available Courses and their Prerequisites:");
        for (String course : coursePrereqs.keySet()) {
            System.out.println("- " + course + ": " + coursePrereqs.get(course));
        }
    }


    static void runSimpleTest() {
        long startTime = System.nanoTime();

        for (int i = 0; i < 1000; i++) {
            completedCourses.contains("Algorithms");
        }

        long endTime = System.nanoTime();
        long averageTime = (endTime - startTime) / 1000;

        System.out.println("Empirical Test Results:");
        System.out.println("Average time for 1 check: " + averageTime + " ns");
        System.out.println("Complexity: O(1) because we use HashSet.");
    }

    static void printHelp() {
        System.out.println("\n--- Student Course Planner Menu ---");
        System.out.println("list            - show all available courses");
        System.out.println("complete [name] - mark course as finished");
        System.out.println("canTake [name]  - check if you can enroll");
        System.out.println("test            - run speed test (for report)");
        System.out.println("help            - show this menu");
        System.out.println("exit            - stop the program");
    }
}
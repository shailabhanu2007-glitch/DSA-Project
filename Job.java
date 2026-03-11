import java.util.*;

class Job {
    String title;
    String location;
    String skills;
    String experience;
    String salary;

    Queue<String> applicants = new LinkedList<>();

    Job(String t, String l, String s, String e, String sal) {
        title = t;
        location = l;
        skills = s;
        experience = e;
        salary = sal;
    }

    void showJob() {
        System.out.println("\nTitle: " + title);
        System.out.println("Location: " + location);
        System.out.println("Skills: " + skills);
        System.out.println("Experience: " + experience);
        System.out.println("Salary: " + salary);
    }
}

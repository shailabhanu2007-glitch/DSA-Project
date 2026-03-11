import java.util.*;

class JobManager {

    static ArrayList<Job> privateJobs = new ArrayList<>();
    static LinkedList<Job> govtJobs = new LinkedList<>();

    static PriorityQueue<Job> priorityJobs =
            new PriorityQueue<>((a,b)->a.title.compareTo(b.title));

    static Stack<String> applicationHistory = new Stack<>();


    static void showPrivateJobs(){

        if(privateJobs.isEmpty()){
            System.out.println("No Private Jobs");
            return;
        }

        int i=1;
        for(Job j : privateJobs){
            System.out.println("\nJob "+i++);
            j.showJob();
        }
    }

    static void showGovtJobs(){

        if(govtJobs.isEmpty()){
            System.out.println("No Govt Jobs");
            return;
        }

        int i=1;
        for(Job j : govtJobs){
            System.out.println("\nJob "+i++);
            j.showJob();
        }
    }

    static void applyJob(User user,int choice){

        if(choice<=privateJobs.size()){

            Job j = privateJobs.get(choice-1);
            j.applicants.add(user.email);
            applicationHistory.push(j.title);

            System.out.println("Applied successfully!");

        } else {

            int index = choice-privateJobs.size()-1;

            Job j = govtJobs.get(index);
            j.applicants.add(user.email);
            applicationHistory.push(j.title);

            System.out.println("Applied successfully!");
        }
    }

    static void postJob(Scanner sc){

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Location: ");
        String loc = sc.nextLine();

        System.out.print("Skills: ");
        String skills = sc.nextLine();

        System.out.print("Experience: ");
        String exp = sc.nextLine();

        System.out.print("Salary: ");
        String salary = sc.nextLine();

        System.out.print("Type (1-Private 2-Govt): ");
        int type = sc.nextInt();
        sc.nextLine();

        Job job = new Job(title,loc,skills,exp,salary);

        if(type==1)
            privateJobs.add(job);
        else
            govtJobs.add(job);

        priorityJobs.add(job);

        System.out.println("Job Posted Successfully!");
    }
}

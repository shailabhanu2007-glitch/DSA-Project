import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n===== Career Connect =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1:
                    UserManager.register(sc);
                    break;

                case 2:

                    User user = UserManager.login(sc);

                    if(user==null) break;

                    if(user.role.equals("recruiter"))
                        recruiterMenu(sc);

                    else
                        jobSeekerMenu(sc,user);

                    break;

                case 3:
                    System.exit(0);
            }
        }
    }


    static void jobSeekerMenu(Scanner sc,User user){

        while(true){

            System.out.println("\n--- Job Seeker Menu ---");
            System.out.println("1 View Private Jobs");
            System.out.println("2 View Govt Jobs");
            System.out.println("3 Apply Job");
            System.out.println("4 Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1:
                    JobManager.showPrivateJobs();
                    break;

                case 2:
                    JobManager.showGovtJobs();
                    break;

                case 3:

                    System.out.println("Enter Job Number:");
                    int job = sc.nextInt();

                    JobManager.applyJob(user,job);
                    break;

                case 4:
                    return;
            }
        }
    }


    static void recruiterMenu(Scanner sc){

        while(true){

            System.out.println("\n--- Recruiter Menu ---");
            System.out.println("1 Post Job");
            System.out.println("2 View Private Jobs");
            System.out.println("3 View Govt Jobs");
            System.out.println("4 Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1:
                    JobManager.postJob(sc);
                    break;

                case 2:
                    JobManager.showPrivateJobs();
                    break;

                case 3:
                    JobManager.showGovtJobs();
                    break;

                case 4:
                    return;
            }
        }
    }
}

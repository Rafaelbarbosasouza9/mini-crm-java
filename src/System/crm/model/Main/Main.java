package System.crm.model.Main;
import java.util.Scanner;
import System.crm.model.Test.Leads;
import System.crm.model.Test.Pipeline;

public class Main {public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Pipeline crm = new Pipeline();

    System.out.println("Type your name: ");
    String nameTyped = scanner.nextLine();

    System.out.println("Type your Email: ");
    String emailTyped = scanner.nextLine();

    Leads leads = new Leads(nameTyped, emailTyped);

    crm.addLead(leads);
    System.out.println("\n--- PIPELINE RESULT ---");
    crm.viewpipeline();

    System.out.println("\n--- Testing Invalid Status Update ---");
    leads.setStats("Gold");

    System.out.println("\n--- Testing Valid Status Update ---");
    leads.setStats("inProgress");

    System.out.println("\n--- FINAL PIPELINE STATUS ---");
    crm.viewpipeline();

    scanner.close();
}}
package System.crm.model.Test;

public class Leads {
    private String name;
    private String email;
    private String status;

// constructor
    public Leads(String email, String name) {
        this.email = email;
        this.name = name;
        this.status = " new";
    }


// Getters and Setters
    public String getName() {
        return name;
    }

    public String getStats() {
        return status;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setStats(String newStats) {
        if (newStats.equals("new") || newStats.equals("inProgress") || newStats.equals("gain")) {
            this.status = newStats;
            System.out.println("The Stats be Update for: " + this.status);
        } else {
            System.out.println("ERRO!!");
        }
    }
}
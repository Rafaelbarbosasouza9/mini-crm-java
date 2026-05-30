package System.crm.model.Test;
public class Pipeline {
    private Leads[] leadsList;
    private int counter;

    //constructor

    public Pipeline() {
        this.leadsList = new Leads[5];
        this.counter = 0;
    }
    //method
    public void addLead(Leads newleads) {
        if (counter < leadsList.length) {
            leadsList[counter] = newleads;
            counter++;
        } else {
            System.out.println("Pipeline is full, not possible to add more leads");{
            }
        }
    } public void viewpipeline () {
        for (int i = 0; i < counter; i++) {
            System.out.println("Lead: " + leadsList[i].getName() + "| Status" + leadsList[i].getStats());
        }
    }
}
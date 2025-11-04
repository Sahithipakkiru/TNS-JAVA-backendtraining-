package mypack;

// DEMO FOR COMPANY DETAILS
public class Company {

    // Variables
    String companyName;
    String founder;
    int yearOfEstablishment;
    String location;

    // Methods
    void openingCompany() {
        System.out.println("The company is opening...");
    }

    void closingCompany() {
        System.out.println("The company is closing...");
    }

    // Main method
    public static void main(String[] args) {
        Company cs = new Company();

        cs.companyName = "Infospark Pvt Ltd";
        cs.founder = "Rohit Mehta";
        cs.yearOfEstablishment = 2012;
        cs.location = "Bangalore";

        cs.openingCompany();
        cs.closingCompany();

        System.out.println("The company details are: " + cs.companyName + ", Founder: " + cs.founder + ", Established: " + cs.yearOfEstablishment + ", Location: " + cs.location);
    }
}
// Abstract class Loan
abstract class Loan {
    private String loan_id;
    private String loan_type;
    private double amount;
    private String customer_name;
    
    public Loan() {
        this.amount = 0.0;
    }
    
    public void setLoanId(String loan_id) {
        this.loan_id = loan_id;
    }
    
    public void setCustomerName(String customer_name) {
        this.customer_name = customer_name;
    }
    
    public String getLoanId() {
        return loan_id;
    }
    
    public String getCustomerName() {
        return customer_name;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public abstract String getLoanType();
}

// CarLoan class inheriting from Loan
class CarLoan extends Loan {
    private String car_lien;
    
    public CarLoan() {
        super();
        this.car_lien = "";
    }
    
    @Override
    public String getLoanType() {
        return "Car Loan";
    }
    
    public void setCarLien(String car_lien) {
        this.car_lien = car_lien;
    }
    
    public String getCarLien() {
        return car_lien;
    }
}

// Main application class
public class Main {
    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println("      CAR LOAN MANAGEMENT SYSTEM");
        System.out.println("          Elite SACCO - Entebbe");
        System.out.println("================================================\n");
        
        // i) create car loan objects
        System.out.println("STEP 1: CREATING CAR LOAN OBJECTS");
        System.out.println("----------------------------------");
        CarLoan carLoan1 = new CarLoan();
        CarLoan carLoan2 = new CarLoan();
        CarLoan carLoan3 = new CarLoan();
        
        System.out.println("✓ Created 3 CarLoan objects successfully\n");
        
        // ii) assign values to their id, type, amount and name
        System.out.println("STEP 2: ASSIGNING LOAN DETAILS");
        System.out.println("--------------------------------");
        
        // Car Loan 1
        carLoan1.setLoanId("CL2024001");
        carLoan1.setCustomerName("John Mugisha");
        carLoan1.setAmount(25000000.0);
        
        // Car Loan 2
        carLoan2.setLoanId("CL2024002");
        carLoan2.setCustomerName("Sarah Nalwoga");
        carLoan2.setAmount(18000000.0);
        
        // Car Loan 3
        carLoan3.setLoanId("CL2024003");
        carLoan3.setCustomerName("David Kato");
        carLoan3.setAmount(32000000.0);
        
        System.out.println("✓ Assigned loan details to all car loans\n");
        
        // iii) assign value to the car_lien for the car loan
        System.out.println("STEP 3: ASSIGNING CAR LIENS");
        System.out.println("----------------------------");
        
        carLoan1.setCarLien("Toyota RAV4 - UBA 789X - VIN: JTEZU5JR7E5012345");
        carLoan2.setCarLien("Honda CR-V - UBB 456Y - VIN: 5J6RW1H58KA123456");
        carLoan3.setCarLien("Mercedes C200 - UBC 123Z - VIN: WDDWF4EB7ER123456");
        
        System.out.println("✓ Assigned car liens to all vehicles\n");
        
        // iv) display all the values
        System.out.println("STEP 4: DISPLAYING ALL CAR LOAN DETAILS");
        System.out.println("========================================");
        
        // Display Car Loan 1
        System.out.println("\n--- CAR LOAN 1 DETAILS ---");
        System.out.println("Loan ID: " + carLoan1.getLoanId());
        System.out.println("Customer Name: " + carLoan1.getCustomerName());
        System.out.println("Loan Amount: UGX " + String.format("%,.2f", carLoan1.getAmount()));
        System.out.println("Loan Type: " + carLoan1.getLoanType());
        System.out.println("Car Lien: " + carLoan1.getCarLien());
        
        // Display Car Loan 2
        System.out.println("\n--- CAR LOAN 2 DETAILS ---");
        System.out.println("Loan ID: " + carLoan2.getLoanId());
        System.out.println("Customer Name: " + carLoan2.getCustomerName());
        System.out.println("Loan Amount: UGX " + String.format("%,.2f", carLoan2.getAmount()));
        System.out.println("Loan Type: " + carLoan2.getLoanType());
        System.out.println("Car Lien: " + carLoan2.getCarLien());
        
        // Display Car Loan 3
        System.out.println("\n--- CAR LOAN 3 DETAILS ---");
        System.out.println("Loan ID: " + carLoan3.getLoanId());
        System.out.println("Customer Name: " + carLoan3.getCustomerName());
        System.out.println("Loan Amount: UGX " + String.format("%,.2f", carLoan3.getAmount()));
        System.out.println("Loan Type: " + carLoan3.getLoanType());
        System.out.println("Car Lien: " + carLoan3.getCarLien());
        
        // Summary Report
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SUMMARY REPORT");
        System.out.println("=".repeat(50));
        
        double totalLoanAmount = carLoan1.getAmount() + carLoan2.getAmount() + carLoan3.getAmount();
        System.out.println("Total Number of Car Loans: 3");
        System.out.println("Total Loan Amount: UGX " + String.format("%,.2f", totalLoanAmount));
        System.out.println("Average Loan Amount: UGX " + String.format("%,.2f", totalLoanAmount / 3));
        
        System.out.println("\n================================================");
        System.out.println("        APPLICATION COMPLETED SUCCESSFULLY");
        System.out.println("================================================\n");
    }
}
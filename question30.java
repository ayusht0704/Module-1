public class question30 {
    // Private fields
    private String make;
    private String model;
    private int year;

    // Getter for make
    public String getMake() {
        return make;
    }

    // Setter for make
    public void setMake(String make) {
        this.make = make;
    }

    // Getter for model
    public String getModel() {
        return model;
    }

    // Setter for model
    public void setModel(String model) {
        this.model = model;
    }

    // Getter for year
    public int getYear() {
        return year;
    }

    // Setter for year
    public void setYear(int year) {
        this.year = year;
    }

    // Main method to demonstrate usage
    public static void main(String[] args) {
        question30 myCar = new question30();

        // Set values using setters
        myCar.setMake("Toyota");
        myCar.setModel("Corolla");
        myCar.setYear(2022);

        // Get values using getters
        System.out.println("Make: " + myCar.getMake());
        System.out.println("Model: " + myCar.getModel());
        System.out.println("Year: " + myCar.getYear());
    }
}


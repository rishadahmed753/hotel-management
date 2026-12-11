package models;

// Chef class. Cooks food in the hotel kitchen, has one specialty dish type.
public class Chef extends Staff {

    private String specialty;

    @SuppressWarnings("this-escape")
    public Chef(int userId, String name, String phone, int staffId, double salary,
                String specialty) {
        super(userId, name, phone, staffId, salary);
        setSpecialty(specialty);
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public void cookFood() {
        System.out.println(getName() + " is cooking " + specialty + " food");
    }

    @Override
    public String getRole() {
        return "Chef";
    }
}

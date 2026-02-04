package coffee;

public class Client {
    // Model + Rules
    private String name;
    private String email;
    private int points;

    // Constructor with validate
    public Client(String name, String email, int points){
        if (name == null || name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (email == null || email.isEmpty()){
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (points < 0){
            throw new IllegalArgumentException("Points cannot be negative");
        }

        this.name = name;
        this.email = email;
        this.points = points;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getPoints() {
        return points;
    }

    // Setters
    public void changeName(String newName){
        if (!newName.isEmpty()){
            this.name = newName;
        }
    }

    public void changeEmail(String newEmail){
        if (!newEmail.isEmpty()){
            this.email = newEmail;
        }
    }

    public void addPoints(int amount){
        if (amount > 0){
            this.points += amount;
        }
    }

}

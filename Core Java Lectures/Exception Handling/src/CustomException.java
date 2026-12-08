class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Voter {
    int age;
    public Voter(int age) {
        this.age = age;
    }
    void validateAge() throws InvalidAgeException{

           if(age < 18) {
               throw new InvalidAgeException("You are not eligible to vote!!");
           }

    }
}

public class CustomException {
    static void main(String[] args) {
        Voter v1 = new Voter(10);
        try {
            v1.validateAge();
        } catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}

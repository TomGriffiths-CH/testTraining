package uk.gov.ch.training;

public class Greeter {

    private String greeting;

    public Greeter(){
        greeting = "Hello";
    }

    public Greeter(String greeting){
        //Overloaded constructor
        this.greeting = greeting;
    }

    public String greet(String name){
        if (name == null){
            throw new IllegalArgumentException("Name should not be null");
        }
        if (name.isBlank()){
            throw new IllegalArgumentException("name should not be blank");
        }
        return "hello, " + name + "!";
    }
}

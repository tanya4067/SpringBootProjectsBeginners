package com.HelloWorld.com.HelloWorld.Bean;

public class StudentBean {
    //These all are instance variables
    //We have created a Java Bean
    // And String Annotations will convert this object into JSON via controller
    private int id;
    private String firstName;
    private String lastName;

    public StudentBean(int id, String firstName, String lastName)
    {
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
    }
    public int getId() {
        return id;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setId(int id) {
        this.id = id;
    }
}


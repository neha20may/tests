package com.example.tests.concentric;

import java.time.LocalDate;

public class User {
    Integer id;
    String identificationNumber;
    String firstName;
    String lastName;
    LocalDate birthDate;
    Double salary;




    public  User(int id, String id2, String f, String l, LocalDate b, double s){
        this.id=id;
        this.identificationNumber= id2;
        this.firstName=f;
        this.lastName= l;
        this.birthDate =b;
        this.salary=s;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public void setIdentificationNumber(String id) {
        this.identificationNumber = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Integer getId() {
        return this.id;
    }

    public String getIdentificationNumber() {
        return this.identificationNumber;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public LocalDate getBirthDate() {
        return this.birthDate;
    }

    public Double getSalary() {
        return this.salary;
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        User anotherUser= (User) o;
        if(
//                id== anotherUser.getId() &&
//        identificationNumber == anotherUser.getIdentificationNumber() && //first mistake - string ==; when string does override equals for you
                identificationNumber.equals(anotherUser.identificationNumber) &&
                firstName.equals(anotherUser.firstName) &&
                lastName.equals(anotherUser.lastName) &&
                birthDate.equals(anotherUser.birthDate) &&
                salary.equals(anotherUser.salary)
        ){
            return true;
        }
        return false;
    }

}

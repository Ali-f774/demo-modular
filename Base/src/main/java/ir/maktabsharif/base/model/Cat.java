package ir.maktabsharif.base.model;

import ir.maktabsharif.annotations.Builder;

@Builder
public class Cat {
    private String firstName;
    private String lastName;
    private String weight;
    private int age;

    public Cat(String firstName, String lastName, String weight, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.weight = weight;
        this.age = age;
    }
}

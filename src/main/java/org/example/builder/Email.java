package org.example.builder;

public class Email {
    private int id;
    private int age;
    private String name;
    private String body;
    private String about;

    public Email(EmailBuilder builder)
    {
        this.id=builder.getId();
        this.about= builder.getAbout();
        this.age= builder.getAge();
        this.name= builder.getName();
        this.body= builder.getBody();

    }

    public int getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getBody() {
        return body;
    }

    public String getAbout() {
        return about;
    }
}

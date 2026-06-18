package org.example.builder;

public class EmailBuilder {

    private int id;
    private int age;
    private String name;
    private String body;
    private String about;

    public int getId() {
        return id;
    }

    public EmailBuilder setId(int id) {
        this.id = id;
        return this;
    }

    public int getAge() {
        return age;

    }

    public EmailBuilder setAge(int age) {
        this.age = age;
        return this;
    }

    public String getName() {
        return name;
    }

    public EmailBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public String getBody() {
        return body;
    }

    public EmailBuilder setBody(String body) {
        this.body = body;
        return this;
    }

    public String getAbout() {
        return about;
    }

    public EmailBuilder setAbout(String about) {
        this.about = about;
        return this;
    }

    public Email build()
    {
        return new Email(this);
    }



}

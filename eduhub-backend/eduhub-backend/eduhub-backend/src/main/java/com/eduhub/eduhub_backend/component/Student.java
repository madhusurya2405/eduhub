package com.eduhub.eduhub_backend.component;

import org.springframework.stereotype.Component;

@Component
public class Student {
    private int id;
    private  String name;
    public Student(){

    }

    rpublic Student(inta id,String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }
z]\=
    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

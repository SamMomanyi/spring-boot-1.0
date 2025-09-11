package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

//we create a class to store software engineers in spring DATA GPA
//to map first annotate with Entity
@Entity()
public class SoftwareEngineer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //the ID shoud know be auto cincremented
    private Integer id;
    private String name;
    private List<String> techStack;

    public SoftwareEngineer(Integer id,String name,String techStack){
        this.id = id;
        this.name = name;
        this.techStack = Collections.singletonList(techStack);
    }

    // Required by JPA (Hibernate will use this)
    protected SoftwareEngineer() {
    }

    public Integer getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public List<String> getTechStack(){
        return techStack;
    }

    public void setId(Integer newId){
        this.id  = newId;
    }

    public void setName(String newName){
        this.name =  newName;
    }

    public void setTechStack(String newTechStack){
        this.techStack = Collections.singletonList(newTechStack);
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SoftwareEngineer that = (SoftwareEngineer) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(techStack, that.techStack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, techStack);
    }
}

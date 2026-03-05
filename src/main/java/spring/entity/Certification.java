package spring.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {

    @Value("C101")
    private String id;

    @Value("Java Spring Certification")
    private String name;

    @Value("2026")
    private String dateOfCompletion;

    public String toString() {
        return id + " " + name + " " + dateOfCompletion;
    }
}
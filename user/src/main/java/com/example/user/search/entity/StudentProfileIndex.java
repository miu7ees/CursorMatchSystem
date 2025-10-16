package com.example.user.search.entity;


import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.elasticsearch.annotations.Document;

@Getter @Setter
@Document(indexName="student_profiles")
public class StudentProfileIndex {
    @Id
    private Long id;
    private String name;
    private String introduction;
    private String directions;
    private String location;
}

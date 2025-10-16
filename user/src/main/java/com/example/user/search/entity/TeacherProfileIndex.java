package com.example.user.search.entity;


import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import org.springframework.data.elasticsearch.annotations.Document;

@Data
@Document(indexName="teacher_profiles")
public class TeacherProfileIndex {
    @Id
    private Long id;
    private String name;
    private String researchFields;
    private String requirement;
    private String location;
}

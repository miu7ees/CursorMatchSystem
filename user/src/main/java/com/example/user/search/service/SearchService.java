package com.example.user.search.service;


import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import com.example.user.entity.StudentProfile;
import com.example.user.entity.TeacherProfile;
import com.example.user.repository.StudentProfileRepository;
import com.example.user.repository.TeacherProfileRepository;
import com.example.user.search.entity.StudentProfileIndex;
import com.example.user.search.entity.TeacherProfileIndex;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import lombok.RequiredArgsConstructor;
import co.elastic.clients.elasticsearch._types.query_dsl.QueryBuilders;
import co.elastic.clients.elasticsearch._types.query_dsl.BoolQuery;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.stereotype.Service;

import java.util.List;

//matchQuery → 做模糊匹配（分词后的模糊匹配）

@Service
public class SearchService {

    @Autowired
    private TeacherProfileRepository teacherProfileRepository;

    @Autowired
    private StudentProfileRepository studentProfileRepository;

    private final ElasticsearchOperations operations;

    public SearchService(ElasticsearchOperations operations){
        this.operations=operations;
    }

    public List<TeacherProfile> searchTeachers(String researchFields, String requirement, Integer page, Integer size){
        Pageable pageable= PageRequest.of(page-1,size);
        Query query=QueryBuilders.bool(b->{
            if(researchFields!=null&&!researchFields.isEmpty()){
                b.must(QueryBuilders.match(m->m
                        .field("researchFields")
                        .query(researchFields)
                ));
            }
            if(requirement!=null&&!requirement.isEmpty()){
                b.must(QueryBuilders.match(m->m
                .field("requirement")
                .query(requirement)
                ));
            }
            return b;
        });
        NativeQuery searchQuery=NativeQuery.builder().withQuery(query).withPageable(pageable).build();
        var searchHits=operations.search(searchQuery,TeacherProfileIndex.class);
        List<Long> ids=searchHits.getSearchHits().stream().map(hit->hit.getContent().getId()).toList();
        if(ids.isEmpty())return List.of();
        System.out.println(teacherProfileRepository.findByIdIn(ids));
        return teacherProfileRepository.findByIdIn(ids);
    }

    public List<StudentProfile> searchStudents(String introduction, String directions, Integer page, Integer size){
        Pageable pageable=PageRequest.of(page-1,size);
        Query query=QueryBuilders.bool(b->{
            if(introduction!=null&&!introduction.isEmpty()){
                b.must(QueryBuilders.match(m->m
                        .field("introduction")
                        .query(introduction)
                ));
            }
            if(directions!=null&&!directions.isEmpty()){
                b.must(QueryBuilders.match(m->m
                        .field("directions")
                        .query(directions)
                ));
            }
            return b;
        });
        NativeQuery searchQuery=NativeQuery.builder().withQuery(query).withPageable(pageable).build();
        var searchHits=operations.search(searchQuery,StudentProfileIndex.class);
        List<Long> ids=searchHits.getSearchHits().stream().map(hit->hit.getContent().getId()).toList();
        return studentProfileRepository.findByIdIn(ids);
    }

}

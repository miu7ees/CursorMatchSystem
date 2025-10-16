package com.example.user.search.repository;

import com.example.user.search.entity.TeacherProfileIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface TeacherProfileSearchRepository extends ElasticsearchRepository<TeacherProfileIndex,Long> {

}

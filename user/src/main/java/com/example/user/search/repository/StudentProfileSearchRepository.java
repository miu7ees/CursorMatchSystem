package com.example.user.search.repository;

import com.example.user.search.entity.StudentProfileIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface StudentProfileSearchRepository extends ElasticsearchRepository<StudentProfileIndex,Long> {
}

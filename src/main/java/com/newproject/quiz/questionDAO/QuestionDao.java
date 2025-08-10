package com.newproject.quiz.questionDAO;

import com.newproject.quiz.model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Questions,Integer> {
    List<Questions> findByCategory(String category);

    @Query(value = "select * from questions q where q.category=:category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
    List<Questions> findRandomQuestionByCategory(String category, int numQ);
    @Query(value = "select * from questions q where q.category IN :category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
    List<Questions> findRandomQuestionByCategories(@Param("category") List<String> categories, int numQ);

    @Query(value = "select * from questions q where q.category IN :category and q.difficulty_level =:level ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
    List<Questions> findRandomQuestionByCategories(@Param("category") List<String> categories, int numQ, String level);


    @Query(value = "select category from questions q group by category",nativeQuery = true)
    List<String> getAllCategories();
}

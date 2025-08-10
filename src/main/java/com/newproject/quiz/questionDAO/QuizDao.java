package com.newproject.quiz.questionDAO;

import com.newproject.quiz.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizDao extends JpaRepository<Quiz,Integer> {
    @Query(value = "select * from quiz q where q.user_id=:id" ,nativeQuery = true)
    List<Quiz> getQuizbyUserId(int id);

}

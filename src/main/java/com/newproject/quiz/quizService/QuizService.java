package com.newproject.quiz.quizService;

import com.newproject.quiz.model.Questions;
import com.newproject.quiz.questionDAO.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<List<Questions>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<Questions>> getByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Questions question) {
        try{
            questionDao.save(question);
            return new ResponseEntity<>("success", HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Failed", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Questions>> getQuestions(List<String> category, String level, Integer numQ) {
        if (level!=null){
            return new ResponseEntity<>(questionDao.findRandomQuestionByCategories(category,numQ,level),HttpStatus.OK);
        }
        return new ResponseEntity<>(questionDao.findRandomQuestionByCategories(category,numQ),HttpStatus.OK);
    }

    public List<String> getCategories(){
        return questionDao.getAllCategories();
    }

    public static class userServiceImp {
    }
}

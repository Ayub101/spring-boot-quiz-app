package com.newproject.quiz.Controller;

import com.newproject.quiz.model.*;
import com.newproject.quiz.quizService.QuizOperationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizOperationService quizOperationService;
    @GetMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, int numQ, String title){
        return quizOperationService.createQuiz(category,numQ,title);
    }
    @PostMapping("/createQuiz")
    public ResponseEntity<String> createQuizPlus(@RequestBody Quiz quiz ,@RequestParam(required = true,name = "user") int id){
        return quizOperationService.createQuiz(quiz,id);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestionById(@PathVariable int id){
        return quizOperationService.getQuizQuestionById(id);
    }

    @GetMapping("/getQuiz")
    public ResponseEntity<List<QuizWrapper>> getQuizByUserId(@RequestParam(required = false,value = "user") int id){
        return quizOperationService.getQuizByUserId(id);
    }
    @PostMapping("/addQuestion/{id}")
    public ResponseEntity<String> addQuestion(@PathVariable int id,@RequestBody List<Questions> questions){
        return quizOperationService.addQuestionToQuiz(id,questions);
    }

    @DeleteMapping("/RemoveQuestion/{id}")
    public ResponseEntity<String> removeQuestion(@PathVariable int id,@RequestParam List<Integer> questions){
        return quizOperationService.removeQuestion(id,questions);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id,@RequestBody List<Response> responses){
        return quizOperationService.calculateScore(responses,id);
    }
}

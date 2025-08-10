package com.newproject.quiz.Controller;

import com.newproject.quiz.model.Questions;
import com.newproject.quiz.quizService.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("questions")
public class QuestionController {
    @Autowired
    QuizService quizService;
    @GetMapping("/getAllQuestion")
    public ResponseEntity<List<Questions>> getAllQuestion(){
        return quizService.getAllQuestions();
    }

    @GetMapping("/get")
    public ResponseEntity<List<Questions>>getQuestionByParam(@RequestParam(required = false,name = "category") List<String> category,
                                                    @RequestParam(required = false,name = "level") String level,
                                                    @RequestParam(required = true,name = "NoQuestions") Integer NumQ){
        if(category==null){

            category = quizService.getCategories();
            //System.out.println(category);
        }
        return quizService.getQuestions(category,level,NumQ);
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Questions>> getByCategory(@PathVariable String category){
        return quizService.getByCategory(category);
    }

    @PostMapping("/addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Questions question){
        return quizService.addQuestion(question);
    }
}

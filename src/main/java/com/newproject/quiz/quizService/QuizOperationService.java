package com.newproject.quiz.quizService;

import com.newproject.quiz.model.*;
import com.newproject.quiz.questionDAO.QuestionDao;
import com.newproject.quiz.questionDAO.QuizDao;
import com.newproject.quiz.questionDAO.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class QuizOperationService {
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;
    @Autowired
    UserRepository userRepository;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Questions> randomQuestions = questionDao.findRandomQuestionByCategory(category,numQ);
        Quiz quiz = new Quiz();
        quiz.setQuizTitle(title);
        quiz.setQuestions(randomQuestions);
        quizDao.save(quiz);
        return new ResponseEntity<>("Generated Quiz", HttpStatus.CREATED);
    }
    public ResponseEntity<String> createQuiz(Quiz quiz, int id) {
        //List<Questions> randomQuestions = questionDao.findRandomQuestionByCategories(createQuizPlus.getCategory(),createQuizPlus.getNumQ());
//        Quiz quiz = new Quiz();
//        quiz.setQuizTitle(createQuizPlus.getTitle());
//        quiz.setQuestions(createQuizPlus.getQuestions());
        Optional<User> user = userRepository.findById(id);
        try {
            quiz.setUser(user.get());
            quizDao.save(quiz);
            return new ResponseEntity<>("Generated Quiz", HttpStatus.CREATED);

        }catch (Exception e){
            return new ResponseEntity<>("Something went wrong", HttpStatus.UNPROCESSABLE_ENTITY);

        }

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestionById(int id) {
        Optional <Quiz> quiz = quizDao.findById(id);
        List<Questions> QuestionInDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionsData = new ArrayList<>();
        for(Questions qr:QuestionInDB){
            QuestionWrapper qw = new QuestionWrapper(qr.getId(),qr.getQuestionTitle(),qr.getOption1(),qr.getOption2(),qr.getOption3(),qr.getOption4());
            questionsData.add(qw);
        }
        return new ResponseEntity<>(questionsData,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(List<Response> responses, int id) {
    Optional<Quiz>  quiz = quizDao.findById(id);
    List<Questions> questionInQuiz = quiz.get().getQuestions();
    HashMap<Integer,String> answerKey= new HashMap<>();
    for(Questions q:questionInQuiz){
        answerKey.put(q.getId(),q.getRightAnswer());
    }
    int score = 0;
    for(Response r:responses){
        if(r.getAnswer().equals(answerKey.get(r.getId()))){
            score++;
        }
    }
        return new ResponseEntity<>(score,HttpStatus.OK);
    }

    public ResponseEntity<String> addQuestionToQuiz(int id,List<Questions> questions) {
        Optional<Quiz>  quiz = quizDao.findById(id);
        List<Questions> questionInQuiz = quiz.get().getQuestions();
        int j=0;
        for(int i=0;i < questionInQuiz.size();i++){
            if(questionInQuiz.get(i).getId() == questions.get(j).getId()){
                questions.remove(questions.get(j));
                if(j < questions.size()-1){
                    i=0;
                    j++;
                }else{
                    break;
                }
            }
        }
        //questions.removeIf(questionInQuiz::contains);
        questionInQuiz.addAll(questions);
        quiz.get().setQuestions(questionInQuiz);
        try {
            quizDao.save(quiz.get());
            return new ResponseEntity<>("Question Added Successfully",HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Not Added \n"+e.getMessage(),HttpStatus.UNPROCESSABLE_ENTITY);
        }

    }

    public ResponseEntity<String> removeQuestion(int id, List<Integer> questions) {
        Optional<Quiz>  quiz = quizDao.findById(id);
        List<Questions> questionInQuiz = quiz.get().getQuestions();
        //questionInQuiz.removeAll(questions);
        int j=0;
        for(int i=0;i < questionInQuiz.size();i++){
            if(questionInQuiz.get(i).getId() == questions.get(j)){
                questionInQuiz.remove(questionInQuiz.get(i));
                if(j < questions.size()-1){
                    i=0;
                    j++;
                }else{
                    break;
                }
            }
        }

        quiz.get().setQuestions(questionInQuiz);
        try {
            quizDao.save(quiz.get());
            return new ResponseEntity<>("Question Deleted Successfully",HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Not Deleted \n"+e.getMessage(),HttpStatus.UNPROCESSABLE_ENTITY);
        }

    }

    public ResponseEntity<List<QuizWrapper>> getQuizByUserId(int id) {
        List<Quiz> quiz = quizDao.getQuizbyUserId(id);
        List<QuizWrapper> quizWrappers = new ArrayList<QuizWrapper>();
        for(Quiz q:quiz){
            QuizWrapper quizWrapper = new QuizWrapper();
            quizWrapper.setId(q.getId());
            quizWrapper.setQuizTitle(q.getQuizTitle());
            quizWrapper.setNoQuestions(q.getQuestions().size());
            quizWrappers.add(quizWrapper);
        }
        try{
            return new ResponseEntity<>(quizWrappers,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
        }

    }
}

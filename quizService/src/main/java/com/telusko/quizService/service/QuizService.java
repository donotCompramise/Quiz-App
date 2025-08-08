package com.telusko.quizService.service;


import com.telusko.quizService.Dao.QuizRepo;
import com.telusko.quizService.Feign.QuizInterface;
import com.telusko.quizService.Model.QuestionWrapper;
import com.telusko.quizService.Model.Quiz;
import com.telusko.quizService.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category,int numQ, String title) {

//        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
        System.out.println(questions);
        System.out.println("Category: " + category + ", NumQ: " + numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepo.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.OK);


//        List<Question> questions = call the generate url in questionService - this we can implement through RestTemplate(inbuild calss)-http://localhost:8080/question/generate
//        -problem is loclahost means our local and we not not sure about where the instance in microservices(not sure port number means don't do hardcode port number)- that's why feign client comes into picture
//            - Every micryservices by default register themselves in Eureka server so no need to mentioned the port and ip address, other stuff and all
//        List<Question> questions = questionRepo.findRandomQuestionsByCategory(category,title);
//        Quiz quiz = new Quiz();
//        quiz.setTitle(title);
//        quiz.setQuestions(questions);
//        quizRepo.save(quiz);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
       Quiz quiz = quizRepo.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
       ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromId(questionIds);

       return questions;

    }
    public ResponseEntity<Integer> submitQuiz(Integer id,List<Response> response) {
        ResponseEntity<Integer> score = quizInterface.getScore(response);
            return score;
    }
}

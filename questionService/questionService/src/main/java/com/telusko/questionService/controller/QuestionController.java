package com.telusko.questionService.controller;

import com.telusko.questionService.Model.Question;
import com.telusko.questionService.Model.QuestionWrapper;
import com.telusko.questionService.Model.Response;
import com.telusko.questionService.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;
    @Autowired
    Environment environment;

    @GetMapping("AllQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return  questionService.getAllQuestion();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getCategoryMatchedQus(@PathVariable String category){
        return questionService.getCategoryMatchedQus(category);
    }
    @PostMapping("add")
    public ResponseEntity<String> add(@RequestBody Question question){
        return questionService.add(question);
    }

    //generate
    //getQuestions(questionId)
    //get score

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam Integer numQuestions, @RequestParam String categoryName){
        return questionService.getQuestionsForQuiz(numQuestions,categoryName);
    }
    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
    }
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return questionService.getScore(responses);
    }

}

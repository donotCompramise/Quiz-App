package com.telusko.questionService.service;



import com.telusko.questionService.Dao.QuestionRepo;
import com.telusko.questionService.Model.Question;
import com.telusko.questionService.Model.QuestionWrapper;
import com.telusko.questionService.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo repo;


    public ResponseEntity<List<Question>> getAllQuestion() {
        try {
            return new ResponseEntity<>(repo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getCategoryMatchedQus(String category) {
        try {
            return new ResponseEntity<>(repo.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
    }

    public ResponseEntity<String> add(Question question) {
        try {
       repo.save(question);
        return new ResponseEntity<>("Success",HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Failed",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(Integer numQuestions, String categoryName) {
        List<Integer> questions = repo.findRandomQuestionsByCategory(numQuestions,categoryName);
        System.out.println(questions);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> wrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();

        for(Integer id : questionIds){
            questions.add(repo.findById(id).get());
        }
        for(Question question: questions){
            QuestionWrapper wrapper = new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestiontitle(question.getQuestiontitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());
            wrappers.add(wrapper);
        }
        return new ResponseEntity<>(wrappers, HttpStatus.OK);
    }
    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int right =0;

        for(Response response : responses){
            Question question = repo.findById(response.getId()).get();
            if(response.getResponse().equals(question.getRightanswer()))
                right++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}

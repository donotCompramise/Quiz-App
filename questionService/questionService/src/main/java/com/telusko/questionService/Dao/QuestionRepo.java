package com.telusko.questionService.Dao;



import com.telusko.questionService.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question,Integer> {

    List<Question> findByCategory(String category);
    @Query(value = "SELECT q.id FROM question q WHERE q.category = ?2 ORDER BY RAND() LIMIT ?1", nativeQuery = true)
    List<Integer> findRandomQuestionsByCategory(Integer numQuestions, String categoryName);

}

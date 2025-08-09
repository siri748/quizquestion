package com.wipro.siri.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.wipro.siri.entities.Question;
import com.wipro.siri.entities.QuestionWrapper;
import com.wipro.siri.entities.Response;
import com.wipro.siri.enums.Category;
import com.wipro.siri.enums.DifficultyLevel;
import com.wipro.siri.repos.QuestionRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class QuestionService {
	
	private final QuestionRepository questionRepository;
    
	private final Environment environment;
	public List<Question> getQuestionsByCategory(Category category) {
		
           return questionRepository.findByCategory(category);

    }

    public Question addQuestion(Question question) {
        
        return questionRepository.save(question);
    }

	public List<Integer> getQuestionsForQuiz(String category, String difficultyLevel) {
		 List<Integer> questions= questionRepository.findRandomQuestionsByCategoryAndLevel(category, difficultyLevel);
		return questions;
	}

	public List<QuestionWrapper> getQuestionforQuizbyQuizIDService(List<Integer> questionIds) {
		// TODO Auto-generated method stub
		List<QuestionWrapper> wrappers = new ArrayList<>();
		List<Question> questions = new ArrayList<>();
		for(Integer id:questionIds) {
			
			questions.add(questionRepository.findById(id.longValue()).orElseThrow());
		}
		for(Question question:questions) {
			QuestionWrapper wrapper = new QuestionWrapper();
			
			wrapper.setId(question.getQuestionID());
			wrapper.setQuestionTitle(question.getQuestionTitle());
			wrapper.setOption1(question.getOption1());
			wrapper.setOption2(question.getOption2());
			wrapper.setOption3(question.getOption3());
			wrapper.setOption4(question.getOption4());
			wrappers.add(wrapper);
			
		}
		return wrappers;
	}

	public Integer calculateUserScore(List<Response> responses) {
		// TODO Auto-generated method stub
		log.info("the  running port:{}",environment.getProperty("local.server.port"));
		int rightAnswers=0;
		for(Response response:responses) {
		   Question	questions = questionRepository.findById(Long.valueOf(response.getId())).orElseThrow();
		   if(response.getResponse().equals(questions.getCorrectAnswer())) {
			   rightAnswers++;
		   }
		}
		return rightAnswers;
	}
}

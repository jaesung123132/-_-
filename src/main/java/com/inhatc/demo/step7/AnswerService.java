package com.inhatc.demo.step7;

import com.inhatc.demo.step2.Answer;
import com.inhatc.demo.step2.Question;
import com.inhatc.demo.step3.AnswerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AnswerService {

  private final AnswerRepository answerRepository;

  public void create(Question question, String content) {
    Answer answer = new Answer();
    answer.setContent(content);
    answer.setQuestion(question);
    answer.setCreateDate(LocalDateTime.now());
    answerRepository.save(answer);
  }
}

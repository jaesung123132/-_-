package com.inhatc.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.inhatc.demo.step2.Answer;
import com.inhatc.demo.step2.Question;
import com.inhatc.demo.step3.AnswerRepository;
import com.inhatc.demo.step3.QuestionRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
@Transactional
@DirtiesContext(classMode = ClassMode.BEFORE_EACH_TEST_METHOD)
public class TestJpa12Test {

  @Autowired
  private QuestionRepository questionRepository;
  @Autowired
  private AnswerRepository answerRepository;
  @Autowired
  private EntityManager entityManager;

  @BeforeEach
  void setUp() {
    this.answerRepository.deleteAll();
    this.questionRepository.deleteAll();

    Question q1 = new Question();
    q1.setSubject("스프링 부트에 대한 질문");
    q1.setContent("Spring은 무슨 뜻인가요?");
    q1.setCreateDate(LocalDateTime.now());
    this.questionRepository.save(q1);

    Question q2 = new Question();
    q2.setSubject("수업에 대한 질문");
    q2.setContent("쉬는 시간은 있나요?");
    q2.setCreateDate(LocalDateTime.now());
    this.questionRepository.save(q2);

    Answer a = new Answer();
    a.setContent("있습니다.");
    a.setQuestion(q2);
    a.setCreateDate(LocalDateTime.now());
    this.answerRepository.save(a);

    // DB 반영 후 영속성 컨텍스트 초기화
    entityManager.flush();
    entityManager.clear();
  }

  @Test
  void TestJpa10() {
    Optional<Answer> oa = this.answerRepository.findById(1);
    assertTrue(oa.isPresent());
    Answer a = oa.get();
    assertEquals(2, a.getQuestion().getId());
  }

  @Test
  void TestJpa11() {
    Optional<Question> oq = this.questionRepository.findById(2);
    assertTrue(oq.isPresent());
    Question q = oq.get();
    List<Answer> answers = q.getAnswers();
    assertEquals(1, answers.size());
    assertEquals("있습니다.", answers.get(0).getContent());
  }

  @Test
  void TestJpa12() {
    Optional<Question> oq = this.questionRepository.findById(2);
    assertTrue(oq.isPresent());
    Question q = oq.get();
    List<Answer> answers = q.getAnswers();
    assertEquals(1, answers.size());
    assertEquals("있습니다.", answers.get(0).getContent());
  }
}

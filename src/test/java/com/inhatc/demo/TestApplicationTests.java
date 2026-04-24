package com.inhatc.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.inhatc.demo.step2.Answer;
import com.inhatc.demo.step2.Question;
import com.inhatc.demo.step3.AnswerRepository;
import com.inhatc.demo.step3.QuestionRepository;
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
@DirtiesContext(classMode = ClassMode.BEFORE_EACH_TEST_METHOD)
public class TestApplicationTests {

  @Autowired
  private QuestionRepository questionRepository;
  @Autowired
  private AnswerRepository answerRepository;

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
  }

  @Test
  void TestJpa2() {
    List<Question> all = this.questionRepository.findAll();
    assertEquals(2, all.size());
    Question q = all.get(0);
    assertEquals("스프링 부트에 대한 질문", q.getSubject());
  }

  @Test
  void TestJpa3() {
    Optional<Question> oq = this.questionRepository.findById(2);
    assertTrue(oq.isPresent());
    assertEquals("수업에 대한 질문", oq.get().getSubject());
  }

  @Test
  void TestJpa4() {
    Question q = this.questionRepository.findBySubject("스프링 부트에 대한 질문");
    assertEquals(1, q.getId());
  }

  @Test
  void TestJpa5() {
    Question q = this.questionRepository.findBySubjectAndContent("수업에 대한 질문", "쉬는 시간은 있나요?");
    assertEquals(2, q.getId());
  }

  @Test
  void TestJpa6() {
    List<Question> qList = this.questionRepository.findBySubjectLike("%질문%");
    assertEquals(2, qList.size());
  }

  @Test
  void TestJpa7() {
    Optional<Question> oq = this.questionRepository.findById(1);
    assertTrue(oq.isPresent());
    Question q = oq.get();
    q.setSubject("질문");
    this.questionRepository.save(q);
  }

  @Test
  void TestJpa8() {
    assertEquals(2, this.questionRepository.count());
    Optional<Question> oq = this.questionRepository.findById(1);
    assertTrue(oq.isPresent());
    Question q = oq.get();
    this.questionRepository.delete(q);
    assertEquals(1, this.questionRepository.count());
  }

  @Test
  void TestJpa9() {
    Optional<Question> oq = this.questionRepository.findById(2);
    assertTrue(oq.isPresent());
    Question q = oq.get();
    Answer a = new Answer();
    a.setContent("있습니다.");
    a.setQuestion(q);
    a.setCreateDate(LocalDateTime.now());
    this.answerRepository.save(a);
  }

}

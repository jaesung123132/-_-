package com.inhatc.demo.step3;

import com.inhatc.demo.step2.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Integer> {
}

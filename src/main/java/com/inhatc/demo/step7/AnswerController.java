package com.inhatc.demo.step7;

import com.inhatc.demo.step2.Question;
import com.inhatc.demo.step5.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/answer")
public class AnswerController {

  private final QuestionService questionService;
  private final AnswerService answerService;

  @PostMapping("/create/{id}")
  public String createAnswer(@PathVariable("id") Integer id, @RequestParam String content) {
    Question question = questionService.getQuestion(id);
    answerService.create(question, content);
    return "redirect:/question/detail/" + id;
  }
}

package com.inhatc.demo.step4;

import com.inhatc.demo.step2.Question;
import com.inhatc.demo.step5.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class QuestionController {

  private final QuestionService questionService;

  @GetMapping("/")
  public String root() {
    return "redirect:/question/list";
  }

  @GetMapping("/question/list")
  public String list(Model model, @RequestParam(required = false) String keyword) {
    List<Question> questionList;
    if (keyword != null && !keyword.isEmpty()) {
      questionList = questionService.search(keyword);
    } else {
      questionList = questionService.getList();
    }
    model.addAttribute("questionList", questionList);
    model.addAttribute("keyword", keyword);
    return "question_list";
  }

  @GetMapping("/question/detail/{id}")
  public String detail(@PathVariable("id") Integer id, Model model) {
    Question question = questionService.getQuestion(id);
    model.addAttribute("question", question);
    return "question_detail";
  }

  @GetMapping("/question/create")
  public String questionCreate() {
    return "question_form";
  }

  @PostMapping("/question/create")
  public String questionCreate(@RequestParam String subject, @RequestParam String content) {
    questionService.create(subject, content);
    return "redirect:/question/list";
  }
}

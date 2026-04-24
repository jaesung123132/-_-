package com.inhatc.demo.step1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
public class baseball {

    @GetMapping("/baseball")
    @ResponseBody
    public String baseball() {

        List<Integer> number = new ArrayList<>();

        for(int i=0; i<10; i++) {
            number.add(i);
        }

        Collections.shuffle(number);

        String result = "";

        for(int i=0; i<4; i++) {
            result += number.get(i);
        }

        return "baseball number : " + result;
    }
}

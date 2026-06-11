package spring_doc_test.spring_doc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class DemoController {
    @GetMapping("/message")
    public String  getMessage(){
        return "hii my name is Deepak";
    }
}

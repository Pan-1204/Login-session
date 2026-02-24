package com.example.lab8.Controller;

import com.example.lab8.Service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


// Bài 1
@Controller
public class MailTestController {

    @Autowired
    MailService mailService;

    @ResponseBody
    @RequestMapping("/mail/test")
    public String test() {
        mailService.send(
                "nguyenphucan120422@gmail.com",
                "Test bài 1",
                "Nếu bạn nhận được mail này thì BÀI 1 ĐÃ XONG"
        );
        return "Đã gửi mail";
    }
}


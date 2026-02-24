package com.example.lab8.Controller;

import com.example.lab8.Service.MailQueueService;
import com.example.lab8.Service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MailQueueTestController {

    @Autowired
    MailQueueService queue;

    @ResponseBody
    @RequestMapping("/mail/queue")
    public String test() {
        queue.add(
                MailService.Mail.builder()
                        .to("nguyenphucan120422@gmail.com")
                        .subject("Mail từ Queue")
                        .body("Đây là mail được gửi sau 5 giây")
                        .build()
        );
        return "Đã đưa mail vào hàng chờ";
    }
}

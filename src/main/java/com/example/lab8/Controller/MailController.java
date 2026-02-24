package com.example.lab8.Controller;

import org.springframework.ui.Model;
import com.example.lab8.Service.MailQueueService;
import com.example.lab8.Service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MailController {

    @Autowired
    MailQueueService queue;

    @GetMapping("/mail/form")
    public String form() {
        return "mail-form";
    }

    @PostMapping("/mail/send")
    public String send(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String body,
            Model model
    ) {
        queue.add(
                MailService.Mail.builder()
                        .to(to)
                        .subject(subject)
                        .body(body)
                        .build()
        );
        model.addAttribute("message", "Đã đưa mail vào hàng chờ");
        return "mail-form";
    }
}


package com.example.lab8.Service;
// Bài 2 và 3
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MailScheduler {

    @Autowired
    MailQueueService queue;

    @Autowired
    MailService mailService;

    @Scheduled(fixedDelay = 5000)
    public void processQueue() {
        if (!queue.isEmpty()) {
            MailService.Mail mail = queue.poll();
            mailService.send(mail);
            System.out.println("Đã gửi mail từ queue");
        }
    }
}


package com.example.lab8.Service;
// Bài 2 và 3
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.springframework.stereotype.Service;

@Service
public class MailQueueService {

    private Queue<MailService.Mail> queue = new ConcurrentLinkedQueue<>();

    public void add(MailService.Mail mail) {
        queue.add(mail);
    }

    public MailService.Mail poll() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}


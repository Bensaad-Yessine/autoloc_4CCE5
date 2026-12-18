package tn.esprit.autolocapi.service;

import org.springframework.stereotype.Service;

@Service
public class DemoService {

    public String slowOperation() throws InterruptedException {
        Thread.sleep(1500);
        return "Demo operation completed";
    }

    public void failingOperation() {
        throw new IllegalStateException("Demo exception for AOP");
    }
}

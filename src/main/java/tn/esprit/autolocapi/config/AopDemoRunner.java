package tn.esprit.autolocapi.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import tn.esprit.autolocapi.service.DemoService;
import tn.esprit.autolocapi.service.IClientService;

@Component
@ConditionalOnProperty(prefix = "autoloc.aop-demo", name = "enabled", havingValue = "true")
public class AopDemoRunner implements CommandLineRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(AopDemoRunner.class);

    private final IClientService clientService;
    private final DemoService demoService;

    public AopDemoRunner(IClientService clientService, DemoService demoService) {
        this.clientService = clientService;
        this.demoService = demoService;
    }

    @Override
    public void run(String... args) throws Exception {
        LOGGER.info("Starting temporary AOP demo");
        clientService.getClientById(1L);

        LOGGER.info("Calling slow demo service method");
        demoService.slowOperation();

        LOGGER.info("Calling failing demo service method");
        try {
            demoService.failingOperation();
        } catch (IllegalStateException ex) {
            LOGGER.info("Caught expected demo exception: {}", ex.getMessage());
        }
    }
}

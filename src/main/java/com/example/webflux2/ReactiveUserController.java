package com.example.webflux2;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
public class ReactiveUserController {

    private final ReactiveUserService reactiveService;



    @GetMapping("/messages")
    public Flux<String> getMessages() {
        return reactiveService.getMessages();
    }
}

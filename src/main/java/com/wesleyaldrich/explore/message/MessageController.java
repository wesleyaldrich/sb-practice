package com.wesleyaldrich.explore.message;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping
    public String root() {
        return "This is the root of message package.";
    }

    @PostMapping("/target/{name}/send")
    public String message(@PathVariable String name, @RequestBody MessageRequest messageRequest) throws Exception {
        return ScopedValue.where(MessageContext.TARGET_NAME, name)
                .call(() -> messageService.send(messageRequest.getContent()));
    }
}

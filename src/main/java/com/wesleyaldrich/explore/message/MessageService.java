package com.wesleyaldrich.explore.message;

import org.springframework.stereotype.Service;

@Service
public class MessageService {

    public String send(String content) {
        return "You said \"" + content + "\" to " + MessageContext.TARGET_NAME.get() + ".";
    }
}

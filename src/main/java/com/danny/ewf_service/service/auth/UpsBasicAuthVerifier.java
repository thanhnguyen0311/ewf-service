package com.danny.ewf_service.service.auth;

import org.springframework.stereotype.Service;

@Service
public class UpsBasicAuthVerifier {
    private final byte[] expected;

    public UpsBasicAuthVerifier(UpsWebhookProperties props) {
        if (props.username() == null || props.password() == null) {
            throw new IllegalStateException("Thiếu ups.webhook.username / ups.webhook.password");
        }
        this.expected = (props.username() + ":" + props.password())
                .getBytes(StandardCharsets.UTF_8);
    }
}

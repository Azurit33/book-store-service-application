package com.epam.rd.autocode.spring.project.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class ClientBlockService {

    private final Set<String> blockedClients =
            ConcurrentHashMap.newKeySet();

    public void block(String email) {
        log.warn("Blocking client: {}", email);
        blockedClients.add(email);
    }

    public void unblock(String email) {
        log.info("Unblocking client: {}", email);
        blockedClients.remove(email);
    }

    public boolean isBlocked(String email) {
        return blockedClients.contains(email);
    }
}

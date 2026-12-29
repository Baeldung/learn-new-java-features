package com.baeldung.lnj.domain.model;

import java.io.Serializable;

public record Task(String code, String name) implements Serializable {

    public static final String DEFAULT_NAME = "DEFAULT";

    public Task {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Code can't be blank");
        }
        if (name == null || name.isBlank()) {
            name = DEFAULT_NAME;
        }
    }

    public Task(String code) {
        this(code, "Default Name");
    }

    public static Task fromCampaign(Campaign campaign) {
        return new Task(campaign.getCode(), campaign.getName());
    }

    public String asLogEntry() {
        return "Task[" + code + "]";
    }
}

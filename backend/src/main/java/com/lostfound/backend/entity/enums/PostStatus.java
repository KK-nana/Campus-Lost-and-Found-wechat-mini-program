package com.lostfound.backend.entity.enums;

public enum PostStatus {
    SEARCHING("寻找中"),
    CONTACTED("已联系"),
    RETURNED("已归还");

    private final String label;

    PostStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean canTransitionTo(PostStatus next) {
        if (next == null) return false;
        if (this == next) return false;
        return switch (this) {
            case SEARCHING -> next == CONTACTED || next == RETURNED;
            case CONTACTED -> next == RETURNED;
            case RETURNED -> false;
        };
    }
}

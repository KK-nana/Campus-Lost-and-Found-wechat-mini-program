package com.lostfound.backend.entity.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PostStatusTest {
    @Test
    void shouldAllowForwardTransitions() {
        assertTrue(PostStatus.SEARCHING.canTransitionTo(PostStatus.CONTACTED));
        assertTrue(PostStatus.SEARCHING.canTransitionTo(PostStatus.RETURNED));
        assertTrue(PostStatus.CONTACTED.canTransitionTo(PostStatus.RETURNED));
    }

    @Test
    void shouldRejectBackwardOrInvalidTransitions() {
        assertFalse(PostStatus.CONTACTED.canTransitionTo(PostStatus.SEARCHING));
        assertFalse(PostStatus.RETURNED.canTransitionTo(PostStatus.SEARCHING));
        assertFalse(PostStatus.RETURNED.canTransitionTo(PostStatus.CONTACTED));
        assertFalse(PostStatus.RETURNED.canTransitionTo(PostStatus.RETURNED));
        assertFalse(PostStatus.SEARCHING.canTransitionTo(null));
    }
}


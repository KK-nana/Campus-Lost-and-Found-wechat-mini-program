package com.lostfound.backend.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TagUtilTest {
    @Test
    void shouldParseJsonArray() {
        List<String> tags = TagUtil.normalizeChineseTags("[\"校园卡\",\"钥匙\",\"校园卡\"]");
        assertEquals(List.of("校园卡", "钥匙"), tags);
    }

    @Test
    void shouldParseCommaSeparated() {
        List<String> tags = TagUtil.normalizeChineseTags("校园卡，钥匙, 黑色钱包");
        assertEquals(List.of("校园卡", "钥匙", "黑色钱包"), tags);
    }
}


package com.lostfound.backend.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TitleUtilTest {
    @Test
    void shouldReturnTitleByScore() {
        assertEquals("新手", TitleUtil.getTitleByScore(0));
        assertEquals("新手", TitleUtil.getTitleByScore(9));
        assertEquals("靠谱同学", TitleUtil.getTitleByScore(10));
        assertEquals("靠谱同学", TitleUtil.getTitleByScore(29));
        assertEquals("诚信达人", TitleUtil.getTitleByScore(30));
        assertEquals("校园楷模", TitleUtil.getTitleByScore(60));
        assertEquals("校园楷模", TitleUtil.getTitleByScore(100));
    }
}


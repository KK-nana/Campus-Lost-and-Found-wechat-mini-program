package com.lostfound.backend.util;

import com.lostfound.backend.constant.TitleConstants;

public final class TitleUtil {
    private TitleUtil() {
    }

    public static String getTitleByScore(int creditScore) {
        if (creditScore >= TitleConstants.TITLE_LEVEL_4_MIN_SCORE) return TitleConstants.TITLE_LEVEL_4;
        if (creditScore >= TitleConstants.TITLE_LEVEL_3_MIN_SCORE) return TitleConstants.TITLE_LEVEL_3;
        if (creditScore >= TitleConstants.TITLE_LEVEL_2_MIN_SCORE) return TitleConstants.TITLE_LEVEL_2;
        return TitleConstants.TITLE_LEVEL_1;
    }
}


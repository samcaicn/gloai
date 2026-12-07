package com.yunke.tts.db.dao;
public abstract class TTSPhraseDao$a {

    public static synthetic Object a(com.yunke.tts.db.dao.TTSPhraseDao p6, long p7, long p9, kotlin.coroutines.c p11, int p12, Object p13)
    {
        if (p13 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        } else {
            if ((p12 & 2) != 0) {
                p9 = System.currentTimeMillis();
            }
            return p6.incrementUseCount(p7, p9, p11);
        }
    }

    public static synthetic Object b(com.yunke.tts.db.dao.TTSPhraseDao p7, long p8, boolean p10, long p11, kotlin.coroutines.c p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateEnabled");
        } else {
            if ((p14 & 4) != 0) {
                p11 = System.currentTimeMillis();
            }
            return p7.updateEnabled(p8, p10, p11, p13);
        }
    }

    public static synthetic Object c(com.yunke.tts.db.dao.TTSPhraseDao p7, long p8, int p10, long p11, kotlin.coroutines.c p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSortOrder");
        } else {
            if ((p14 & 4) != 0) {
                p11 = System.currentTimeMillis();
            }
            return p7.updateSortOrder(p8, p10, p11, p13);
        }
    }
}

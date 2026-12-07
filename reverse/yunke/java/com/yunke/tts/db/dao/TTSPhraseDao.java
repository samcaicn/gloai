package com.yunke.tts.db.dao;
public interface TTSPhraseDao {

    public abstract Object delete(com.yunke.tts.db.table.TTSPhraseEntity p0, kotlin.coroutines.c p1);

    public abstract Object deleteAllCustom(kotlin.coroutines.c p0);

    public abstract Object deleteById(long p0, kotlin.coroutines.c p1);

    public abstract Object exists(String p0, String p1, kotlin.coroutines.c p2);

    public abstract Object findById(long p0, kotlin.coroutines.c p1);

    public abstract Object getAllPrefixes(kotlin.coroutines.c p0);

    public abstract Object getAllPrefixesIncludeDisabled(kotlin.coroutines.c p0);

    public abstract Object getAllSuffixes(kotlin.coroutines.c p0);

    public abstract Object getAllSuffixesIncludeDisabled(kotlin.coroutines.c p0);

    public abstract Object getCount(String p0, kotlin.coroutines.c p1);

    public abstract Object getMaxSortOrder(String p0, kotlin.coroutines.c p1);

    public abstract Object incrementUseCount(long p0, long p1, kotlin.coroutines.c p2);

    public abstract Object insert(com.yunke.tts.db.table.TTSPhraseEntity p0, kotlin.coroutines.c p1);

    public abstract Object insertAll(java.util.List p0, kotlin.coroutines.c p1);

    public abstract kotlinx.coroutines.flow.c observePrefixes();

    public abstract kotlinx.coroutines.flow.c observeSuffixes();

    public abstract Object resetAllUseCounts(kotlin.coroutines.c p0);

    public abstract Object update(com.yunke.tts.db.table.TTSPhraseEntity p0, kotlin.coroutines.c p1);

    public abstract Object updateEnabled(long p0, boolean p1, long p2, kotlin.coroutines.c p3);

    public abstract Object updatePauseDuration(long p0, long p1, long p2, kotlin.coroutines.c p3);

    public abstract Object updateSortOrder(long p0, int p1, long p2, kotlin.coroutines.c p3);
}

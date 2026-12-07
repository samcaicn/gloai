package com.yunke.api.home.model;
public interface LiveScriptDao {

    public abstract Object count(kotlin.coroutines.c p0);

    public abstract Object deleteById(long p0, kotlin.coroutines.c p1);

    public abstract Object getById(long p0, kotlin.coroutines.c p1);

    public abstract Object getPaged(int p0, int p1, kotlin.coroutines.c p2);

    public abstract Object insert(com.yunke.api.home.model.LiveScriptEntity p0, kotlin.coroutines.c p1);

    public abstract Object updateScript(long p0, String p1, String p2, String p3, String p4, String p5, long p6, kotlin.coroutines.c p7);

    public abstract Object updateTime(long p0, long p1, kotlin.coroutines.c p2);
}

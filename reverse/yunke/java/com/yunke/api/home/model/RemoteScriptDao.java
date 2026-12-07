package com.yunke.api.home.model;
public interface RemoteScriptDao {

    public abstract Object deleteByTaskId(String p0, kotlin.coroutines.c p1);

    public abstract Object getByTaskId(String p0, kotlin.coroutines.c p1);

    public abstract Object getByTaskIdAndOrder(String p0, int p1, kotlin.coroutines.c p2);

    public abstract Object getByTaskIdWithOffset(String p0, int p1, kotlin.coroutines.c p2);

    public abstract Object getCountByTaskId(String p0, kotlin.coroutines.c p1);

    public abstract Object insert(com.yunke.api.home.model.RemoteScriptEntity p0, kotlin.coroutines.c p1);

    public abstract Object insertAll(java.util.List p0, kotlin.coroutines.c p1);
}

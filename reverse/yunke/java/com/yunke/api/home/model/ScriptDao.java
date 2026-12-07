package com.yunke.api.home.model;
public interface ScriptDao {

    public abstract Object deleteByGoodsId(long p0, kotlin.coroutines.c p1);

    public abstract Object deleteById(long p0, kotlin.coroutines.c p1);

    public abstract Object deleteByRoomScriptId(long p0, kotlin.coroutines.c p1);

    public abstract Object getAll(kotlin.coroutines.c p0);

    public abstract Object getByGoodsId(long p0, kotlin.coroutines.c p1);

    public abstract Object getByGoodsIdPaged(long p0, int p1, int p2, kotlin.coroutines.c p3);

    public abstract Object getByRoomScriptId(long p0, kotlin.coroutines.c p1);

    public abstract Object getByRoomScriptIdAndGoodsIdPaged(long p0, long p1, int p2, int p3, kotlin.coroutines.c p4);

    public abstract Object getCountByGoodsId(long p0, kotlin.coroutines.c p1);

    public abstract Object getCountByRoomScriptIdAndGoodsId(long p0, long p1, kotlin.coroutines.c p2);

    public abstract Object insert(com.yunke.api.home.model.ScriptEntity p0, kotlin.coroutines.c p1);

    public abstract Object updateContent(long p0, String p1, kotlin.coroutines.c p2);
}

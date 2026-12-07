package com.yunke.api.home.model;
public interface RoomScriptGoodsDao {

    public abstract Object delete(long p0, long p1, kotlin.coroutines.c p2);

    public abstract Object deleteByRoomScriptId(long p0, kotlin.coroutines.c p1);

    public abstract Object getGoodsIdsByRoomScriptId(long p0, kotlin.coroutines.c p1);

    public abstract Object insert(com.yunke.api.home.model.RoomScriptGoodsEntity p0, kotlin.coroutines.c p1);
}

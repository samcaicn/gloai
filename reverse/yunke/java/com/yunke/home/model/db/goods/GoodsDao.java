package com.yunke.home.model.db.goods;
public interface GoodsDao {

    public abstract Object deleteById(long p0, kotlin.coroutines.c p1);

    public abstract Object getAll(kotlin.coroutines.c p0);

    public abstract Object getById(long p0, kotlin.coroutines.c p1);

    public abstract Object getCount(kotlin.coroutines.c p0);

    public abstract Object getPage(int p0, int p1, kotlin.coroutines.c p2);

    public abstract Object insert(com.yunke.home.model.db.goods.GoodsEntity p0, kotlin.coroutines.c p1);
}

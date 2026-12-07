package com.yunke.home.model.db.goods;
 class GoodsDao_Impl$3 implements java.util.concurrent.Callable {
    final synthetic com.yunke.home.model.db.goods.GoodsDao_Impl this$0;
    final synthetic com.yunke.home.model.db.goods.GoodsEntity val$entity;

    public GoodsDao_Impl$3(com.yunke.home.model.db.goods.GoodsDao_Impl p1, com.yunke.home.model.db.goods.GoodsEntity p2)
    {
        this.this$0 = p1;
        this.val$entity = p2;
        return;
    }

    public Long call()
    {
        com.yunke.home.model.db.goods.GoodsDao_Impl.a(this.this$0).beginTransaction();
        try {
            Throwable v0_1 = Long.valueOf(com.yunke.home.model.db.goods.GoodsDao_Impl.c(this.this$0).insertAndReturnId(this.val$entity));
            com.yunke.home.model.db.goods.GoodsDao_Impl.a(this.this$0).setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = com.yunke.home.model.db.goods.GoodsDao_Impl.a(this.this$0);
            v2_2.endTransaction();
            return v0_1;
        } catch (Throwable v0_3) {
            com.yunke.home.model.db.goods.GoodsDao_Impl.a(v2_2.this$0).endTransaction();
            throw v0_3;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}

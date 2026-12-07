package com.yunke.api.home.model;
 class RoomScriptGoodsDao_Impl$4 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.RoomScriptGoodsDao_Impl this$0;
    final synthetic com.yunke.api.home.model.RoomScriptGoodsEntity val$entity;

    public RoomScriptGoodsDao_Impl$4(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p1, com.yunke.api.home.model.RoomScriptGoodsEntity p2)
    {
        this.this$0 = p1;
        this.val$entity = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.l call()
    {
        com.yunke.api.home.model.RoomScriptGoodsDao_Impl.a(this.this$0).beginTransaction();
        try {
            com.yunke.api.home.model.RoomScriptGoodsDao_Impl.b(this.this$0).insert(this.val$entity);
            com.yunke.api.home.model.RoomScriptGoodsDao_Impl.a(this.this$0).setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = com.yunke.api.home.model.RoomScriptGoodsDao_Impl.a(this.this$0);
            v2_2.endTransaction();
            return kotlin.l.a;
        } catch (Throwable v0_3) {
            com.yunke.api.home.model.RoomScriptGoodsDao_Impl.a(v2_2.this$0).endTransaction();
            throw v0_3;
        }
    }
}

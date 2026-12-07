package com.yunke.api.home.model;
 class RemoteScriptDao_Impl$4 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.RemoteScriptDao_Impl this$0;
    final synthetic java.util.List val$entities;

    public RemoteScriptDao_Impl$4(com.yunke.api.home.model.RemoteScriptDao_Impl p1, java.util.List p2)
    {
        this.this$0 = p1;
        this.val$entities = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.l call()
    {
        com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0).beginTransaction();
        try {
            com.yunke.api.home.model.RemoteScriptDao_Impl.b(this.this$0).insert(this.val$entities);
            com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0).setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0);
            v2_2.endTransaction();
            return kotlin.l.a;
        } catch (Throwable v0_3) {
            com.yunke.api.home.model.RemoteScriptDao_Impl.a(v2_2.this$0).endTransaction();
            throw v0_3;
        }
    }
}

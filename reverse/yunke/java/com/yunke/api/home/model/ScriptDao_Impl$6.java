package com.yunke.api.home.model;
 class ScriptDao_Impl$6 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.ScriptDao_Impl this$0;
    final synthetic com.yunke.api.home.model.ScriptEntity val$entity;

    public ScriptDao_Impl$6(com.yunke.api.home.model.ScriptDao_Impl p1, com.yunke.api.home.model.ScriptEntity p2)
    {
        this.this$0 = p1;
        this.val$entity = p2;
        return;
    }

    public Long call()
    {
        com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).beginTransaction();
        try {
            Throwable v0_1 = Long.valueOf(com.yunke.api.home.model.ScriptDao_Impl.b(this.this$0).insertAndReturnId(this.val$entity));
            com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0);
            v2_2.endTransaction();
            return v0_1;
        } catch (Throwable v0_3) {
            com.yunke.api.home.model.ScriptDao_Impl.a(v2_2.this$0).endTransaction();
            throw v0_3;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}

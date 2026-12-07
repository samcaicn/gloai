package com.yunke.api.home.model;
 class LiveScriptDao_Impl$6 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.LiveScriptDao_Impl this$0;
    final synthetic long val$id;

    public LiveScriptDao_Impl$6(com.yunke.api.home.model.LiveScriptDao_Impl p1, long p2)
    {
        this.this$0 = p1;
        this.val$id = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.l call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.api.home.model.LiveScriptDao_Impl.c(this.this$0).acquire();
        v0_2.bindLong(1, this.val$id);
        try {
            com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).setTransactionSuccessful();
            } catch (Throwable v1_4) {
                com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).endTransaction();
                throw v1_4;
            }
            com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).endTransaction();
            this = com.yunke.api.home.model.LiveScriptDao_Impl.c(this.this$0);
            this.release(v0_2);
            return kotlin.l.a;
        } catch (Throwable v1_5) {
            com.yunke.api.home.model.LiveScriptDao_Impl.c(this.this$0).release(v0_2);
            throw v1_5;
        }
    }
}

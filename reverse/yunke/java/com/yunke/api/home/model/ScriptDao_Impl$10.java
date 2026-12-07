package com.yunke.api.home.model;
 class ScriptDao_Impl$10 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.ScriptDao_Impl this$0;
    final synthetic long val$roomScriptId;

    public ScriptDao_Impl$10(com.yunke.api.home.model.ScriptDao_Impl p1, long p2)
    {
        this.this$0 = p1;
        this.val$roomScriptId = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.l call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.api.home.model.ScriptDao_Impl.e(this.this$0).acquire();
        v0_2.bindLong(1, this.val$roomScriptId);
        try {
            com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).setTransactionSuccessful();
            } catch (Throwable v1_4) {
                com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).endTransaction();
                throw v1_4;
            }
            com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).endTransaction();
            this = com.yunke.api.home.model.ScriptDao_Impl.e(this.this$0);
            this.release(v0_2);
            return kotlin.l.a;
        } catch (Throwable v1_5) {
            com.yunke.api.home.model.ScriptDao_Impl.e(this.this$0).release(v0_2);
            throw v1_5;
        }
    }
}

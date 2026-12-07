package com.yunke.api.home.model;
 class ScriptDao_Impl$7 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.ScriptDao_Impl this$0;
    final synthetic String val$content;
    final synthetic long val$id;

    public ScriptDao_Impl$7(com.yunke.api.home.model.ScriptDao_Impl p1, String p2, long p3)
    {
        this.this$0 = p1;
        this.val$content = p2;
        this.val$id = p3;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.l call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.api.home.model.ScriptDao_Impl.f(this.this$0).acquire();
        v0_2.bindString(1, this.val$content);
        v0_2.bindLong(2, this.val$id);
        try {
            com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).setTransactionSuccessful();
            } catch (Throwable v1_5) {
                com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).endTransaction();
                throw v1_5;
            }
            com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0).endTransaction();
            this = com.yunke.api.home.model.ScriptDao_Impl.f(this.this$0);
            this.release(v0_2);
            return kotlin.l.a;
        } catch (Throwable v1_6) {
            com.yunke.api.home.model.ScriptDao_Impl.f(this.this$0).release(v0_2);
            throw v1_6;
        }
    }
}

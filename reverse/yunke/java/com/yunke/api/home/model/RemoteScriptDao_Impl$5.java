package com.yunke.api.home.model;
 class RemoteScriptDao_Impl$5 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.RemoteScriptDao_Impl this$0;
    final synthetic String val$taskId;

    public RemoteScriptDao_Impl$5(com.yunke.api.home.model.RemoteScriptDao_Impl p1, String p2)
    {
        this.this$0 = p1;
        this.val$taskId = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.l call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.api.home.model.RemoteScriptDao_Impl.c(this.this$0).acquire();
        v0_2.bindString(1, this.val$taskId);
        try {
            com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0).beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0).setTransactionSuccessful();
            } catch (Throwable v1_4) {
                com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0).endTransaction();
                throw v1_4;
            }
            com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0).endTransaction();
            this = com.yunke.api.home.model.RemoteScriptDao_Impl.c(this.this$0);
            this.release(v0_2);
            return kotlin.l.a;
        } catch (Throwable v1_5) {
            com.yunke.api.home.model.RemoteScriptDao_Impl.c(this.this$0).release(v0_2);
            throw v1_5;
        }
    }
}

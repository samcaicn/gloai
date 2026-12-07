package com.yunke.api.home.model;
 class LiveScriptDao_Impl$8 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.LiveScriptDao_Impl this$0;
    final synthetic long val$id;
    final synthetic String val$name;
    final synthetic String val$speakerId;
    final synthetic String val$speakerName;
    final synthetic String val$speakerResourceId;
    final synthetic String val$speakerVersion;
    final synthetic long val$updateTime;

    public LiveScriptDao_Impl$8(com.yunke.api.home.model.LiveScriptDao_Impl p1, String p2, String p3, String p4, String p5, String p6, long p7, long p9)
    {
        this.this$0 = p1;
        this.val$name = p2;
        this.val$speakerId = p3;
        this.val$speakerName = p4;
        this.val$speakerVersion = p5;
        this.val$speakerResourceId = p6;
        this.val$updateTime = p7;
        this.val$id = p9;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.l call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.api.home.model.LiveScriptDao_Impl.d(this.this$0).acquire();
        v0_2.bindString(1, this.val$name);
        v0_2.bindString(2, this.val$speakerId);
        v0_2.bindString(3, this.val$speakerName);
        Throwable v1_1 = this.val$speakerVersion;
        if (v1_1 != null) {
            v0_2.bindString(4, v1_1);
        } else {
            v0_2.bindNull(4);
        }
        Throwable v1_2 = this.val$speakerResourceId;
        if (v1_2 != null) {
            v0_2.bindString(5, v1_2);
        } else {
            v0_2.bindNull(5);
        }
        v0_2.bindLong(6, this.val$updateTime);
        v0_2.bindLong(7, this.val$id);
        try {
            com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).setTransactionSuccessful();
            } catch (Throwable v1_10) {
                com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).endTransaction();
                throw v1_10;
            }
            com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0).endTransaction();
            this = com.yunke.api.home.model.LiveScriptDao_Impl.d(this.this$0);
            this.release(v0_2);
            return kotlin.l.a;
        } catch (Throwable v1_12) {
            com.yunke.api.home.model.LiveScriptDao_Impl.d(this.this$0).release(v0_2);
            throw v1_12;
        }
    }
}

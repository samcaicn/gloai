package com.yunke.helper.utils;
public final class CrashLogUploadSyncManager$pushLogFile$1 extends com.yunke.net.a {
    final synthetic java.io.File a;
    final synthetic android.content.Context b;
    final synthetic String c;

    CrashLogUploadSyncManager$pushLogFile$1(java.io.File p1, android.content.Context p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        com.blankj.utilcode.util.h0.o(this.a);
        com.yunke.repository.db.AppDB.Companion.get(this.b).getCrashLogUploadDao().markUploadFailure(this.c);
        String v3_1 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_3 = new StringBuilder();
        v0_3.append("----上传日志失败---onError--");
        v0_3.append(v3_1);
        com.yunke.util.j.c("CrashLogUploadSyncManager", v0_3.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        com.blankj.utilcode.util.h0.o(this.a);
        com.yunke.repository.db.dao.CrashLogUploadDao v3_5 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_6 = new StringBuilder();
        v0_6.append("----上传日志成功---");
        v0_6.append(v3_5);
        com.yunke.util.j.c("CrashLogUploadSyncManager", v0_6.toString());
        com.yunke.repository.db.AppDB.Companion.get(this.b).getCrashLogUploadDao().markUploadSuccessIfExists(this.c, 0);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.blankj.utilcode.util.h0.o(this.a);
        com.yunke.repository.db.AppDB.Companion.get(this.b).getCrashLogUploadDao().markUploadFailure(this.c);
        String v2_3 = p3.getMessage();
        String v3_2 = new StringBuilder();
        v3_2.append("----上传日志失败---onFailure--");
        v3_2.append(v2_3);
        com.yunke.util.j.c("CrashLogUploadSyncManager", v3_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}

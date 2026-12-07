package com.yunke.helper.autoTask;
public final synthetic class i implements java.lang.Runnable {
    public final synthetic java.util.List a;
    public final synthetic com.yunke.repository.db.dao.PendingTasksDao b;
    public final synthetic String c;
    public final synthetic java.util.List d;
    public final synthetic java.util.List e;
    public final synthetic kotlin.jvm.internal.Ref$IntRef f;

    public synthetic i(java.util.List p1, com.yunke.repository.db.dao.PendingTasksDao p2, String p3, java.util.List p4, java.util.List p5, kotlin.jvm.internal.Ref$IntRef p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager$a.a(this.a, this.b, this.c, this.d, this.e, this.f);
        return;
    }
}

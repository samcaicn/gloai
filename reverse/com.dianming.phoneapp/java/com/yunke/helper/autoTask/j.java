package com.yunke.helper.autoTask;
public final synthetic class j implements java.lang.Runnable {
    public final synthetic java.util.List a;
    public final synthetic com.yunke.repository.db.dao.PendingTasksDao b;
    public final synthetic String c;
    public final synthetic java.util.List d;
    public final synthetic kotlin.jvm.internal.Ref$IntRef e;

    public synthetic j(java.util.List p1, com.yunke.repository.db.dao.PendingTasksDao p2, String p3, java.util.List p4, kotlin.jvm.internal.Ref$IntRef p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager$f.a(this.a, this.b, this.c, this.d, this.e);
        return;
    }
}

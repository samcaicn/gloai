package com.yunke.home.business.download;
public final class TaskDownloadManager {
    public final j4.a a;
    public final j4.a b;
    public kotlinx.coroutines.u1 c;
    public kotlinx.coroutines.u1 d;
    public final java.util.concurrent.atomic.AtomicBoolean e;
    public final kotlin.c f;

    public TaskDownloadManager(j4.a p2, j4.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "isLivingProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "isPreparingProvider");
        this.a = p2;
        this.b = p3;
        this.e = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.f = kotlin.d.a(com.yunke.home.business.download.TaskDownloadManager$autoDownloadModel$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.business.download.AutoDownloadModel a(com.yunke.home.business.download.TaskDownloadManager p0)
    {
        return p0.c();
    }

    public static final synthetic void b(com.yunke.home.business.download.TaskDownloadManager p0)
    {
        p0.f();
        return;
    }

    public final com.yunke.home.business.download.AutoDownloadModel c()
    {
        return ((com.yunke.home.business.download.AutoDownloadModel) this.f.getValue());
    }

    public final void d(com.yunke.api.live.model.CurrentTaskResponse p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "currentTaskResponse");
        this.c().f(p2);
        return;
    }

    public final void e()
    {
        if (this.e.compareAndSet(0, 1)) {
            kotlinx.coroutines.u1 v0_3 = this.c;
            if (v0_3 != null) {
                kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
            }
            this.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.business.download.TaskDownloadManager$start$1(this, 0), 3, 0);
        }
        return;
    }

    public final void f()
    {
        kotlinx.coroutines.u1 v0_0 = this.d;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        if ((!((Boolean) this.a.invoke()).booleanValue()) && (!((Boolean) this.b.invoke()).booleanValue())) {
            this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.home.business.download.TaskDownloadManager$startAutoDownload$1(this, 0), 3, 0);
        }
        return;
    }
}

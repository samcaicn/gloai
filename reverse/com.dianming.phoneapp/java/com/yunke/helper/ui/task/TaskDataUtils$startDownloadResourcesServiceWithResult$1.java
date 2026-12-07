package com.yunke.helper.ui.task;
public final class TaskDataUtils$startDownloadResourcesServiceWithResult$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function0 b;

    TaskDataUtils$startDownloadResourcesServiceWithResult$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p1)
    {
        com.yunke.helper.util.f.a("下载失败!");
        this.b.invoke();
        return;
    }

    public void b(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        this.a.invoke(p2);
        return;
    }
}

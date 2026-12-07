package com.yunke.helper.newScript.dy;
public final class TiktokSelectPublishScript$downloadCover$success$1$1$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    TiktokSelectPublishScript$downloadCover$success$1$1$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        Object v0_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("封面下载失败：");
        v1_1.append(p4);
        com.yunke.util.j.c(v0_3, v1_1.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }

    public void b(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
        }
        return;
    }
}

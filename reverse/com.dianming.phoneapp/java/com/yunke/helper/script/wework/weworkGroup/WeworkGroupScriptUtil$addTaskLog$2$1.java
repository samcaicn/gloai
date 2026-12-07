package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkGroupScriptUtil$addTaskLog$2$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    WeworkGroupScriptUtil$addTaskLog$2$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        Object v0_1 = com.yunke.helper.script.Script.a.n();
        kotlinx.coroutines.CancellableContinuation v4_5 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("---onError---");
        v1_2.append(v4_5);
        com.yunke.util.j.c(v0_1, v1_2.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p5)
    {
        kotlinx.coroutines.CancellableContinuation v0_4 = com.yunke.helper.script.Script.a.n();
        kotlin.Result$Companion v1_2 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("---onSuccess---");
        v2_1.append(v1_2);
        com.yunke.util.j.c(v0_4, v2_1.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(p5));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---onFailure---");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}

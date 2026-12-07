package com.yunke.helper.utils;
public final class CallAwaitKt$awaitViaCB$2$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;
    final synthetic kotlin.jvm.functions.Function2 b;

    CallAwaitKt$awaitViaCB$2$1(kotlinx.coroutines.CancellableContinuation p1, kotlin.jvm.functions.Function2 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        if (this.a.isActive()) {
            this.b.invoke(p3, this.a);
        }
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(p3));
        }
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "failMessage");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(new java.io.IOException(p3))));
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}

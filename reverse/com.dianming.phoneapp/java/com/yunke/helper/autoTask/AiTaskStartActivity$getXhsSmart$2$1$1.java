package com.yunke.helper.autoTask;
public final class AiTaskStartActivity$getXhsSmart$2$1$1 extends com.yunke.net.a {
    final synthetic kotlin.coroutines.Continuation a;

    AiTaskStartActivity$getXhsSmart$2$1$1(kotlin.coroutines.Continuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.resumeWith(kotlin.Result.constructor-impl(Integer.valueOf(3)));
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        Object v3_1;
        if (p3 == null) {
            v3_1 = 3;
        } else {
            v3_1 = 1;
        }
        this.a.resumeWith(kotlin.Result.constructor-impl(Integer.valueOf(v3_1)));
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
        this.a.resumeWith(kotlin.Result.constructor-impl(Integer.valueOf(3)));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}

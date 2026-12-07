package com.yunke.helper.utils;
final class CallAwaitKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.utils.CallAwaitKt$a a;

    static CallAwaitKt$a()
    {
        com.yunke.helper.utils.CallAwaitKt$a.a = new com.yunke.helper.utils.CallAwaitKt$a();
        return;
    }

    CallAwaitKt$a()
    {
        super(2);
        return;
    }

    public final void a(com.yunke.entity.YunkeStatusEntity p2, kotlin.coroutines.Continuation p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "cont");
        p3.resumeWith(kotlin.Result.constructor-impl(p2));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1), ((kotlin.coroutines.Continuation) p2));
        return kotlin.Unit.INSTANCE;
    }
}

package com.yunke.helper.utils;
final class CallAwaitKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.utils.CallAwaitKt$b a;

    static CallAwaitKt$b()
    {
        com.yunke.helper.utils.CallAwaitKt$b.a = new com.yunke.helper.utils.CallAwaitKt$b();
        return;
    }

    CallAwaitKt$b()
    {
        super(2);
        return;
    }

    public final void a(com.yunke.entity.YunkeStatusEntity p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "cont");
        Object v4_4 = p4.getCode();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("业务失败: ");
        v1_1.append(v4_4);
        p5.resumeWith(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(new IllegalStateException(v1_1.toString()))));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1), ((kotlin.coroutines.Continuation) p2));
        return kotlin.Unit.INSTANCE;
    }
}

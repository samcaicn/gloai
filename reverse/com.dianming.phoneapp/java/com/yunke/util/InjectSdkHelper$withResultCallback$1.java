package com.yunke.util;
public final class InjectSdkHelper$withResultCallback$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.util.InjectSdkHelper$ActionResultCallback a;

    public InjectSdkHelper$withResultCallback$1(com.yunke.util.InjectSdkHelper$ActionResultCallback p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        this.a.a(p2, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.util.InjectSdkHelper$InjectActionResult) p2));
        return kotlin.Unit.INSTANCE;
    }
}

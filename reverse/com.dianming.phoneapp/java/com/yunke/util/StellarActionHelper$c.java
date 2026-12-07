package com.yunke.util;
final synthetic class StellarActionHelper$c extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2 {

    StellarActionHelper$c(Object p8)
    {
        super(2, p8, com.yunke.util.InjectSdkHelper$ActionResultCallback, "onResult", "onResult(Ljava/lang/String;Lcom/yunke/util/InjectSdkHelper$InjectActionResult;)V", 0);
        return;
    }

    public final void a(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        ((com.yunke.util.InjectSdkHelper$ActionResultCallback) this.receiver).a(p2, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.util.InjectSdkHelper$InjectActionResult) p2));
        return kotlin.Unit.INSTANCE;
    }
}

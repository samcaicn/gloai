package com.yunke.helper.autoTask;
final class AiOpenUtil$b$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.io.File a;

    AiOpenUtil$b$b(java.io.File p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(java.io.File p2)
    {
        Boolean v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p2, this.a)) || (!p2.isDirectory())) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        return Boolean.valueOf(v2_1);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((java.io.File) p1));
    }
}

package com.yunke.service;
final class DownloadResourcesService$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic long a;

    DownloadResourcesService$a(long p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(java.io.File p5)
    {
        Boolean v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "it");
        if ((!p5.isFile()) || (p5.lastModified() >= this.a)) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        return Boolean.valueOf(v5_1);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((java.io.File) p1));
    }
}

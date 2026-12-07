package com.yunke.util;
final class WechatFileUtil$a$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.util.WechatFileUtil$FileType a;
    final synthetic long b;

    WechatFileUtil$a$a(com.yunke.util.WechatFileUtil$FileType p1, long p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final Boolean a(java.io.File p5)
    {
        if ((!p5.isFile()) || (!p5.canRead())) {
            int v5_2 = 0;
        } else {
            String v1 = p5.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "file.name");
            if ((!com.yunke.util.WechatFileUtil.f(com.yunke.util.WechatFileUtil.a, v1, this.a)) || ((this.b - p5.lastModified()) > 30000)) {
            } else {
                v5_2 = 1;
            }
        }
        return Boolean.valueOf(v5_2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((java.io.File) p1));
    }
}

package com.yunke.helper.compose.components;
final class GlideCircleAvatarKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic float b;
    final synthetic androidx.compose.ui.Modifier c;
    final synthetic int d;
    final synthetic float e;
    final synthetic long f;
    final synthetic int g;
    final synthetic int h;

    GlideCircleAvatarKt$c(String p1, float p2, androidx.compose.ui.Modifier p3, int p4, float p5, long p6, int p8, int p9)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p8;
        this.h = p9;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p11, int p12)
    {
        com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(this.a, this.b, this.c, this.d, this.e, this.f, p11, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.g | 1)), this.h);
        return;
    }
}

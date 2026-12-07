package com.yunke.helper.ui.voice;
public final class VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic java.util.List b;

    public VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$3(kotlin.jvm.functions.Function1 p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final Object invoke(int p3)
    {
        return this.a.invoke(this.b.get(p3));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Number) p1).intValue());
    }
}

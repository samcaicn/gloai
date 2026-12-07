package com.yunke.helper.ui.voice;
final class VoiceListScreenKt$VoiceListScreen$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.voice.VoiceListState a;
    final synthetic boolean b;
    final synthetic String c;
    final synthetic boolean d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic kotlin.jvm.functions.Function1 i;
    final synthetic int j;
    final synthetic int k;

    VoiceListScreenKt$VoiceListScreen$6(com.yunke.helper.ui.voice.VoiceListState p1, boolean p2, String p3, boolean p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function1 p9, int p10, int p11)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p15)
    {
        int v13_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "$this$LazyColumn");
        String v2_1 = ((com.yunke.helper.ui.voice.VoiceListState$Content) this.a).f();
        int v0_8 = com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6$1.a;
        int v3_2 = this.c;
        kotlin.jvm.functions.Function3 v4_1 = this.d;
        int v5_1 = this.e;
        int v6_0 = this.f;
        androidx.compose.foundation.lazy.LazyListScope v7_0 = this.g;
        String v8_0 = this.h;
        int v9_0 = this.i;
        kotlin.jvm.functions.Function3 v10_0 = this.j;
        int v11_0 = this.k;
        int v12_0 = v2_1.size();
        if (v0_8 == 0) {
            v13_0 = 0;
        } else {
            v13_0 = new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$2(v0_8, v2_1);
        }
        p15.items(v12_0, v13_0, new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$3(com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$1.a, v2_1), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-632812321, 1, new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$4(v2_1, v3_2, v4_1, v5_1, v6_0, v7_0, v8_0, v9_0, v10_0, v11_0)));
        if (!this.b) {
            if ((((com.yunke.helper.ui.voice.VoiceListState$Content) this.a).e()) && (((com.yunke.helper.ui.voice.VoiceListState$Content) this.a).f().size() > 5)) {
                androidx.compose.foundation.lazy.LazyListScope.item$default(p15, "end_footer", 0, com.yunke.helper.ui.voice.ComposableSingletons$VoiceListScreenKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), 2, 0);
            }
            return;
        } else {
            androidx.compose.foundation.lazy.LazyListScope.item$default(p15, "loading_footer", 0, com.yunke.helper.ui.voice.ComposableSingletons$VoiceListScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), 2, 0);
            return;
        }
    }
}

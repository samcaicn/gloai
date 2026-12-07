package com.yunke.helper.ui.voice;
public final class VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic String b;
    final synthetic boolean c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic int i;
    final synthetic int j;

    public VoiceListScreenKt$VoiceListScreen$6$invoke$$inlined$items$default$4(java.util.List p1, String p2, boolean p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8, int p9, int p10)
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
        super(4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((Number) p2).intValue(), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p13, int p14, androidx.compose.runtime.Composer p15, int p16)
    {
        boolean v13_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$items");
        if ((p16 & 14) != 0) {
            v13_1 = p16;
        } else {
            boolean v13_11;
            if (!p15.changed(p13)) {
                v13_11 = 2;
            } else {
                v13_11 = 4;
            }
            v13_1 = (p16 | v13_11);
        }
        if ((p16 & 112) == 0) {
            com.yunke.helper.ui.voice.VoiceUiModel v0_3;
            if (!p15.changed(p14)) {
                v0_3 = 16;
            } else {
                v0_3 = 32;
            }
            v13_1 |= v0_3;
        }
        if (((v13_1 & 731) == 146) && (p15.getSkipping())) {
            p15.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-632812321, v13_1, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
            }
            com.yunke.helper.ui.voice.VoiceUiModel v0_10 = ((com.yunke.helper.ui.voice.VoiceUiModel) this.a.get(p14));
            boolean v13_5 = this.i;
            com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRow(v0_10, kotlin.jvm.internal.Intrinsics.areEqual(this.b, v0_10.q()), this.c, this.d, this.e, this.f, this.g, this.h, 0, p15, ((((v13_5 >> 9) & 3670016) | (((v13_5 >> 9) & 458752) | 384)) | ((this.j << 21) & 29360128)), 256);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

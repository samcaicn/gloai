package com.yunke.helper.ui.voice;
final class VoiceGroupScreenKt$VoiceGroupContent$1$2$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.compose.foundation.pager.PagerState a;
    final synthetic com.yunke.helper.ui.voice.VoiceTab[] b;

    VoiceGroupScreenKt$VoiceGroupContent$1$2$2(androidx.compose.foundation.pager.PagerState p1, com.yunke.helper.ui.voice.VoiceTab[] p2)
    {
        this.a = p1;
        this.b = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.BoxWithConstraintsScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope p18, androidx.compose.runtime.Composer p19, int p20)
    {
        androidx.compose.ui.Modifier v4_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$this$BoxWithConstraints");
        if ((p20 & 14) != 0) {
            v4_6 = p20;
        } else {
            androidx.compose.ui.Modifier v4_5;
            if (!p19.changed(p18)) {
                v4_5 = 2;
            } else {
                v4_5 = 4;
            }
            v4_6 = (v4_5 | p20);
        }
        if (((v4_6 & 91) == 18) && (p19.getSkipping())) {
            p19.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-482598985, p20, -1, "com.yunke.helper.ui.voice.VoiceGroupContent.<anonymous>.<anonymous>.<anonymous> (VoiceGroupScreen.kt:165)");
            }
            float v6_11;
            int v3_12 = ((androidx.compose.ui.unit.Density) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl((p18.getMaxWidth-D9Ej5fM() / ((float) p18.length))));
            androidx.compose.ui.Modifier v4_19 = ((androidx.compose.ui.unit.Density) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$getIndicatorWidth$p());
            if (this.a.getCurrentPageOffsetFraction() < 0) {
                v6_11 = (this.a.getCurrentPage() - 1);
            } else {
                v6_11 = (this.a.getCurrentPage() + 1);
            }
            int v9_6 = ((((float) this.a.getCurrentPage()) + 1056964608) * v3_12);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(p18.align(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.Alignment.Companion.getBottomStart()), 0, 0, 0, com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$getIndicatorBottomPadding$p(), 7, 0), ((androidx.compose.ui.unit.Density) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(((v9_6 + ((((((float) v6_11) + 1056964608) * v3_12) - v9_6) * Math.abs(this.a.getCurrentPageOffsetFraction()))) - (v4_19 / ((float) 2)))), 0, 2, 0), com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$getIndicatorWidth$p(), com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$getIndicatorHeight$p()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$getIndicatorRadius$p())), com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$getIndicatorGreen$p(), 0, 2, 0), p19, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

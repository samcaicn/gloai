package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingHintBubbleKt {

    public static final void HostingHintBubble(boolean p19, String p20, kotlin.jvm.functions.Function0 p21, androidx.compose.runtime.Composer p22, int p23)
    {
        androidx.compose.ui.window.PopupProperties v4_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "onDismiss");
        androidx.compose.runtime.Composer v6 = p22.startRestartGroup(-1355836503);
        if ((p23 & 14) != 0) {
            v4_6 = p23;
        } else {
            androidx.compose.ui.window.PopupProperties v4_8;
            if (!v6.changed(p19)) {
                v4_8 = 2;
            } else {
                v4_8 = 4;
            }
            v4_6 = (v4_8 | p23);
        }
        if ((p23 & 112) == 0) {
            androidx.compose.runtime.internal.ComposableLambda v5_2;
            if (!v6.changed(p20)) {
                v5_2 = 16;
            } else {
                v5_2 = 32;
            }
            v4_6 |= v5_2;
        }
        if ((p23 & 896) == 0) {
            androidx.compose.runtime.internal.ComposableLambda v5_5;
            if (!v6.changedInstance(p21)) {
                v5_5 = 128;
            } else {
                v5_5 = 256;
            }
            v4_6 |= v5_5;
        }
        if (((v4_6 & 731) == 146) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
            boolean v2_1 = v6.endRestartGroup();
            if (v2_1) {
                v2_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingHintBubbleKt$HostingHintBubble$3(p19, p20, p21, p23));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1355836503, v4_6, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingHintBubble (HostingHintBubble.kt:44)");
            }
            if (p19) {
                boolean v2_7 = ((androidx.compose.ui.unit.Density) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                v6.startReplaceableGroup(1157296644);
                androidx.compose.runtime.internal.ComposableLambda v5_11 = v6.changed(v2_7);
                int v7_3 = v6.rememberedValue();
                if ((v5_11 != null) || (v7_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    androidx.compose.runtime.internal.ComposableLambda v5_14 = com.yunke.helper.compose.theme.AppDimensions.a;
                    v7_3 = new com.yunke.helper.ui.newMain.aiHosting.components.HintBubblePositionProvider(v2_7.roundToPx-0680j_4(v5_14.W0()), v2_7.roundToPx-0680j_4(v5_14.b1()));
                    v6.updateRememberedValue(v7_3);
                }
                v6.endReplaceableGroup();
                androidx.compose.ui.window.AndroidPopup_androidKt.Popup(((com.yunke.helper.ui.newMain.aiHosting.components.HintBubblePositionProvider) v7_3), p21, new androidx.compose.ui.window.PopupProperties(1, 0, 0, 0, 0, 0, 62, 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6, -1472569269, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingHintBubbleKt$HostingHintBubble$2(p21, v4_6, p20)), v6, (((v4_6 >> 3) & 112) | 3456), 0);
                if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                } else {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                boolean v2_3 = v6.endRestartGroup();
                if (v2_3) {
                    v2_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingHintBubbleKt$HostingHintBubble$1(p19, p20, p21, p23));
                    return;
                }
            }
        }
        return;
    }
}

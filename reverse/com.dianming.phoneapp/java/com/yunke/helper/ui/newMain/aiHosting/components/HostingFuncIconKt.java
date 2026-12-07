package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingFuncIconKt {

    public static final void HostingFuncIcon-DzVHIIc(String p12, float p13, androidx.compose.ui.Modifier p14, int p15, androidx.compose.runtime.Composer p16, int p17, int p18)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$2$1 v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "url");
        androidx.compose.runtime.Composer v9 = p16.startRestartGroup(897992019);
        if ((p18 & 1) == 0) {
            if ((p17 & 14) != 0) {
                v1_2 = p17;
            } else {
                com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$2$1 v1_9;
                if (!v9.changed(p12)) {
                    v1_9 = 2;
                } else {
                    v1_9 = 4;
                }
                v1_2 = (v1_9 | p17);
            }
        } else {
            v1_2 = (p17 | 6);
        }
        if ((p18 & 2) == 0) {
            if ((p17 & 112) == 0) {
                com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$1$1 v2_6;
                if (!v9.changed(p13)) {
                    v2_6 = 16;
                } else {
                    v2_6 = 32;
                }
                v1_2 |= v2_6;
            }
        } else {
            v1_2 |= 48;
        }
        com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$1$1 v2_7 = (p18 & 4);
        if (v2_7 == null) {
            if ((p17 & 896) == 0) {
                int v3_3;
                if (!v9.changed(p14)) {
                    v3_3 = 128;
                } else {
                    v3_3 = 256;
                }
                v1_2 |= v3_3;
            }
        } else {
            v1_2 |= 384;
        }
        if ((p17 & 7168) == 0) {
            if (((p18 & 8) != 0) || (!v9.changed(p15))) {
                int v4_2 = 1024;
            } else {
                v4_2 = 2048;
            }
            v1_2 |= v4_2;
        }
        if (((v1_2 & 5851) == 1170) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
            int v4_0 = p15;
        } else {
            int v3_6;
            v9.startDefaults();
            if (((p17 & 1) != 0) && (!v9.getDefaultsInvalid())) {
                v9.skipToGroupEnd();
                if ((p18 & 8) == 0) {
                    v3_6 = p15;
                } else {
                    v1_2 &= -7169;
                }
            } else {
                if (v2_7 != null) {
                    p14 = androidx.compose.ui.Modifier.Companion;
                }
                if ((p18 & 8) == 0) {
                } else {
                    v1_2 &= -7169;
                    v3_6 = 2131231988;
                }
            }
            v9.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(897992019, v1_2, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIcon (HostingFuncIcon.kt:17)");
            }
            boolean v0_14 = ((int) ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(p13));
            androidx.compose.ui.Modifier v7 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(p14, p13);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$2$1 v1_13 = Integer.valueOf(v0_14);
            v9.startReplaceableGroup(1157296644);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$2$1 v1_14 = v9.changed(v1_13);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$1$1 v2_0 = v9.rememberedValue();
            if ((v1_14 != null) || (v2_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v2_0 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$1$1(v0_14);
                v9.updateRememberedValue(v2_0);
            }
            v9.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v6_1 = ((kotlin.jvm.functions.Function1) v2_0);
            boolean v0_1 = Integer.valueOf(v3_6);
            v9.startReplaceableGroup(511388516);
            boolean v0_3 = (v9.changed(v0_1) | v9.changed(p12));
            com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$2$1 v1_5 = v9.rememberedValue();
            if ((v0_3) || (v1_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v1_5 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$2$1(p12, v3_6);
                v9.updateRememberedValue(v1_5);
            }
            v9.endReplaceableGroup();
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(v6_1, v7, ((kotlin.jvm.functions.Function1) v1_5), v9, 0, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_0 = v3_6;
        }
        androidx.compose.runtime.ScopeUpdateScope v14_1 = v9.endRestartGroup();
        if (v14_1 != null) {
            v14_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt$HostingFuncIcon$3(p12, p13, p14, v4_0, p17, p18));
            return;
        } else {
            return;
        }
    }
}

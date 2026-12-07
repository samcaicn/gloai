package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingGradientButtonKt {

    public static final void HostingGradientButton(String p57, kotlin.jvm.functions.Function0 p58, androidx.compose.ui.Modifier p59, boolean p60, androidx.compose.runtime.Composer p61, int p62, int p63)
    {
        boolean v4_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "onClick");
        androidx.compose.runtime.Composer v9_0 = p61.startRestartGroup(-1206198568);
        if ((p63 & 1) == 0) {
            if ((p62 & 14) != 0) {
                v4_6 = p62;
            } else {
                boolean v4_11;
                if (!v9_0.changed(p57)) {
                    v4_11 = 2;
                } else {
                    v4_11 = 4;
                }
                v4_6 = (v4_11 | p62);
            }
        } else {
            v4_6 = (p62 | 6);
        }
        if ((p63 & 2) == 0) {
            if ((p62 & 112) == 0) {
                int v6_13;
                if (!v9_0.changedInstance(p58)) {
                    v6_13 = 16;
                } else {
                    v6_13 = 32;
                }
                v4_6 |= v6_13;
            }
        } else {
            v4_6 |= 48;
        }
        androidx.compose.ui.text.font.FontWeight v7_7;
        int v6_14 = (p63 & 4);
        if (v6_14 == 0) {
            if ((p62 & 896) != 0) {
                v7_7 = p59;
            } else {
                int v8_6;
                v7_7 = p59;
                if (!v9_0.changed(p59)) {
                    v8_6 = 128;
                } else {
                    v8_6 = 256;
                }
                v4_6 |= v8_6;
            }
        } else {
            v4_6 |= 384;
        }
        int v10_9;
        int v8_7 = (p63 & 8);
        if (v8_7 == 0) {
            if ((p62 & 7168) != 0) {
                v10_9 = p60;
            } else {
                int v11_7;
                v10_9 = p60;
                if (!v9_0.changed(p60)) {
                    v11_7 = 1024;
                } else {
                    v11_7 = 2048;
                }
                v4_6 |= v11_7;
            }
        } else {
            v4_6 |= 3072;
        }
        int v14 = v4_6;
        if (((v14 & 5851) == 1170) && (v9_0.getSkipping())) {
            v9_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_11 = v7_7;
            boolean v4_14 = v10_9;
        } else {
            int v15_1;
            if (v6_14 == 0) {
                v15_1 = v7_7;
            } else {
                v15_1 = androidx.compose.ui.Modifier.Companion;
            }
            androidx.compose.ui.text.font.FontWeight v7_8;
            if (v8_7 == 0) {
                v7_8 = v10_9;
            } else {
                v7_8 = 1;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1206198568, v14, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButton (HostingGradientButton.kt:35)");
            }
            v9_0.startReplaceableGroup(-492369756);
            androidx.compose.ui.Modifier v3_16 = v9_0.rememberedValue();
            if (v3_16 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v9_0.updateRememberedValue(p58);
                v3_16 = p58;
            }
            v9_0.endReplaceableGroup();
            int v8_10 = ((kotlin.jvm.functions.Function0) v3_16);
            androidx.compose.ui.Modifier v3_0 = androidx.compose.ui.Alignment.Companion.getCenter();
            boolean v4_3 = com.yunke.helper.compose.components.ThrottleClickableKt.throttleClickable(androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_1, 0, 1, 0), 1088912711, 0, 2, 0), 0, v7_8, v8_10, v9_0, (((v14 >> 3) & 896) | 3072), 1);
            boolean v25 = v7_8;
            v9_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v3_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_0, 0, v9_0, 6);
            v9_0.startReplaceableGroup(-1323940314);
            int v5_9 = ((androidx.compose.ui.unit.Density) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_4 = ((androidx.compose.ui.unit.LayoutDirection) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.font.FontWeight v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_2 = v8_0.getConstructor();
            boolean v4_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_3);
            if (v9_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_0.startReusableNode();
            if (!v9_0.getInserting()) {
                v9_0.useNode();
            } else {
                v9_0.createNode(v10_2);
            }
            v9_0.disableReusing();
            int v10_3 = androidx.compose.runtime.Updater.constructor-impl(v9_0);
            androidx.compose.runtime.Updater.set-impl(v10_3, v3_1, v8_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_3, v5_9, v8_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_3, v6_4, v8_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_3, v7_2, v8_0.getSetViewConfiguration());
            v9_0.enableReusing();
            v4_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_0)), v9_0, Integer.valueOf(0));
            v9_0.startReplaceableGroup(2058660585);
            int v11_4 = v9_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230860, v9_0, 0), 0, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.matchParentSize(androidx.compose.ui.Modifier.Companion), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v11_4, 24632, 104);
            androidx.compose.runtime.Composer v21 = v11_4;
            androidx.compose.ui.Modifier v26_2 = v15_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p57, 0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), com.yunke.helper.compose.theme.AppDimensions.a.Y5(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v21, ((v14 & 14) | 200064), 0, 65490);
            v9_0 = v21;
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_14 = v25;
            v3_11 = v26_2;
        }
        androidx.compose.ui.text.font.FontWeight v7_5 = v9_0.endRestartGroup();
        if (v7_5 != null) {
            v7_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt$HostingGradientButton$2(p57, p58, v3_11, v4_14, p62, p63));
            return;
        } else {
            return;
        }
    }

    private static final void HostingGradientButtonPreview(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.Composer v5 = p8.startRestartGroup(1466142302);
        if ((p9 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1466142302, p9, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonPreview (HostingGradientButton.kt:69)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("保存方案", com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt$HostingGradientButtonPreview$1.a, 0, 0, v5, 54, 12);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_3 = v5.endRestartGroup();
        if (v8_3 != null) {
            v8_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt$HostingGradientButtonPreview$2(p9));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingGradientButtonPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButtonPreview(p0, p1);
        return;
    }
}

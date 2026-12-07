package com.yunke.helper.compose.components;
public final class GlideCircleAvatarKt {

    public static final void GlideCircleAvatar-GQHYyFg(String p17, float p18, androidx.compose.ui.Modifier p19, int p20, float p21, long p22, androidx.compose.runtime.Composer p24, int p25, int p26)
    {
        int v4_12;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "url");
        androidx.compose.ui.Modifier v3_2 = p24.startRestartGroup(84536419);
        if ((p26 & 1) == 0) {
            if ((p25 & 14) != 0) {
                v4_12 = p25;
            } else {
                int v4_14;
                if (!v3_2.changed(p17)) {
                    v4_14 = 2;
                } else {
                    v4_14 = 4;
                }
                v4_12 = (v4_14 | p25);
            }
        } else {
            v4_12 = (p25 | 6);
        }
        if ((p26 & 2) == 0) {
            if ((p25 & 112) == 0) {
                kotlin.jvm.functions.Function1 v7_7;
                if (!v3_2.changed(p18)) {
                    v7_7 = 16;
                } else {
                    v7_7 = 32;
                }
                v4_12 |= v7_7;
            }
        } else {
            v4_12 |= 48;
        }
        int v9_0;
        kotlin.jvm.functions.Function1 v7_8 = (p26 & 4);
        if (v7_8 == null) {
            if ((p25 & 896) != 0) {
                v9_0 = p19;
            } else {
                int v10_3;
                v9_0 = p19;
                if (!v3_2.changed(p19)) {
                    v10_3 = 128;
                } else {
                    v10_3 = 256;
                }
                v4_12 |= v10_3;
            }
        } else {
            v4_12 |= 384;
        }
        int v10_0;
        if ((p25 & 7168) != 0) {
            v10_0 = p20;
        } else {
            int v11_3;
            if ((p26 & 8) != 0) {
                v10_0 = p20;
                v11_3 = 1024;
            } else {
                v10_0 = p20;
                if (!v3_2.changed(p20)) {
                } else {
                    v11_3 = 2048;
                }
            }
            v4_12 |= v11_3;
        }
        float v12_0;
        int v11_4 = (p26 & 16);
        if (v11_4 == 0) {
            if ((57344 & p25) != 0) {
                v12_0 = p21;
            } else {
                boolean v13_4;
                v12_0 = p21;
                if (!v3_2.changed(p21)) {
                    v13_4 = 8192;
                } else {
                    v13_4 = 16384;
                }
                v4_12 |= v13_4;
            }
        } else {
            v4_12 |= 24576;
        }
        long v14_0;
        boolean v13_5 = (p26 & 32);
        if (!v13_5) {
            if ((458752 & p25) != 0) {
                v14_0 = p22;
            } else {
                int v16_1;
                v14_0 = p22;
                if (!v3_2.changed(p22)) {
                    v16_1 = 65536;
                } else {
                    v16_1 = 131072;
                }
                v4_12 |= v16_1;
            }
        } else {
            v4_12 |= 196608;
        }
        if (((v4_12 & 374491) == 74898) && (v3_2.getSkipping())) {
            v3_2.skipToGroupEnd();
            androidx.compose.ui.Modifier v0_9 = v3_2;
        } else {
            v3_2.startDefaults();
            if (((p25 & 1) != 0) && (!v3_2.getDefaultsInvalid())) {
                v3_2.skipToGroupEnd();
            } else {
                if (v7_8 != null) {
                    v9_0 = androidx.compose.ui.Modifier.Companion;
                }
                if ((p26 & 8) != 0) {
                    v10_0 = 2131231988;
                }
                if (v11_4 != 0) {
                    v12_0 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 2));
                }
                if (v13_5) {
                    v14_0 = androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU();
                }
            }
            v3_2.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(84536419, p25, -1, "com.yunke.helper.compose.components.GlideCircleAvatar (GlideCircleAvatar.kt:24)");
            }
            androidx.compose.ui.Modifier v0_4 = ((int) ((androidx.compose.ui.unit.Density) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(p18));
            int v4_11 = ((int) v12_0);
            androidx.compose.ui.Modifier v5_3 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v9_0, p18), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            Object v6_1 = Integer.valueOf(v0_4);
            v3_2.startReplaceableGroup(1157296644);
            Object v6_2 = v3_2.changed(v6_1);
            kotlin.jvm.functions.Function1 v7_1 = v3_2.rememberedValue();
            if ((v6_2 != null) || (v7_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_1 = new com.yunke.helper.compose.components.GlideCircleAvatarKt$a(v0_4);
                v3_2.updateRememberedValue(v7_1);
            }
            v3_2.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v7_3 = ((kotlin.jvm.functions.Function1) v7_1);
            androidx.compose.ui.Modifier v0_6 = new Object[] {p17, Integer.valueOf(v10_0), Integer.valueOf(v4_11), androidx.compose.ui.graphics.Color.box-impl(v14_0)});
            v3_2.startReplaceableGroup(-568225417);
            Object v6_7 = 0;
            int v11_1 = 0;
            while (v6_7 < 4) {
                v11_1 |= v3_2.changed(v0_6[v6_7]);
                v6_7++;
            }
            androidx.compose.ui.Modifier v0_7 = v3_2.rememberedValue();
            if ((v11_1 != 0) || (v0_7 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_7 = new com.yunke.helper.compose.components.GlideCircleAvatarKt$b;
                v0_7(p17, v10_0, v4_11, v14_0);
                v3_2.updateRememberedValue(v0_7);
            }
            v3_2.endReplaceableGroup();
            androidx.compose.ui.Modifier v22_2 = v3_2;
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(v7_3, v5_3, ((kotlin.jvm.functions.Function1) v0_7), v22_2, 0, 0);
            v0_9 = v22_2;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.Modifier v3_0 = v9_0;
        int v4_16 = v10_0;
        androidx.compose.ui.Modifier v5_4 = v12_0;
        Object v6_10 = v14_0;
        int v10_1 = v0_9.endRestartGroup();
        if (v10_1 != 0) {
            v10_1.updateScope(new com.yunke.helper.compose.components.GlideCircleAvatarKt$c(p17, p18, v3_0, v4_16, v5_4, v6_10, p25, p26));
            return;
        } else {
            return;
        }
    }
}

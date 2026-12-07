package com.yunke.helper.appwidget.glance.ui;
public final class WidgetUiCommonKt {
    public static final String WIDGET_BUILD_MARK = "20261112-r15-ai-hosting";

    public static final void LoginPlaceholder(androidx.glance.action.Action p8, String p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "loginAction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "appName");
        androidx.compose.runtime.Composer v5 = p10.startRestartGroup(442186852);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(442186852, p11, -1, "com.yunke.helper.appwidget.glance.ui.LoginPlaceholder (WidgetUiCommon.kt:359)");
        }
        androidx.compose.runtime.ScopeUpdateScope v10_3 = androidx.glance.layout.Alignment.Companion;
        androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), v10_3.getCenterHorizontally-PGIyAqw(), v10_3.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -1455635000, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$LoginPlaceholder$1(p9, p8)), v5, 3072, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v10_7 = v5.endRestartGroup();
        if (v10_7 != null) {
            v10_7.updateScope(new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$LoginPlaceholder$2(p8, p9, p11));
            return;
        } else {
            return;
        }
    }

    public static final void WidgetContentCard-uFdPcIQ(androidx.glance.GlanceModifier p11, float p12, kotlin.jvm.functions.Function2 p13, androidx.compose.runtime.Composer p14, int p15, int p16)
    {
        androidx.glance.GlanceModifier v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "content");
        androidx.compose.runtime.Composer v4 = p14.startRestartGroup(1576524787);
        boolean v14_1 = (p16 & 1);
        if (!v14_1) {
            if ((p15 & 14) != 0) {
                v1_2 = p15;
            } else {
                androidx.glance.GlanceModifier v1_1;
                if (!v4.changed(p11)) {
                    v1_1 = 2;
                } else {
                    v1_1 = 4;
                }
                v1_2 = (v1_1 | p15);
            }
        } else {
            v1_2 = (p15 | 6);
        }
        int v2_0 = (p16 & 2);
        if (v2_0 == 0) {
            if ((p15 & 112) == 0) {
                androidx.compose.runtime.internal.ComposableLambda v3_2;
                if (!v4.changed(p12)) {
                    v3_2 = 16;
                } else {
                    v3_2 = 32;
                }
                v1_2 |= v3_2;
            }
        } else {
            v1_2 |= 48;
        }
        if ((p16 & 4) == 0) {
            if ((p15 & 896) == 0) {
                androidx.compose.runtime.internal.ComposableLambda v3_6;
                if (!v4.changedInstance(p13)) {
                    v3_6 = 128;
                } else {
                    v3_6 = 256;
                }
                v1_2 |= v3_6;
            }
        } else {
            v1_2 |= 384;
        }
        if (((v1_2 & 731) == 146) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (v14_1) {
                p11 = androidx.glance.GlanceModifier.Companion;
            }
            if (v2_0 != 0) {
                p12 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 10));
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1576524787, v1_2, -1, "com.yunke.helper.appwidget.glance.ui.WidgetContentCard (WidgetUiCommon.kt:289)");
            }
            boolean v14_4 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
            androidx.glance.layout.BoxKt.Box(androidx.glance.layout.PaddingKt.padding-3ABfNKs(androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(p11, v14_4.getCardBackground().getDay-0d7_KjU(), v14_4.getCardBackground().getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), p12), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, -2007557291, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetContentCard$1(p13, v1_2)), v4, 384, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v11_1 = v4.endRestartGroup();
        if (v11_1 != null) {
            v11_1.updateScope(new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetContentCard$2(p11, p12, p13, p15, p16));
            return;
        } else {
            return;
        }
    }

    public static final void WidgetEmptyState(String p8, String p9, androidx.compose.runtime.Composer p10, int p11, int p12)
    {
        boolean v10_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "title");
        androidx.compose.runtime.Composer v5 = p10.startRestartGroup(1566484129);
        if ((p12 & 1) == 0) {
            if ((p11 & 14) != 0) {
                v10_3 = p11;
            } else {
                boolean v10_2;
                if (!v5.changed(p8)) {
                    v10_2 = 2;
                } else {
                    v10_2 = 4;
                }
                v10_3 = (v10_2 | p11);
            }
        } else {
            v10_3 = (p11 | 6);
        }
        androidx.glance.GlanceModifier v1_0 = (p12 & 2);
        if (v1_0 == null) {
            if ((p11 & 112) == 0) {
                int v2_2;
                if (!v5.changed(p9)) {
                    v2_2 = 16;
                } else {
                    v2_2 = 32;
                }
                v10_3 |= v2_2;
            }
        } else {
            v10_3 |= 48;
        }
        if (((v10_3 & 91) == 18) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (v1_0 != null) {
                p9 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1566484129, p11, -1, "com.yunke.helper.appwidget.glance.ui.WidgetEmptyState (WidgetUiCommon.kt:308)");
            }
            boolean v10_9 = androidx.glance.layout.Alignment.Companion;
            androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), v10_9.getCenterHorizontally-PGIyAqw(), v10_9.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -331337723, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetEmptyState$1(p9, p8)), v5, 3072, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v10_14 = v5.endRestartGroup();
        if (v10_14) {
            v10_14.updateScope(new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetEmptyState$2(p8, p9, p11, p12));
            return;
        } else {
            return;
        }
    }

    public static final void WidgetShell-jQtd5us(String p22, String p23, boolean p24, boolean p25, Integer p26, float p27, boolean p28, float p29, androidx.glance.action.Action p30, kotlin.jvm.functions.Function3 p31, androidx.compose.runtime.Composer p32, int p33, int p34)
    {
        boolean v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "body");
        androidx.compose.runtime.ScopeUpdateScope v13_0 = p32.startRestartGroup(1850158253);
        if ((p34 & 1) == 0) {
            if ((p33 & 14) != 0) {
                v1_0 = p33;
            } else {
                boolean v1_10;
                if (!v13_0.changed(p22)) {
                    v1_10 = 2;
                } else {
                    v1_10 = 4;
                }
                v1_0 = (v1_10 | p33);
            }
        } else {
            v1_0 = (p33 | 6);
        }
        int v3_1;
        androidx.compose.runtime.Composer v2_10 = (p34 & 2);
        if (v2_10 == null) {
            if ((p33 & 112) != 0) {
                v3_1 = p23;
            } else {
                androidx.compose.runtime.Composer v5_4;
                v3_1 = p23;
                if (!v13_0.changed(p23)) {
                    v5_4 = 16;
                } else {
                    v5_4 = 32;
                }
                v1_0 |= v5_4;
            }
        } else {
            v1_0 |= 48;
        }
        float v7_1;
        androidx.compose.runtime.Composer v5_5 = (p34 & 4);
        if (v5_5 == null) {
            if ((p33 & 896) != 0) {
                v7_1 = p24;
            } else {
                float v8_6;
                v7_1 = p24;
                if (!v13_0.changed(p24)) {
                    v8_6 = 128;
                } else {
                    v8_6 = 256;
                }
                v1_0 |= v8_6;
            }
        } else {
            v1_0 |= 384;
        }
        androidx.glance.action.Action v9_9;
        float v8_7 = (p34 & 8);
        if (v8_7 == 0) {
            if ((p33 & 7168) != 0) {
                v9_9 = p25;
            } else {
                int v14_6;
                v9_9 = p25;
                if (!v13_0.changed(p25)) {
                    v14_6 = 1024;
                } else {
                    v14_6 = 2048;
                }
                v1_0 |= v14_6;
            }
        } else {
            v1_0 |= 3072;
        }
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetShell$2 v15_0;
        int v14_7 = (p34 & 16);
        if (v14_7 == 0) {
            if ((57344 & p33) != 0) {
                v15_0 = p26;
            } else {
                androidx.glance.GlanceModifier v16_2;
                v15_0 = p26;
                if (!v13_0.changed(p26)) {
                    v16_2 = 8192;
                } else {
                    v16_2 = 16384;
                }
                v1_0 |= v16_2;
            }
        } else {
            v1_0 |= 24576;
        }
        androidx.glance.GlanceModifier v16_3 = (p34 & 32);
        if (v16_3 == null) {
            if ((p33 & 458752) == 0) {
                int v18_1;
                if (!v13_0.changed(p27)) {
                    v18_1 = 65536;
                } else {
                    v18_1 = 131072;
                }
                v1_0 |= v18_1;
            }
        } else {
            v1_0 |= 196608;
        }
        float v6_0;
        int v18_2 = (p34 & 64);
        if (v18_2 == 0) {
            v6_0 = p28;
            if ((p33 & 3670016) == 0) {
                float v19_0;
                if (!v13_0.changed(p28)) {
                    v19_0 = 524288;
                } else {
                    v19_0 = 1048576;
                }
                v1_0 |= v19_0;
            }
        } else {
            v1_0 |= 1572864;
            v6_0 = p28;
        }
        float v19_4;
        androidx.compose.runtime.ScopeUpdateScope v0_0 = (p34 & 128);
        if (v0_0 == null) {
            if ((p33 & 29360128) != 0) {
                v19_4 = v0_0;
            } else {
                int v20_1;
                v19_4 = v0_0;
                if (!v13_0.changed(p29)) {
                    v20_1 = 4194304;
                } else {
                    v20_1 = 8388608;
                }
                v1_0 |= v20_1;
            }
        } else {
            v1_0 |= 12582912;
        }
        androidx.compose.runtime.ScopeUpdateScope v0_2 = (p34 & 256);
        if (v0_2 != null) {
            v1_0 |= 33554432;
        }
        boolean v1_5;
        String v32_1;
        boolean v1_7;
        int v20_3 = v1_0;
        if ((p34 & 512) == 0) {
            if ((1879048192 & p33) != 0) {
                v32_1 = v2_10;
                v1_5 = v20_3;
            } else {
                if (!v13_0.changedInstance(p31)) {
                    v1_7 = 268435456;
                    v1_5 = (v20_3 | v1_7);
                    v32_1 = v2_10;
                } else {
                    v1_7 = 536870912;
                }
            }
        } else {
            v1_7 = 805306368;
        }
        androidx.glance.action.Action v9_0;
        int v20_4;
        float v6_1;
        int v3_0;
        float v7_0;
        float v8_0;
        androidx.compose.runtime.Composer v2_3;
        androidx.glance.action.Action v4_1;
        androidx.compose.runtime.ScopeUpdateScope v0_5;
        if (v0_2 != 256) {
            v20_4 = v0_2;
            androidx.compose.runtime.ScopeUpdateScope v0_6 = 0;
            if (v32_1 != null) {
                v3_1 = 0;
            }
            if (v5_5 != null) {
                v7_1 = 1;
            }
            androidx.glance.action.Action v21;
            androidx.compose.runtime.Composer v5_0 = 0;
            if (v8_7 == 0) {
                v21 = v9_9;
            } else {
                v21 = 0;
            }
            if (v14_7 != 0) {
                v15_0 = 0;
            }
            float v8_1;
            if (v16_3 == null) {
                v8_1 = p27;
            } else {
                v8_1 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 28));
            }
            if (v18_2 == 0) {
                v5_0 = v6_0;
            }
            float v6_2;
            if (v19_4 == 0) {
                v6_2 = p29;
            } else {
                v6_2 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 8));
            }
            if (v20_4 == 0) {
                v0_6 = p30;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1850158253, v1_5, -1, "com.yunke.helper.appwidget.glance.ui.WidgetShell (WidgetUiCommon.kt:169)");
            }
            androidx.compose.runtime.Composer v2_6;
            androidx.compose.runtime.Composer v2_5 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
            if (v21 == null) {
                v2_6 = v2_5.getGlass10();
            } else {
                v2_6 = v2_5.getGlass15();
            }
            String v32_2;
            int v14_1;
            androidx.compose.runtime.Composer v2_8;
            int v24_1;
            if (v15_0 == null) {
                v24_1 = v0_6;
                v32_2 = v1_5;
                v14_1 = v3_1;
                v2_8 = androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(androidx.glance.GlanceModifier.Companion, v2_6.getDay-0d7_KjU(), v2_6.getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 20)));
            } else {
                v2_8 = androidx.glance.BackgroundKt.background-l7F5y5Q(androidx.glance.GlanceModifier.Companion, androidx.glance.ImageKt.ImageProvider(v15_0.intValue()), androidx.glance.layout.ContentScale.Companion.getFillBounds-Ae3V0ko());
                v24_1 = v0_6;
                v32_2 = v1_5;
                v14_1 = v3_1;
            }
            int v3_2 = v5_0;
            androidx.compose.runtime.Composer v2_11 = v6_2;
            float v6_5 = v7_1;
            float v7_2 = v8_1;
            androidx.compose.runtime.Composer v5_1 = v14_1;
            float v8_4 = v24_1;
            androidx.compose.runtime.ScopeUpdateScope v26_1 = v13_0;
            androidx.glance.layout.BoxKt.Box(androidx.glance.layout.SizeModifiersKt.fillMaxSize(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v13_0, -1170702069, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetShell$1(v2_8, v2_11, v3_2, p22, v5_1, v6_5, v7_2, v8_4, v32_2, p31)), v26_1, 384, 2);
            v0_5 = v26_1;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v7_0 = v3_2;
            v3_0 = v6_5;
            v6_1 = v7_2;
            v9_0 = v8_4;
            v4_1 = v21;
            v8_0 = v2_11;
            v2_3 = v5_1;
        } else {
            v20_4 = v0_2;
            if (((1533916891 & v1_5) == 306783378) && (v13_0.getSkipping())) {
                v13_0.skipToGroupEnd();
                v8_0 = p29;
                v2_3 = v3_1;
                v3_0 = v7_1;
                v4_1 = v9_9;
                v0_5 = v13_0;
                v9_0 = p30;
                v7_0 = v6_0;
                v6_1 = p27;
            }
        }
        androidx.compose.runtime.Composer v5_2 = v15_0;
        androidx.compose.runtime.ScopeUpdateScope v13_1 = v0_5.endRestartGroup();
        if (v13_1 != null) {
            v13_1.updateScope(new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetShell$2(p22, v2_3, v3_0, v4_1, v5_2, v6_1, v7_0, v8_0, v9_0, p31, p33, p34));
            return;
        } else {
            return;
        }
    }

    public static final void WidgetTitleBar-hGBTI10(String p15, String p16, boolean p17, float p18, androidx.glance.action.Action p19, androidx.compose.runtime.Composer p20, int p21, int p22)
    {
        androidx.glance.action.Action v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "title");
        androidx.compose.runtime.Composer v11 = p20.startRestartGroup(1035513700);
        if ((p22 & 1) == 0) {
            if ((p21 & 14) != 0) {
                v2_1 = p21;
            } else {
                androidx.glance.action.Action v2_4;
                if (!v11.changed(p15)) {
                    v2_4 = 2;
                } else {
                    v2_4 = 4;
                }
                v2_1 = (v2_4 | p21);
            }
        } else {
            v2_1 = (p21 | 6);
        }
        androidx.glance.action.Action v5_3;
        androidx.compose.runtime.ScopeUpdateScope v3_1 = (p22 & 2);
        if (v3_1 == null) {
            if ((p21 & 112) != 0) {
                v5_3 = p16;
            } else {
                androidx.glance.GlanceModifier v7_3;
                v5_3 = p16;
                if (!v11.changed(p16)) {
                    v7_3 = 16;
                } else {
                    v7_3 = 32;
                }
                v2_1 |= v7_3;
            }
        } else {
            v2_1 |= 48;
        }
        int v8_3;
        androidx.glance.GlanceModifier v7_4 = (p22 & 4);
        if (v7_4 == null) {
            if ((p21 & 896) != 0) {
                v8_3 = p17;
            } else {
                int v9_2;
                v8_3 = p17;
                if (!v11.changed(p17)) {
                    v9_2 = 128;
                } else {
                    v9_2 = 256;
                }
                v2_1 |= v9_2;
            }
        } else {
            v2_1 |= 384;
        }
        androidx.compose.runtime.internal.ComposableLambda v10_2;
        int v9_3 = (p22 & 8);
        if (v9_3 == 0) {
            if ((p21 & 7168) != 0) {
                v10_2 = p18;
            } else {
                int v12_2;
                v10_2 = p18;
                if (!v11.changed(p18)) {
                    v12_2 = 1024;
                } else {
                    v12_2 = 2048;
                }
                v2_1 |= v12_2;
            }
        } else {
            v2_1 |= 3072;
        }
        int v12_3 = (p22 & 16);
        if (v12_3 != 0) {
            v2_1 |= 8192;
        }
        if ((v12_3 == 16) && (((46811 & v2_1) == 9362) && (v11.getSkipping()))) {
            v11.skipToGroupEnd();
            androidx.glance.action.Action v2_2 = v5_3;
            androidx.compose.runtime.ScopeUpdateScope v3_0 = v8_3;
            float v4_2 = v10_2;
            androidx.glance.action.Action v5_1 = p19;
        } else {
            if (v3_1 != null) {
                v5_3 = 0;
            }
            if (v7_4 != null) {
                v8_3 = 1;
            }
            float v14;
            if (v9_3 == 0) {
                v14 = v10_2;
            } else {
                v14 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 28));
            }
            androidx.compose.runtime.ScopeUpdateScope v3_5;
            if (v12_3 == 0) {
                v3_5 = p19;
            } else {
                v3_5 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1035513700, v2_1, -1, "com.yunke.helper.appwidget.glance.ui.WidgetTitleBar (WidgetUiCommon.kt:226)");
            }
            androidx.glance.action.Action v1_0 = v5_3;
            androidx.glance.action.Action v2_0 = v8_3;
            androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), v14), 0, androidx.glance.layout.Alignment.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11, 1422061768, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetTitleBar$1(v1_0, v2_0, v3_5, p15, v2_1)), v11, 3072, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_1 = v3_5;
            v4_2 = v14;
            v3_0 = v2_0;
            v2_2 = v1_0;
        }
        int v8_1 = v11.endRestartGroup();
        if (v8_1 != 0) {
            v8_1.updateScope(new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetTitleBar$2(p15, v2_2, v3_0, v4_2, v5_1, p21, p22));
            return;
        } else {
            return;
        }
    }

    public static final String appDisplayName(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            String v0_2 = kotlin.Result.constructor-impl(p3.getApplicationInfo().loadLabel(p3.getPackageManager()).toString());
        } catch (String v0_3) {
            v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        }
        String v2 = 0;
        if (kotlin.Result.isFailure-impl(v0_2)) {
            v0_2 = 0;
        }
        String v0_5 = ((String) v0_2);
        if (v0_5 == null) {
            v2 = p3.getPackageName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "context.packageName");
        } else {
            if (!kotlin.text.StringsKt.isBlank(v0_5)) {
                v2 = v0_5;
            }
            if (v2 == null) {
            }
        }
        return v2;
    }

    public static final boolean isShortGridPhone(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        int v1_6 = p1.getResources().getDisplayMetrics();
        if ((((float) v1_6.widthPixels) / v1_6.density) >= 1137180672) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final void showGlanceToast(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        try {
            Object v3_5 = p3.getApplicationContext();
            int v0_1 = android.view.LayoutInflater.from(v3_5).inflate(2131559497, 0);
            ((android.widget.TextView) v0_1.findViewById(2131365374)).setText(p4);
            kotlin.Result$Companion v4_2 = new android.widget.Toast(v3_5);
            v4_2.setDuration(0);
            v4_2.setView(v0_1);
            v4_2.setGravity(17, 0, 0);
            v4_2.show();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            return;
        } catch (Object v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return;
        }
    }
}

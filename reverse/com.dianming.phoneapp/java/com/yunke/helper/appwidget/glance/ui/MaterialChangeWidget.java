package com.yunke.helper.appwidget.glance.ui;
public final class MaterialChangeWidget extends androidx.glance.appwidget.GlanceAppWidget {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget INSTANCE = None;
    private static final int SHORT_GRID_TITLE_MAX_CHARS = 11;
    private static final String TAG = "widgetBuild";

    static MaterialChangeWidget()
    {
        com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE = new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget();
        return;
    }

    private MaterialChangeWidget()
    {
        super(0, 1, 0);
        return;
    }

    private final void Content(com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p13, int p14, int p15, androidx.glance.action.Action p16, androidx.compose.runtime.Composer p17, int p18)
    {
        androidx.glance.action.Action v10_0;
        androidx.compose.runtime.Composer v4 = p17.startRestartGroup(-1652566952);
        if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            v10_0 = p18;
        } else {
            v10_0 = p18;
            androidx.compose.runtime.ComposerKt.traceEventStart(-1652566952, p18, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.Content (MaterialChangeWidget.kt:131)");
        }
        com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$Content$1 v3 = new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$Content$1;
        v3(p13, p14, p15, p16, v10_0);
        androidx.glance.appwidget.lazy.LazyListKt.LazyColumn-EiNPFjs(0, 0, v3, v4, 0, 3);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_2 = v4.endRestartGroup();
        if (v0_2 != null) {
            v0_2.updateScope(new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$Content$2(this, p13, p14, p15, p16, p18));
            return;
        } else {
            return;
        }
    }

    private final void MaterialRow(com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p20, int p21, androidx.glance.action.Action p22, androidx.compose.runtime.Composer p23, int p24)
    {
        int v11;
        androidx.compose.runtime.Composer v5 = p23.startRestartGroup(1159376742);
        if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            v11 = p24;
        } else {
            v11 = p24;
            androidx.compose.runtime.ComposerKt.traceEventStart(1159376742, p24, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.MaterialRow (MaterialChangeWidget.kt:170)");
        }
        androidx.glance.GlanceModifier v1_4 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
        androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(androidx.glance.action.ActionKt.clickable(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), androidx.compose.ui.unit.Dp.constructor-impl(((float) 48))), p22), v1_4.getCardBackground().getDay-0d7_KjU(), v1_4.getCardBackground().getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4623789442425946112)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621537642612260864)), 0, 10, 0), 0, androidx.glance.layout.Alignment.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, 895398602, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$MaterialRow$1(p20, p21)), v5, 3072, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_14 = v5.endRestartGroup();
        if (v0_14 != null) {
            v0_14.updateScope(new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$MaterialRow$2(this, p20, p21, p22, v11));
            return;
        } else {
            return;
        }
    }

    private final void TagPill(com.yunke.helper.appwidget.glance.data.WidgetMaterialTag p19, androidx.compose.runtime.Composer p20, int p21)
    {
        com.yunke.helper.appwidget.glance.ui.WidgetDayNight v3_0;
        androidx.compose.runtime.Composer v7 = p20.startRestartGroup(61674036);
        if ((p21 & 14) != 0) {
            v3_0 = p21;
        } else {
            com.yunke.helper.appwidget.glance.ui.WidgetDayNight v3_4;
            if (!v7.changed(p19)) {
                v3_4 = 2;
            } else {
                v3_4 = 4;
            }
            v3_0 = (v3_4 | p21);
        }
        if (((v3_0 & 11) == 2) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(61674036, p21, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.TagPill (MaterialChangeWidget.kt:234)");
            }
            kotlin.Triple v2_8;
            kotlin.Triple v2_6 = com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$WhenMappings.$EnumSwitchMapping$0[p19.ordinal()];
            if (v2_6 == 1) {
                com.yunke.helper.appwidget.glance.ui.WidgetDayNight v3_12 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
                v2_8 = new kotlin.Triple("NEW", v3_12.getPillGreen(), v3_12.getPillGreenBg());
            } else {
                if (v2_6 == 2) {
                    com.yunke.helper.appwidget.glance.ui.WidgetDayNight v3_14 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
                    v2_8 = new kotlin.Triple("已更新", v3_14.getPillBlue(), v3_14.getPillBlueBg());
                } else {
                    if (v2_6 != 3) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        com.yunke.helper.appwidget.glance.ui.WidgetDayNight v3_17 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
                        v2_8 = new kotlin.Triple("即将到期", v3_17.getPillRed(), v3_17.getPillRedBg());
                    }
                }
            }
            kotlin.Triple v2_12 = ((com.yunke.helper.appwidget.glance.ui.WidgetDayNight) v2_8.component3());
            androidx.glance.text.TextKt.Text(((String) v2_8.component1()), androidx.glance.layout.PaddingKt.padding-VpY3zN4(androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(androidx.glance.GlanceModifier.Companion, v2_12.getDay-0d7_KjU(), v2_12.getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656))), new androidx.glance.text.TextStyle(((com.yunke.helper.appwidget.glance.ui.WidgetDayNight) v2_8.component2()).getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(10)), androidx.glance.text.FontWeight.box-impl(androidx.glance.text.FontWeight.Companion.getMedium-WjrlUT0()), 0, 0, 0, 0, 120, 0), 1, v7, 3072, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        kotlin.Triple v2_3 = v7.endRestartGroup();
        if (v2_3 != null) {
            v2_3.updateScope(new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$TagPill$1(this, p19, p21));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$Content(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget p0, com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p1, int p2, int p3, androidx.glance.action.Action p4, androidx.compose.runtime.Composer p5, int p6)
    {
        p0.Content(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$MaterialRow(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget p0, com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p1, int p2, androidx.glance.action.Action p3, androidx.compose.runtime.Composer p4, int p5)
    {
        p0.MaterialRow(p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$TagPill(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget p0, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag p1, androidx.compose.runtime.Composer p2, int p3)
    {
        p0.TagPill(p1, p2, p3);
        return;
    }

    public Object provideGlance(android.content.Context p12, androidx.glance.GlanceId p13, kotlin.coroutines.Continuation p14)
    {
        String v13_2;
        if (!(p14 instanceof com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$1)) {
            v13_2 = new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$1(this, p14);
        } else {
            v13_2 = ((com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$1) p14);
            Object v0_2 = ((com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$1) p14).label;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$1) p14).label = (v0_2 - -2147483648);
            }
        }
        com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v14_1 = v13_2.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = v13_2.label;
        int v2_0 = 1;
        if (v1_0 == 0) {
            int v7;
            kotlin.ResultKt.throwOnFailure(v14_1);
            com.yunke.util.j.a("widgetBuild", "build=20261112-r15-ai-hosting");
            com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot v6 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.loadMaterial();
            if (com.yunke.login.m1.b() != null) {
                v7 = 0;
            } else {
                v7 = 1;
            }
            int v5;
            if (v6 == null) {
                v5 = 0;
            } else {
                com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v14_5 = v6.getItems();
                if ((v14_5 == null) || ((v14_5.isEmpty() ^ v2_0) != v2_0)) {
                } else {
                    v5 = 1;
                }
            }
            com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v14_8 = com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE;
            Object v12_2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1960851376, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$2(p12, v5, v6, v7, v14_8.home(p12), v14_8.login(p12), com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.appDisplayName(p12)));
            v13_2.label = 1;
            if (androidx.glance.appwidget.GlanceAppWidgetKt.provideContent(this, v12_2, v13_2) == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}

package com.yunke.helper.appwidget.glance.ui;
public final class AiHostingWidget extends androidx.glance.appwidget.GlanceAppWidget {
    public static final int $stable = 0;
    private static final long ButtonWhite = 0;
    private static final float CARD_HEIGHT = 0;
    public static final com.yunke.helper.appwidget.glance.ui.AiHostingWidget INSTANCE = None;
    private static final long InfoBlue = 0;
    private static final long StatusOffBlue = 0;
    private static final long StatusOnBlue = 0;
    private static final String TAG = "widgetBuild";

    static AiHostingWidget()
    {
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE = new com.yunke.helper.appwidget.glance.ui.AiHostingWidget();
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.CARD_HEIGHT = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4639921477028675584));
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.InfoBlue = androidx.compose.ui.graphics.ColorKt.Color(4283924679);
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.StatusOnBlue = androidx.compose.ui.graphics.ColorKt.Color(4279662590);
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.StatusOffBlue = androidx.compose.ui.graphics.ColorKt.Color(4280572857);
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.ButtonWhite = androidx.compose.ui.graphics.ColorKt.Color(4294967295);
        return;
    }

    private AiHostingWidget()
    {
        super(0, 1, 0);
        return;
    }

    private final void Content(com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p15, boolean p16, String p17, androidx.glance.action.Action p18, androidx.glance.action.Action p19, androidx.glance.action.Action p20, androidx.compose.runtime.Composer p21, int p22)
    {
        androidx.glance.action.Action v11_0;
        androidx.compose.runtime.Composer v4 = p21.startRestartGroup(1705126918);
        if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            v11_0 = p22;
        } else {
            v11_0 = p22;
            androidx.compose.runtime.ComposerKt.traceEventStart(1705126918, p22, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.Content (AiHostingWidget.kt:98)");
        }
        androidx.compose.runtime.ScopeUpdateScope v0_1;
        if (p15 == null) {
            v0_1 = 0;
        } else {
            v0_1 = kotlin.jvm.internal.Intrinsics.areEqual(p15.getRunning(), Boolean.TRUE);
        }
        androidx.glance.layout.BoxKt.Box(androidx.glance.layout.SizeModifiersKt.fillMaxSize(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, -497949852, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$Content$1(p19, v0_1, p16, p15, p20, v11_0, p18, p17)), v4, 384, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_6 = v4.endRestartGroup();
        if (v0_6 != null) {
            v0_6.updateScope(new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$Content$2(this, p15, p16, p17, p18, p19, p20, p22));
            return;
        } else {
            return;
        }
    }

    private final void HostContent(com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p9, boolean p10, androidx.glance.action.Action p11, androidx.compose.runtime.Composer p12, int p13)
    {
        int v5_0 = p12.startRestartGroup(1924641401);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1924641401, p13, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.HostContent (AiHostingWidget.kt:150)");
        }
        androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.SizeModifiersKt.fillMaxSize(androidx.glance.GlanceModifier.Companion), 0, androidx.glance.layout.Alignment.Companion.getTop-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5_0, 1642924437, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$HostContent$1(p10, p13, p9, p11)), v5_0, 3072, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_5 = v5_0.endRestartGroup();
        if (v12_5 != null) {
            v12_5.updateScope(new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$HostContent$2(this, p9, p10, p11, p13));
            return;
        } else {
            return;
        }
    }

    private final void InfoRow-z_eaty8(int p16, float p17, float p18, float p19, String p20, androidx.glance.action.Action p21, androidx.compose.runtime.Composer p22, int p23)
    {
        String v12_0;
        androidx.compose.runtime.Composer v5 = p22.startRestartGroup(-304412384);
        if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            v12_0 = p23;
        } else {
            v12_0 = p23;
            androidx.compose.runtime.ComposerKt.traceEventStart(-304412384, p23, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.InfoRow (AiHostingWidget.kt:222)");
        }
        androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.action.ActionKt.clickable(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16))), p21), 0, androidx.glance.layout.Alignment.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, 150126908, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$InfoRow$1(p16, p19, p17, p18, p20, v12_0)), v5, 3072, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_7 = v5.endRestartGroup();
        if (v0_7 != null) {
            v0_7.updateScope(new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$InfoRow$2(this, p16, p17, p18, p19, p20, p21, p23));
            return;
        } else {
            return;
        }
    }

    private final void StatusRow(boolean p9, androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_2;
        androidx.compose.runtime.Composer v5 = p10.startRestartGroup(205911906);
        if ((p11 & 14) != 0) {
            v10_2 = p11;
        } else {
            androidx.compose.runtime.ScopeUpdateScope v10_1;
            if (!v5.changed(p9)) {
                v10_1 = 2;
            } else {
                v10_1 = 4;
            }
            v10_2 = (v10_1 | p11);
        }
        if (((v10_2 & 11) == 2) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(205911906, p11, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.StatusRow (AiHostingWidget.kt:201)");
            }
            androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 24))), 0, androidx.glance.layout.Alignment.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -1025109050, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$StatusRow$1(p9)), v5, 3072, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_13 = v5.endRestartGroup();
        if (v10_13 != null) {
            v10_13.updateScope(new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$StatusRow$2(this, p9, p11));
            return;
        } else {
            return;
        }
    }

    private final void ToggleButton(boolean p17, androidx.compose.runtime.Composer p18, int p19)
    {
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget$ToggleButton$2 v4_4;
        androidx.compose.runtime.Composer v8 = p18.startRestartGroup(795759132);
        if ((p19 & 14) != 0) {
            v4_4 = p19;
        } else {
            com.yunke.helper.appwidget.glance.ui.AiHostingWidget$ToggleButton$2 v4_3;
            if (!v8.changed(p17)) {
                v4_3 = 2;
            } else {
                v4_3 = 4;
            }
            v4_4 = (v4_3 | p19);
        }
        if ((p19 & 112) == 0) {
            int v5_2;
            if (!v8.changed(this)) {
                v5_2 = 16;
            } else {
                v5_2 = 32;
            }
            v4_4 |= v5_2;
        }
        if (((v4_4 & 91) == 18) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(795759132, p19, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.ToggleButton (AiHostingWidget.kt:257)");
            }
            com.yunke.helper.appwidget.glance.ui.AiHostingWidget$ToggleButton$2 v4_20 = new androidx.glance.action.ActionParameters$Pair[0];
            androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.action.ActionKt.clickable(androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 101))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 32))), com.yunke.helper.appwidget.glance.ui.AiHostingWidget.ButtonWhite, com.yunke.helper.appwidget.glance.ui.AiHostingWidget.ButtonWhite), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)), 0, 10, 0), androidx.glance.appwidget.action.RunCallbackActionKt.actionRunCallback(com.yunke.helper.appwidget.glance.action.AiHostingToggleAction, androidx.glance.action.ActionParametersKt.actionParametersOf(v4_20))), 0, androidx.glance.layout.Alignment.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v8, -2118767816, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$ToggleButton$1(p17)), v8, 3072, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_0 = v8.endRestartGroup();
        if (v3_0 != null) {
            v3_0.updateScope(new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$ToggleButton$2(this, p17, p19));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$Content(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p0, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p1, boolean p2, String p3, androidx.glance.action.Action p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, androidx.compose.runtime.Composer p7, int p8)
    {
        p0.Content(p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static final synthetic void access$HostContent(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p0, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p1, boolean p2, androidx.glance.action.Action p3, androidx.compose.runtime.Composer p4, int p5)
    {
        p0.HostContent(p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$InfoRow-z_eaty8(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p0, int p1, float p2, float p3, float p4, String p5, androidx.glance.action.Action p6, androidx.compose.runtime.Composer p7, int p8)
    {
        p0.InfoRow-z_eaty8(p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static final synthetic void access$StatusRow(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p0, boolean p1, androidx.compose.runtime.Composer p2, int p3)
    {
        p0.StatusRow(p1, p2, p3);
        return;
    }

    public static final synthetic void access$ToggleButton(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p0, boolean p1, androidx.compose.runtime.Composer p2, int p3)
    {
        p0.ToggleButton(p1, p2, p3);
        return;
    }

    public static final synthetic androidx.glance.unit.ColorProvider access$cp-8_81llA(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p0, long p1)
    {
        return p0.cp-8_81llA(p1);
    }

    public static final synthetic float access$getCARD_HEIGHT$p()
    {
        return com.yunke.helper.appwidget.glance.ui.AiHostingWidget.CARD_HEIGHT;
    }

    public static final synthetic long access$getInfoBlue$p()
    {
        return com.yunke.helper.appwidget.glance.ui.AiHostingWidget.InfoBlue;
    }

    public static final synthetic long access$getStatusOffBlue$p()
    {
        return com.yunke.helper.appwidget.glance.ui.AiHostingWidget.StatusOffBlue;
    }

    public static final synthetic long access$getStatusOnBlue$p()
    {
        return com.yunke.helper.appwidget.glance.ui.AiHostingWidget.StatusOnBlue;
    }

    private final androidx.glance.unit.ColorProvider cp-8_81llA(long p1)
    {
        return androidx.glance.color.DayNightColorProvidersKt.ColorProvider--OWjLjI(p1, p1);
    }

    public Object provideGlance(android.content.Context p4, androidx.glance.GlanceId p5, kotlin.coroutines.Continuation p6)
    {
        String v5_2;
        if (!(p6 instanceof com.yunke.helper.appwidget.glance.ui.AiHostingWidget$provideGlance$1)) {
            v5_2 = new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$provideGlance$1(this, p6);
        } else {
            v5_2 = ((com.yunke.helper.appwidget.glance.ui.AiHostingWidget$provideGlance$1) p6);
            Object v0_2 = ((com.yunke.helper.appwidget.glance.ui.AiHostingWidget$provideGlance$1) p6).label;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.ui.AiHostingWidget$provideGlance$1) p6).label = (v0_2 - -2147483648);
            }
        }
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget$provideGlance$2 v6_1 = v5_2.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = v5_2.label;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.util.j.a("widgetBuild", "build=20261112-r15-ai-hosting ai-hosting");
            kotlin.KotlinNothingValueException v4_3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1332645520, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$provideGlance$2(p4.getApplicationContext()));
            v5_2.label = 1;
            if (androidx.glance.appwidget.GlanceAppWidgetKt.provideContent(this, v4_3, v5_2) == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v6_1);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}

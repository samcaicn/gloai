package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelDemoKt$lambda-2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoKt$lambda-2$1 a;

    static ComposableSingletons$FloatingPanelDemoKt$lambda-2$1()
    {
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoKt$lambda-2$1.a = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoKt$lambda-2$1();
        return;
    }

    ComposableSingletons$FloatingPanelDemoKt$lambda-2$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p27, int p28)
    {
        if (((p28 & 11) == 2) && (p27.getSkipping())) {
            p27.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(961682995, p28, -1, "com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoKt.lambda-2.<anonymous> (FloatingPanelDemo.kt:90)");
            }
            androidx.compose.material.TextKt.Text--4IGK_g("点我输入：验键盘弹出/收起 + Back 键", 0, androidx.compose.ui.graphics.ColorKt.Color(4284252605), androidx.compose.ui.unit.TextUnitKt.getSp(10), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p27, 3462, 0, 131058);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

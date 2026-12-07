package com.yunke.helper.ui.floating;
public final class FloatingPanelDemoActivityKt {

    private static final void DemoActivityButton(String p25, kotlin.jvm.functions.Function0 p26, androidx.compose.runtime.Composer p27, int p28)
    {
        com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt$DemoActivityButton$1 v2_5;
        String v0_0 = p25;
        int v8_0 = p27.startRestartGroup(-971981522);
        if ((p28 & 14) != 0) {
            v2_5 = p28;
        } else {
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt$DemoActivityButton$1 v2_3;
            if (!v8_0.changed(p25)) {
                v2_3 = 2;
            } else {
                v2_3 = 4;
            }
            v2_5 = (p28 | v2_3);
        }
        if ((p28 & 112) == 0) {
            int v3_3;
            if (!v8_0.changedInstance(p26)) {
                v3_3 = 16;
            } else {
                v3_3 = 32;
            }
            v2_5 |= v3_3;
        }
        androidx.compose.runtime.Composer v21_0;
        long v9_0 = v2_5;
        if (((v9_0 & 91) == 18) && (v8_0.getSkipping())) {
            v8_0.skipToGroupEnd();
            v21_0 = v8_0;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-971981522, v9_0, -1, "com.yunke.helper.ui.floating.DemoActivityButton (FloatingPanelDemoActivity.kt:131)");
            }
            v21_0 = v8_0;
            v0_0 = p25;
            androidx.compose.material.TextKt.Text--4IGK_g(p25, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)))), androidx.compose.ui.graphics.ColorKt.Color(4283852799), 0, 2, 0), 0, 0, 0, p26, 7, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 1, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v21_0, ((v9_0 & 14) | 3456), 0, 130544);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_1 = v21_0.endRestartGroup();
        if (v1_1 != null) {
            v1_1.updateScope(new com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt$DemoActivityButton$1(v0_0, p26, p28));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$DemoActivityButton(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.DemoActivityButton(p0, p1, p2, p3);
        return;
    }
}

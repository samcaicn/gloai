package com.yunke.helper.compose.theme;
public final class M3ThemeKt {

    public static final void WxzM3Theme(boolean p70, kotlin.jvm.functions.Function2 p71, androidx.compose.runtime.Composer p72, int p73, int p74)
    {
        boolean v1_1;
        androidx.compose.material3.Typography v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p71, "content");
        androidx.compose.runtime.Composer v4 = p72.startRestartGroup(1128485049);
        if ((p73 & 14) != 0) {
            v1_1 = p70;
            v2_2 = p73;
        } else {
            androidx.compose.material3.Typography v2_7;
            if ((p74 & 1) != 0) {
                v1_1 = p70;
                v2_7 = 2;
            } else {
                v1_1 = p70;
                if (!v4.changed(p70)) {
                } else {
                    v2_7 = 4;
                }
            }
            v2_2 = (v2_7 | p73);
        }
        if ((p74 & 2) == 0) {
            if ((p73 & 112) == 0) {
                int v5_4;
                if (!v4.changedInstance(p71)) {
                    v5_4 = 16;
                } else {
                    v5_4 = 32;
                }
                v2_2 |= v5_4;
            }
        } else {
            v2_2 |= 48;
        }
        if (((v2_2 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            v4.startDefaults();
            if (((p73 & 1) != 0) && (!v4.getDefaultsInvalid())) {
                v4.skipToGroupEnd();
                if ((p74 & 1) != 0) {
                    v2_2 &= -15;
                }
            } else {
                if ((p74 & 1) != 0) {
                    v1_1 = androidx.compose.foundation.DarkThemeKt.isSystemInDarkTheme(v4, 0);
                }
            }
            boolean v9 = v1_1;
            v4.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1128485049, v2_2, -1, "com.yunke.helper.compose.theme.WxzM3Theme (M3Theme.kt:32)");
            }
            boolean v0_5 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v1_0 = androidx.compose.material3.ColorSchemeKt.lightColorScheme-G1PFc-w$default(v0_5.V2(), v0_5.U2(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v0_5.E0(), v0_5.T2(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536846332, 0);
            boolean v0_0 = androidx.compose.material3.ColorSchemeKt.darkColorScheme-G1PFc-w$default(v0_5.V2(), v0_5.U2(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536870908, 0);
            if (!v9) {
                v0_0 = v1_0;
            }
            androidx.compose.material3.MaterialThemeKt.MaterialTheme(v0_0, 0, com.yunke.helper.compose.theme.AppTypography.a.a(), p71, v4, (((v2_2 << 6) & 7168) | 384), 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v1_1 = v9;
        }
        boolean v0_2 = v4.endRestartGroup();
        if (v0_2) {
            v0_2.updateScope(new com.yunke.helper.compose.theme.M3ThemeKt$a(v1_1, p71, p73, p74));
            return;
        } else {
            return;
        }
    }

    private static final void WxzM3ThemePreview(androidx.compose.runtime.Composer p4, int p5)
    {
        androidx.compose.runtime.ScopeUpdateScope v4_1 = p4.startRestartGroup(-1737057075);
        if ((p5 == 0) && (v4_1.getSkipping())) {
            v4_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1737057075, p5, -1, "com.yunke.helper.compose.theme.WxzM3ThemePreview (M3Theme.kt:55)");
            }
            com.yunke.helper.compose.theme.M3ThemeKt.WxzM3Theme(0, com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v4_1, 48, 1);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v4_2 = v4_1.endRestartGroup();
        if (v4_2 != null) {
            v4_2.updateScope(new com.yunke.helper.compose.theme.M3ThemeKt$b(p5));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$WxzM3ThemePreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.theme.M3ThemeKt.WxzM3ThemePreview(p0, p1);
        return;
    }
}

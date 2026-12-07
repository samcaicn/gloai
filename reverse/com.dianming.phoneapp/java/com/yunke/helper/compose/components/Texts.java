package com.yunke.helper.compose.components;
public final class Texts {
    public static final com.yunke.helper.compose.components.Texts a;
    public static final int b;

    static Texts()
    {
        com.yunke.helper.compose.components.Texts.a = new com.yunke.helper.compose.components.Texts();
        return;
    }

    private Texts()
    {
        return;
    }

    public final void a(String p27, com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle p28, androidx.compose.ui.Modifier p29, androidx.compose.runtime.Composer p30, int p31, int p32)
    {
        androidx.compose.ui.Modifier v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "text");
        com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle v3_2 = p30.startRestartGroup(988228648);
        if ((p32 & 1) == 0) {
            if ((p31 & 14) != 0) {
                v4_2 = p31;
            } else {
                androidx.compose.ui.Modifier v4_4;
                if (!v3_2.changed(p27)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_2 = (v4_4 | p31);
            }
        } else {
            v4_2 = (p31 | 6);
        }
        int v6_2;
        androidx.compose.ui.Modifier v5_1 = (p32 & 2);
        if (v5_1 == null) {
            if ((p31 & 112) != 0) {
                v6_2 = p28;
            } else {
                androidx.compose.ui.text.font.FontWeight v7_2;
                v6_2 = p28;
                if (!v3_2.changed(p28)) {
                    v7_2 = 16;
                } else {
                    v7_2 = 32;
                }
                v4_2 |= v7_2;
            }
        } else {
            v4_2 |= 48;
        }
        int v8_1;
        androidx.compose.ui.text.font.FontWeight v7_3 = (p32 & 4);
        if (v7_3 == null) {
            if ((p31 & 896) != 0) {
                v8_1 = p29;
            } else {
                long v9_1;
                v8_1 = p29;
                if (!v3_2.changed(p29)) {
                    v9_1 = 128;
                } else {
                    v9_1 = 256;
                }
                v4_2 |= v9_1;
            }
        } else {
            v4_2 |= 384;
        }
        if (((v4_2 & 731) == 146) && (v3_2.getSkipping())) {
            v3_2.skipToGroupEnd();
            com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle v21 = v3_2;
            com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle v3_0 = v6_2;
            androidx.compose.ui.Modifier v4_1 = v8_1;
        } else {
            com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle v25;
            if (v5_1 == null) {
                v25 = v6_2;
            } else {
                v25 = com.yunke.helper.compose.theme.ViewStyles.a.b();
            }
            androidx.compose.ui.Modifier v5_4;
            if (v7_3 == null) {
                v5_4 = v8_1;
            } else {
                v5_4 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(988228648, v4_2, -1, "com.yunke.helper.compose.components.Texts.FunctionTitleText (Texts.kt:11)");
            }
            androidx.compose.ui.Modifier v1_2 = v5_4;
            int v6_5 = v4_2;
            v21 = v3_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p27, v1_2, v25.f(), v25.g(), 0, v25.h(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, ((v6_5 & 14) | ((v6_5 >> 3) & 112)), 0, 131024);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_1 = v1_2;
            v3_0 = v25;
        }
        androidx.compose.ui.text.font.FontWeight v7_0 = v21.endRestartGroup();
        if (v7_0 != null) {
            v7_0.updateScope(new com.yunke.helper.compose.components.Texts$a(this, p27, v3_0, v4_1, p31, p32));
            return;
        } else {
            return;
        }
    }
}

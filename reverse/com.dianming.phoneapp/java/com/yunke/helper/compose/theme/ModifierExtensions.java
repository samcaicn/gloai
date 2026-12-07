package com.yunke.helper.compose.theme;
public final class ModifierExtensions {
    public static final com.yunke.helper.compose.theme.ModifierExtensions a;
    public static final int b;

    static ModifierExtensions()
    {
        com.yunke.helper.compose.theme.ModifierExtensions.a = new com.yunke.helper.compose.theme.ModifierExtensions();
        return;
    }

    private ModifierExtensions()
    {
        return;
    }

    public static synthetic androidx.compose.ui.Modifier c(com.yunke.helper.compose.theme.ModifierExtensions p9, androidx.compose.ui.Modifier p10, long p11, float p13, float p14, float p15, float p16, float p17, int p18, Object p19)
    {
        if ((p18 & 2) != 0) {
            p13 = 1048576000;
        }
        if ((p18 & 4) != 0) {
            p14 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 12));
        }
        float v6;
        if ((p18 & 8) == 0) {
            v6 = p15;
        } else {
            v6 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 16));
        }
        float v7;
        if ((p18 & 16) == 0) {
            v7 = p16;
        } else {
            v7 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
        }
        float v8;
        if ((p18 & 32) == 0) {
            v8 = p17;
        } else {
            v8 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
        }
        return p9.b(p10, p11, p13, p14, v6, v7, v8);
    }

    public final androidx.compose.ui.Modifier a(androidx.compose.ui.Modifier p4, com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "style");
        return androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(p4, 0, 1, 0), p5.i(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(p5.j())), p5.m(), p5.n(), p5.l(), p5.k());
    }

    public final androidx.compose.ui.Modifier b(androidx.compose.ui.Modifier p10, long p11, float p13, float p14, float p15, float p16, float p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$coloredShadow");
        return p10.then(androidx.compose.ui.draw.DrawModifierKt.drawBehind(androidx.compose.ui.Modifier.Companion, new com.yunke.helper.compose.theme.ModifierExtensions$a(p11, p13, p14, p15, p17, p16)));
    }
}

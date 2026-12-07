package com.yunke.helper.compose.components;
public final class ThrottleClickableKt {

    public static final synthetic kotlin.jvm.functions.Function0 access$throttleClickable$lambda$0(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.compose.components.ThrottleClickableKt.throttleClickable$lambda$0(p0);
    }

    public static final androidx.compose.ui.Modifier throttleClickable(androidx.compose.ui.Modifier p13, long p14, boolean p16, kotlin.jvm.functions.Function0 p17, androidx.compose.runtime.Composer p18, int p19, int p20)
    {
        androidx.compose.foundation.interaction.MutableInteractionSource v5_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onClick");
        p18.startReplaceableGroup(-1198446249);
        if ((p20 & 1) == 0) {
            v5_0 = p14;
        } else {
            v5_0 = 500;
        }
        boolean v7_1;
        if ((p20 & 2) == 0) {
            v7_1 = p16;
        } else {
            v7_1 = 1;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1198446249, p19, -1, "com.yunke.helper.compose.components.throttleClickable (ThrottleClickable.kt:25)");
        }
        androidx.compose.ui.Modifier v0_1 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(p17, p18, ((p19 >> 9) & 14));
        p18.startReplaceableGroup(-492369756);
        com.yunke.helper.compose.components.ThrottleState v3_1 = p18.rememberedValue();
        int v8_2 = androidx.compose.runtime.Composer.Companion;
        if (v3_1 == v8_2.getEmpty()) {
            v3_1 = new com.yunke.helper.compose.components.ThrottleState();
            p18.updateRememberedValue(v3_1);
        }
        p18.endReplaceableGroup();
        com.yunke.helper.compose.components.ThrottleState v3_3 = ((com.yunke.helper.compose.components.ThrottleState) v3_1);
        p18.startReplaceableGroup(-492369756);
        boolean v2_4 = p18.rememberedValue();
        if (v2_4 == v8_2.getEmpty()) {
            v2_4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
            p18.updateRememberedValue(v2_4);
        }
        p18.endReplaceableGroup();
        androidx.compose.ui.Modifier v0_2 = androidx.compose.foundation.ClickableKt.clickable-O2vRcR0$default(p13, ((androidx.compose.foundation.interaction.MutableInteractionSource) v2_4), 0, v7_1, 0, 0, new com.yunke.helper.compose.components.ThrottleClickableKt$a(v3_3, v5_0, v0_1), 24, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p18.endReplaceableGroup();
        return v0_2;
    }

    private static final kotlin.jvm.functions.Function0 throttleClickable$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((kotlin.jvm.functions.Function0) p0.getValue());
    }
}

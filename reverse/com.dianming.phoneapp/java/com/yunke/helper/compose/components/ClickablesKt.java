package com.yunke.helper.compose.components;
public final class ClickablesKt {

    public static final androidx.compose.ui.Modifier noRippleClickable(androidx.compose.ui.Modifier p9, kotlin.jvm.functions.Function0 p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onClick");
        p11.startReplaceableGroup(1597387113);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1597387113, p12, -1, "com.yunke.helper.compose.components.noRippleClickable (Clickables.kt:27)");
        }
        p11.startReplaceableGroup(-492369756);
        androidx.compose.foundation.interaction.MutableInteractionSource v12_2 = p11.rememberedValue();
        if (v12_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            v12_2 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
            p11.updateRememberedValue(v12_2);
        }
        p11.endReplaceableGroup();
        androidx.compose.ui.Modifier v9_1 = androidx.compose.foundation.ClickableKt.clickable-O2vRcR0$default(p9, ((androidx.compose.foundation.interaction.MutableInteractionSource) v12_2), 0, 0, 0, 0, p10, 28, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p11.endReplaceableGroup();
        return v9_1;
    }
}

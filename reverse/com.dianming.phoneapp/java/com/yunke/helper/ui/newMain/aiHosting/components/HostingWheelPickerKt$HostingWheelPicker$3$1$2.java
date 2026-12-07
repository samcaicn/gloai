package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingWheelPickerKt$HostingWheelPicker$3$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic float b;
    final synthetic androidx.compose.runtime.State c;

    HostingWheelPickerKt$HostingWheelPicker$3$1$2(java.util.List p1, float p2, androidx.compose.runtime.State p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((Number) p2).intValue(), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p41, int p42, androidx.compose.runtime.Composer p43, int p44)
    {
        androidx.compose.runtime.Composer v3_0;
        String v4_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "$this$items");
        if ((p44 & 112) != 0) {
            v3_0 = p43;
            v4_4 = p44;
        } else {
            String v4_3;
            v3_0 = p43;
            if (!p43.changed(p42)) {
                v4_3 = 16;
            } else {
                v4_3 = 32;
            }
            v4_4 = (v4_3 | p44);
        }
        if (((v4_4 & 721) == 144) && (v3_0.getSkipping())) {
            v3_0.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(175496364, p44, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPicker.<anonymous>.<anonymous>.<anonymous> (HostingWheelPicker.kt:116)");
            }
            int v2_3;
            if (p42 != com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt.access$HostingWheelPicker$lambda$3(this.c)) {
                v2_3 = 0;
            } else {
                v2_3 = 1;
            }
            long v6_3;
            boolean v1_3 = ((String) this.a.get(p42));
            long v6_2 = com.yunke.helper.compose.theme.AppColors.a;
            if (v2_3 == 0) {
                v6_3 = v6_2.u0();
            } else {
                v6_3 = v6_2.O3();
            }
            long v8;
            if (v2_3 == 0) {
                v8 = com.yunke.helper.compose.theme.AppDimensions.a.X6();
            } else {
                v8 = com.yunke.helper.compose.theme.AppDimensions.a.Y6();
            }
            androidx.compose.material3.TextKt.Text--4IGK_g(v1_3, androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), this.b), com.yunke.helper.compose.theme.AppDimensions.a.n(), 0, 2, 0), androidx.compose.ui.Alignment.Companion.getCenterVertically(), 0, 2, 0), v6_3, v8, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v3_0, 48, 0, 65008);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

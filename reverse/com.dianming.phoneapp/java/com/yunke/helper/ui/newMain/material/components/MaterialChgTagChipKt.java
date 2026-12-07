package com.yunke.helper.ui.newMain.material.components;
public final class MaterialChgTagChipKt {

    public static final void MaterialChgTagChip-KmRG4DE(com.yunke.helper.ui.newMain.material.model.MaterialChgTag p39, long p40, androidx.compose.runtime.Composer p42, int p43, int p44)
    {
        androidx.compose.ui.Modifier v3_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "tag");
        long v2_2 = p42.startRestartGroup(-642958595);
        if ((p44 & 1) == 0) {
            if ((p43 & 14) != 0) {
                v3_4 = p43;
            } else {
                androidx.compose.ui.Modifier v3_7;
                if (!v2_2.changed(p39)) {
                    v3_7 = 2;
                } else {
                    v3_7 = 4;
                }
                v3_4 = (v3_7 | p43);
            }
        } else {
            v3_4 = (p43 | 6);
        }
        long v8_1;
        long v7_1 = (p44 & 2);
        if (v7_1 == 0) {
            if ((p43 & 112) != 0) {
                v8_1 = p40;
            } else {
                long v10_1;
                v8_1 = p40;
                if (!v2_2.changed(p40)) {
                    v10_1 = 16;
                } else {
                    v10_1 = 32;
                }
                v3_4 |= v10_1;
            }
        } else {
            v3_4 |= 48;
        }
        if (((v3_4 & 91) == 18) && (v2_2.getSkipping())) {
            v2_2.skipToGroupEnd();
            long v26_1 = v2_2;
            long v2_0 = v8_1;
        } else {
            int v12_1;
            if (v7_1 == 0) {
                v12_1 = v8_1;
            } else {
                v12_1 = com.yunke.helper.compose.theme.AppDimensions.a.ec();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-642958595, p43, -1, "com.yunke.helper.ui.newMain.material.components.MaterialChgTagChip (MaterialChgTagChip.kt:27)");
            }
            boolean v0_10;
            boolean v0_7 = com.yunke.helper.ui.newMain.material.components.MaterialChgTagChipKt$WhenMappings.a[p39.ordinal()];
            if (v0_7 == 1) {
                boolean v0_8 = com.yunke.helper.compose.theme.AppColors.a;
                v0_10 = kotlin.TuplesKt.to(androidx.compose.ui.graphics.Color.box-impl(v0_8.t2()), androidx.compose.ui.graphics.Color.box-impl(v0_8.u2()));
            } else {
                if (v0_7 != 2) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    boolean v0_13 = com.yunke.helper.compose.theme.AppColors.a;
                    v0_10 = kotlin.TuplesKt.to(androidx.compose.ui.graphics.Color.box-impl(v0_13.v2()), androidx.compose.ui.graphics.Color.box-impl(v0_13.w2()));
                }
            }
            boolean v0_0;
            long v7_8 = ((androidx.compose.ui.graphics.Color) v0_10.component1()).unbox-impl();
            long vtmp22 = ((androidx.compose.ui.graphics.Color) v0_10.component2()).unbox-impl();
            if (p39 != com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a) {
                v0_0 = "已更新";
            } else {
                v0_0 = "NEW";
            }
            long v30_1 = v12_1;
            v26_1 = v2_2;
            androidx.compose.material.TextKt.Text--4IGK_g(v0_0, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.Modifier.Companion, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)))), v7_8, 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(vtmp22, v12_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0), v26_1, 0, 0, 65532);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v2_0 = v30_1;
        }
        androidx.compose.ui.Modifier v6_4 = v26_1.endRestartGroup();
        if (v6_4 != null) {
            v6_4.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialChgTagChipKt$MaterialChgTagChip$1(p39, v2_0, p43, p44));
            return;
        } else {
            return;
        }
    }
}

package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$GroupRenameRow$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic kotlin.jvm.functions.Function0 c;

    MaterialGroupManageSheetKt$GroupRenameRow$1(kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.MutableState p2, kotlin.jvm.functions.Function0 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.RowScope p54, androidx.compose.runtime.Composer p55, int p56)
    {
        kotlin.jvm.functions.Function0 v3_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "$this$GroupRowCard");
        if ((p56 & 14) != 0) {
            v3_7 = p56;
        } else {
            kotlin.jvm.functions.Function0 v3_4;
            if (!p55.changed(p54)) {
                v3_4 = 2;
            } else {
                v3_4 = 4;
            }
            v3_7 = (v3_4 | p56);
        }
        if (((v3_7 & 91) == 18) && (p55.getSkipping())) {
            p55.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-439820886, p56, -1, "com.yunke.helper.ui.newMain.material.components.GroupRenameRow.<anonymous> (MaterialGroupManageSheet.kt:390)");
            }
            int v13_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v21 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231617, p55, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_1, v21.Aa()), 0, 0, 0, 0, p55, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13_1, v21.Ba()), p55, 6);
            int v8_4 = com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRenameRow$lambda$13(this.b);
            String v2_14 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.text.TextStyle v22_1 = new androidx.compose.ui.text.TextStyle(v2_14.P1(), v21.Ag(), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932152, 0);
            androidx.compose.ui.graphics.SolidColor v15_1 = new androidx.compose.ui.graphics.SolidColor(v2_14.I0(), 0);
            androidx.compose.foundation.text.KeyboardOptions v23_0 = new androidx.compose.foundation.text.KeyboardOptions(0, 0, 0, androidx.compose.ui.text.input.ImeAction.Companion.getDone-eUduSuo(), 7, 0);
            String v2_0 = this.a;
            p55.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v3_1 = p55.changed(v2_0);
            float v4_0 = p55.rememberedValue();
            if ((v3_1 != null) || (v4_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_0 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRenameRow$1$1$1(v2_0);
                p55.updateRememberedValue(v4_0);
            }
            p55.endReplaceableGroup();
            androidx.compose.foundation.text.KeyboardActions v24_2 = new androidx.compose.foundation.text.KeyboardActions(((kotlin.jvm.functions.Function1) v4_0), 0, 0, 0, 0, 0, 62, 0);
            String v2_1 = v13_1;
            kotlin.jvm.functions.Function0 v3_6 = androidx.compose.foundation.layout.RowScope.weight$default(p54, v2_1, 1065353216, 0, 2, 0);
            boolean v1_1 = this.b;
            p55.startReplaceableGroup(1157296644);
            float v4_3 = p55.changed(v1_1);
            float v5_1 = p55.rememberedValue();
            if ((v4_3 != 0) || (v5_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_1 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRenameRow$1$2$1(v1_1);
                p55.updateRememberedValue(v5_1);
            }
            p55.endReplaceableGroup();
            androidx.compose.ui.Modifier$Companion v52 = v2_1;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(v8_4, ((kotlin.jvm.functions.Function1) v5_1), v3_6, 0, 0, v22_1, v23_0, v24_2, 1, 0, 0, 0, 0, 0, v15_1, 0, p55, 102236160, 24576, 48664);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRowIcon-6PoWaU8(2131231614, "完成", this.a, 0, 0, p55, 48, 24);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v52, v21.Ha()), p55, 6);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRowIcon-6PoWaU8(2131231615, "删除", this.c, v21.Ga(), v21.Fa(), p55, 27696, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

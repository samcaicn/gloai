package com.yunke.helper.ui.newMain.material;
final class MaterialEditActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.MaterialEditActivity a;

    MaterialEditActivity$setContentId$view$1$1(com.yunke.helper.ui.newMain.material.MaterialEditActivity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p12, int p13)
    {
        if (((p13 & 11) == 2) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-881953622, p13, -1, "com.yunke.helper.ui.newMain.material.MaterialEditActivity.setContentId.<anonymous>.<anonymous> (MaterialEditActivity.kt:39)");
            }
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v13_1 = this.a;
            p12.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_2 = p12.rememberedValue();
            Object v2_1 = androidx.compose.runtime.Composer.Companion;
            if (v1_2 == v2_1.getEmpty()) {
                v1_2 = new com.yunke.helper.ui.newMain.material.MaterialEditActivity$setContentId$view$1$1$onBack$1$1(v13_1);
                p12.updateRememberedValue(v1_2);
            }
            p12.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_1 = ((kotlin.jvm.functions.Function0) v1_2);
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v13_2 = this.a;
            p12.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_4 = p12.rememberedValue();
            if (v1_4 == v2_1.getEmpty()) {
                v1_4 = new com.yunke.helper.ui.newMain.material.MaterialEditActivity$setContentId$view$1$1$onGroupClick$1$1(com.yunke.helper.ui.newMain.material.MaterialEditActivity.J(v13_2));
                p12.updateRememberedValue(v1_4);
            }
            p12.endReplaceableGroup();
            kotlin.reflect.KFunction v1_6 = ((kotlin.reflect.KFunction) v1_4);
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v13_4 = this.a;
            p12.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v3_2 = p12.rememberedValue();
            if (v3_2 == v2_1.getEmpty()) {
                v3_2 = new com.yunke.helper.ui.newMain.material.MaterialEditActivity$setContentId$view$1$1$onSaveClick$1$1(com.yunke.helper.ui.newMain.material.MaterialEditActivity.J(v13_4));
                p12.updateRememberedValue(v3_2);
            }
            p12.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v3_4 = ((kotlin.reflect.KFunction) v3_2);
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v13_6 = this.a;
            p12.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v5_1 = p12.rememberedValue();
            if (v5_1 == v2_1.getEmpty()) {
                v5_1 = new com.yunke.helper.ui.newMain.material.MaterialEditActivity$setContentId$view$1$1$onShowToast$1$1(v13_6);
                p12.updateRememberedValue(v5_1);
            }
            p12.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v7_1 = ((kotlin.jvm.functions.Function1) v5_1);
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v13_7 = this.a;
            p12.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.material.MaterialEditActivity$setContentId$view$1$1$onFinish$1$1 v0_4 = p12.rememberedValue();
            if (v0_4 == v2_1.getEmpty()) {
                v0_4 = new com.yunke.helper.ui.newMain.material.MaterialEditActivity$setContentId$view$1$1$onFinish$1$1(v13_7);
                p12.updateRememberedValue(v0_4);
            }
            p12.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.MaterialEditScreen(com.yunke.helper.ui.newMain.material.MaterialEditActivity.J(this.a), v4_1, ((kotlin.jvm.functions.Function0) v1_6), ((kotlin.jvm.functions.Function0) v3_4), v7_1, ((kotlin.jvm.functions.Function1) v0_4), p12, 224696);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

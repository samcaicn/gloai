package com.yunke.helper.ui.newMain.material;
final class MaterialLibraryActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.MaterialLibraryActivity a;

    MaterialLibraryActivity$setContentId$view$1$1(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p15, int p16)
    {
        if (((p16 & 11) == 2) && (p15.getSkipping())) {
            p15.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(865871922, p16, -1, "com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.setContentId.<anonymous>.<anonymous> (MaterialLibraryActivity.kt:56)");
            }
            boolean v0_6 = this.a;
            p15.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v2_2 = p15.rememberedValue();
            kotlin.jvm.functions.Function0 v3_5 = androidx.compose.runtime.Composer.Companion;
            if (v2_2 == v3_5.getEmpty()) {
                v2_2 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onBack$1$1(v0_6);
                p15.updateRememberedValue(v2_2);
            }
            p15.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v2_5 = ((kotlin.jvm.functions.Function0) v2_2);
            boolean v0_7 = this.a;
            p15.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v4_2 = p15.rememberedValue();
            if (v4_2 == v3_5.getEmpty()) {
                v4_2 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onCreateMaterialClick$1$1(v0_7);
                p15.updateRememberedValue(v4_2);
            }
            p15.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v4_4 = ((kotlin.jvm.functions.Function0) v4_2);
            boolean v0_8 = this.a;
            p15.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v5_2 = p15.rememberedValue();
            if (v5_2 == v3_5.getEmpty()) {
                v5_2 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onEditMaterial$1$1(v0_8);
                p15.updateRememberedValue(v5_2);
            }
            p15.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v5_4 = ((kotlin.jvm.functions.Function1) v5_2);
            boolean v0_9 = this.a;
            p15.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v6_3 = p15.rememberedValue();
            if (v6_3 == v3_5.getEmpty()) {
                v6_3 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onManageGroupsClick$1$1(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.K(v0_9));
                p15.updateRememberedValue(v6_3);
            }
            p15.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v6_5 = ((kotlin.reflect.KFunction) v6_3);
            boolean v0_11 = this.a;
            p15.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v7_2 = p15.rememberedValue();
            if (v7_2 == v3_5.getEmpty()) {
                v7_2 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onDownloadMaterial$1$1(v0_11);
                p15.updateRememberedValue(v7_2);
            }
            p15.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v7_4 = ((kotlin.jvm.functions.Function1) v7_2);
            boolean v0_12 = this.a;
            p15.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v8_2 = p15.rememberedValue();
            if (v8_2 == v3_5.getEmpty()) {
                v8_2 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onShareMoments$1$1(v0_12);
                p15.updateRememberedValue(v8_2);
            }
            p15.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v8_4 = ((kotlin.jvm.functions.Function1) v8_2);
            boolean v0_13 = this.a;
            p15.startReplaceableGroup(-492369756);
            int v9_1 = p15.rememberedValue();
            if (v9_1 == v3_5.getEmpty()) {
                v9_1 = Boolean.valueOf(v0_13.getIntent().getBooleanExtra("extra_chat_direct_send", 0));
                p15.updateRememberedValue(v9_1);
            }
            p15.endReplaceableGroup();
            boolean v0_3 = ((Boolean) v9_1).booleanValue();
            int v9_3 = this.a;
            p15.startReplaceableGroup(-492369756);
            int v11_1 = p15.rememberedValue();
            if (v11_1 == v3_5.getEmpty()) {
                v11_1 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onForwardMaterial$1$1(v0_3, v9_3);
                p15.updateRememberedValue(v11_1);
            }
            p15.endReplaceableGroup();
            int v11_3 = ((kotlin.jvm.functions.Function1) v11_1);
            int v9_4 = this.a;
            p15.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v1_1 = p15.rememberedValue();
            if (v1_1 == v3_5.getEmpty()) {
                v1_1 = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onShowToast$1$1(v9_4);
                p15.updateRememberedValue(v1_1);
            }
            p15.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreen(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.K(this.a), v2_5, ((kotlin.jvm.functions.Function0) v6_5), v4_4, v5_4, v7_4, v8_4, v11_3, ((kotlin.jvm.functions.Function1) v1_1), (v0_3 ^ 1), p15, 115043768, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

package com.yunke.helper.ui.newMain.frag;
final class NewHomeFragment$onCreateView$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewHomeFragment a;

    NewHomeFragment$onCreateView$1$1(com.yunke.helper.ui.newMain.frag.NewHomeFragment p1)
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

    public final void invoke(androidx.compose.runtime.Composer p22, int p23)
    {
        if (((p23 & 11) == 2) && (p22.getSkipping())) {
            p22.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1671331916, p23, -1, "com.yunke.helper.ui.newMain.frag.NewHomeFragment.onCreateView.<anonymous>.<anonymous> (NewHomeFragment.kt:71)");
            }
            boolean v1_14 = ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.frag.NewHomeFragment.m(this.a).i(), 0, 0, 0, p22, 8, 7).getValue());
            androidx.paging.compose.LazyPagingItems v8 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(com.yunke.helper.ui.newMain.frag.NewHomeFragment.m(this.a).g(), 0, p22, 8, 1);
            kotlin.jvm.functions.Function1 v2_25 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v4_5 = p22.rememberedValue();
            kotlin.jvm.functions.Function0 v6_5 = androidx.compose.runtime.Composer.Companion;
            if (v4_5 == v6_5.getEmpty()) {
                v4_5 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onToolClick$1$1(v2_25);
                p22.updateRememberedValue(v4_5);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_7 = ((kotlin.reflect.KFunction) v4_5);
            kotlin.jvm.functions.Function1 v2_26 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v7_4 = p22.rememberedValue();
            if (v7_4 == v6_5.getEmpty()) {
                v7_4 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onAllToolsClick$1$1(v2_26);
                p22.updateRememberedValue(v7_4);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v7_6 = ((kotlin.reflect.KFunction) v7_4);
            kotlin.jvm.functions.Function1 v2_28 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v9_3 = p22.rememberedValue();
            if (v9_3 == v6_5.getEmpty()) {
                v9_3 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onSegmentChange$1$1(com.yunke.helper.ui.newMain.frag.NewHomeFragment.m(v2_28));
                p22.updateRememberedValue(v9_3);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v9_5 = ((kotlin.reflect.KFunction) v9_3);
            kotlin.jvm.functions.Function1 v2_30 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function2 v10_3 = p22.rememberedValue();
            if (v10_3 == v6_5.getEmpty()) {
                v10_3 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onStatCardClick$1$1(v2_30);
                p22.updateRememberedValue(v10_3);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function2 v10_5 = ((kotlin.reflect.KFunction) v10_3);
            kotlin.jvm.functions.Function1 v2_31 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v11_1 = p22.rememberedValue();
            if (v11_1 == v6_5.getEmpty()) {
                v11_1 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onNoticeClick$1$1(v2_31);
                p22.updateRememberedValue(v11_1);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v11_2 = ((kotlin.reflect.KFunction) v11_1);
            kotlin.jvm.functions.Function1 v2_0 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v12_1 = p22.rememberedValue();
            if (v12_1 == v6_5.getEmpty()) {
                v12_1 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onPermissionCheckClick$1$1(v2_0);
                p22.updateRememberedValue(v12_1);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v12_3 = ((kotlin.reflect.KFunction) v12_1);
            kotlin.jvm.functions.Function1 v2_2 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v13_1 = p22.rememberedValue();
            if (v13_1 == v6_5.getEmpty()) {
                v13_1 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onSelectRecommendFilter$1$1(com.yunke.helper.ui.newMain.frag.NewHomeFragment.m(v2_2));
                p22.updateRememberedValue(v13_1);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v13_3 = ((kotlin.reflect.KFunction) v13_1);
            kotlin.jvm.functions.Function1 v2_5 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v14_1 = p22.rememberedValue();
            if (v14_1 == v6_5.getEmpty()) {
                v14_1 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onViewAllClick$1$1(v2_5);
                p22.updateRememberedValue(v14_1);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v14_3 = ((kotlin.reflect.KFunction) v14_1);
            kotlin.jvm.functions.Function1 v2_6 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v15_1 = p22.rememberedValue();
            if (v15_1 == v6_5.getEmpty()) {
                v15_1 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onRecordUse$1$1(com.yunke.helper.ui.newMain.frag.NewHomeFragment.m(v2_6));
                p22.updateRememberedValue(v15_1);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v15_3 = ((kotlin.reflect.KFunction) v15_1);
            kotlin.jvm.functions.Function1 v2_8 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v3_3 = p22.rememberedValue();
            androidx.compose.runtime.Composer v16_0 = v1_14;
            if (v3_3 == v6_5.getEmpty()) {
                v3_3 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onDownloadMaterial$1$1(v2_8);
                p22.updateRememberedValue(v3_3);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v3_5 = ((kotlin.reflect.KFunction) v3_3);
            boolean v1_3 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v2_10 = p22.rememberedValue();
            int v17_0 = v3_5;
            if (v2_10 == v6_5.getEmpty()) {
                v2_10 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onShareMoments$1$1(v1_3);
                p22.updateRememberedValue(v2_10);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v2_12 = ((kotlin.reflect.KFunction) v2_10);
            boolean v1_4 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v3_8 = p22.rememberedValue();
            int v18_0 = v2_12;
            if (v3_8 == v6_5.getEmpty()) {
                v3_8 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onForwardMaterial$1$1(v1_4);
                p22.updateRememberedValue(v3_8);
            }
            p22.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v3_10 = ((kotlin.reflect.KFunction) v3_8);
            boolean v1_6 = this.a;
            p22.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v2_16 = p22.rememberedValue();
            if (v2_16 == v6_5.getEmpty()) {
                v2_16 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$onCreateView$1$1$onMsgClick$1$1(v1_6);
                p22.updateRememberedValue(v2_16);
            }
            p22.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen(v16_0, ((kotlin.jvm.functions.Function1) v9_5), ((kotlin.jvm.functions.Function1) v4_7), ((kotlin.jvm.functions.Function0) v7_6), ((kotlin.jvm.functions.Function2) v10_5), ((kotlin.jvm.functions.Function0) v11_2), ((kotlin.jvm.functions.Function0) v12_3), v8, ((kotlin.jvm.functions.Function1) v13_3), ((kotlin.jvm.functions.Function2) v15_3), ((kotlin.jvm.functions.Function1) v17_0), ((kotlin.jvm.functions.Function1) v18_0), ((kotlin.jvm.functions.Function1) v3_10), ((kotlin.jvm.functions.Function0) ((kotlin.reflect.KFunction) v2_16)), ((kotlin.jvm.functions.Function0) v14_3), p22, ((androidx.paging.compose.LazyPagingItems.$stable << 21) | 907767216), 28086, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

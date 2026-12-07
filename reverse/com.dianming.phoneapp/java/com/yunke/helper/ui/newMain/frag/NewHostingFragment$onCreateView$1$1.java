package com.yunke.helper.ui.newMain.frag;
final class NewHostingFragment$onCreateView$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewHostingFragment a;

    NewHostingFragment$onCreateView$1$1(com.yunke.helper.ui.newMain.frag.NewHostingFragment p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public static final synthetic Boolean a(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1.c(p0);
    }

    public static final synthetic void b(androidx.compose.runtime.MutableState p0, Boolean p1)
    {
        com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1.d(p0, p1);
        return;
    }

    private static final Boolean c(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue());
    }

    private static final void d(androidx.compose.runtime.MutableState p0, Boolean p1)
    {
        p0.setValue(p1);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p18, int p19)
    {
        if (((p19 & 11) == 2) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(115895590, p19, -1, "com.yunke.helper.ui.newMain.frag.NewHostingFragment.onCreateView.<anonymous>.<anonymous> (NewHostingFragment.kt:84)");
            }
            boolean v1_9 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.frag.NewHostingFragment.o(this.a).q(), 0, 0, 0, p18, 8, 7).getValue());
            com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2 v2_11 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(com.yunke.helper.ui.newMain.frag.NewHostingFragment.o(this.a).o(), 0, p18, 8, 1);
            int v3_8 = this.a;
            p18.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1 v4_5 = p18.rememberedValue();
            androidx.compose.runtime.Composer$Companion v15 = androidx.compose.runtime.Composer.Companion;
            if (v4_5 == v15.getEmpty()) {
                v4_5 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$onSettingClick$1$1(v3_8);
                p18.updateRememberedValue(v4_5);
            }
            p18.endReplaceableGroup();
            int v3_10 = ((kotlin.jvm.functions.Function0) v4_5);
            com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1 v4_7 = this.a;
            p18.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.frag.NewHostingFragment v6_3 = p18.rememberedValue();
            if (v6_3 == v15.getEmpty()) {
                v6_3 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$onToggleClick$1$1(v4_7);
                p18.updateRememberedValue(v6_3);
            }
            p18.endReplaceableGroup();
            com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1 v4_9 = ((kotlin.jvm.functions.Function0) v6_3);
            com.yunke.helper.ui.newMain.frag.NewHostingFragment v6_5 = this.a;
            p18.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v7_3 = p18.rememberedValue();
            if (v7_3 == v15.getEmpty()) {
                v7_3 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$onFindFriend$1$1(v6_5);
                p18.updateRememberedValue(v7_3);
            }
            p18.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v7_5 = ((kotlin.jvm.functions.Function1) v7_3);
            com.yunke.helper.ui.newMain.frag.NewHostingFragment v6_6 = this.a;
            p18.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v8_4 = p18.rememberedValue();
            if (v8_4 == v15.getEmpty()) {
                v8_4 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$onLookExtension$1$1(v6_6);
                p18.updateRememberedValue(v8_4);
            }
            p18.endReplaceableGroup();
            com.yunke.helper.ui.newMain.frag.NewHostingFragment v6_8 = ((kotlin.jvm.functions.Function1) v8_4);
            kotlin.jvm.functions.Function0 v8_6 = this.a;
            p18.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v9_1 = p18.rememberedValue();
            if (v9_1 == v15.getEmpty()) {
                v9_1 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$onAnalysisMore$1$1(v8_6);
                p18.updateRememberedValue(v9_1);
            }
            p18.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v9_2 = ((kotlin.jvm.functions.Function0) v9_1);
            kotlin.jvm.functions.Function0 v8_0 = this.a;
            p18.startReplaceableGroup(-492369756);
            androidx.compose.runtime.Composer v10_1 = p18.rememberedValue();
            if (v10_1 == v15.getEmpty()) {
                v10_1 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$onSnsMore$1$1(v8_0);
                p18.updateRememberedValue(v10_1);
            }
            p18.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v8_2 = ((kotlin.jvm.functions.Function0) v10_1);
            androidx.compose.runtime.Composer v10_3 = this.a;
            p18.startReplaceableGroup(-492369756);
            int v11_1 = p18.rememberedValue();
            if (v11_1 == v15.getEmpty()) {
                v11_1 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$onProfileClick$1$1(v10_3);
                p18.updateRememberedValue(v11_1);
            }
            p18.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeScreen(v1_9, v2_11, v3_10, v4_9, v7_5, v6_8, v9_2, v8_2, ((kotlin.jvm.functions.Function1) v11_1), p18, ((androidx.paging.compose.LazyPagingItems.$stable << 3) | 115043712));
            p18.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2 v2_2 = p18.rememberedValue();
            if (v2_2 == v15.getEmpty()) {
                v2_2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                p18.updateRememberedValue(v2_2);
            }
            p18.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v1_9.o(), new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1(v1_9, ((androidx.compose.runtime.MutableState) v2_2), this.a, 0), p18, 64);
            androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$2(this.a, 0), p18, 70);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

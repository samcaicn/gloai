package com.yunke.helper.compose.components;
public final class PagingComponentsKt {
    private static final int MIN_ITEMS_FOR_END_FOOTER = 5;
    private static final long PULL_MAX_SPIN_MS = 3000;

    public static final synthetic boolean access$rememberPagingPullRefreshState$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState$lambda$4(p0);
    }

    public static final synthetic void access$rememberPagingPullRefreshState$lambda$5(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState$lambda$5(p0, p1);
        return;
    }

    public static final synthetic int access$rememberPagingRefresher$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingRefresher$lambda$1(p0);
    }

    public static final synthetic void access$rememberPagingRefresher$lambda$2(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingRefresher$lambda$2(p0, p1);
        return;
    }

    public static final void pagingAppendFooter(androidx.compose.foundation.lazy.LazyListScope p2, androidx.paging.LoadState p3, int p4, kotlin.jvm.functions.Function0 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "append");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onRetry");
        if (!(p3 instanceof androidx.paging.LoadState$Loading)) {
            if (!(p3 instanceof androidx.paging.LoadState$Error)) {
                if (((p3 instanceof androidx.paging.LoadState$NotLoading)) && ((p3.getEndOfPaginationReached()) && (p4 > 5))) {
                    p2.item("end_footer", "appendFooter", com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt.INSTANCE.getLambda-2$ui_yxz_dRelease());
                }
                return;
            } else {
                p2.item("retry_footer", "appendFooter", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-649857762, 1, new com.yunke.helper.compose.components.PagingComponentsKt$a(p5)));
                return;
            }
        } else {
            p2.item("loading_footer", "appendFooter", com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt.INSTANCE.getLambda-1$ui_yxz_dRelease());
            return;
        }
    }

    public static final com.yunke.helper.compose.components.PagingPullRefreshUiState rememberPagingPullRefreshState(androidx.paging.compose.LazyPagingItems p10, kotlin.jvm.functions.Function0 p11, boolean p12, androidx.compose.runtime.Composer p13, int p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "pagingItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onRefresh");
        p13.startReplaceableGroup(-1671670714);
        int v3_0 = 0;
        if ((p15 & 4) != 0) {
            if (p10.getItemCount() != 0) {
                p12 = 0;
            } else {
                p12 = 1;
            }
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1671670714, p14, -1, "com.yunke.helper.compose.components.rememberPagingPullRefreshState (PagingComponents.kt:137)");
        }
        int v0_0 = (p14 & 14);
        p13.startReplaceableGroup(1157296644);
        int v6_1 = p13.changed(p10);
        androidx.compose.runtime.MutableState v7_0 = p13.rememberedValue();
        if ((v6_1 != 0) || (v7_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v7_0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
            p13.updateRememberedValue(v7_0);
        }
        p13.endReplaceableGroup();
        androidx.compose.runtime.MutableState v7_2 = ((androidx.compose.runtime.MutableState) v7_0);
        int v6_6 = p10.getLoadState().getRefresh();
        if ((com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState$lambda$4(v7_2)) || (((v6_6 instanceof androidx.paging.LoadState$Loading)) && (p12 == 0))) {
            v3_0 = 1;
        }
        p13.startReplaceableGroup(1157296644);
        int v12_2 = p13.changed(p11);
        int v2_3 = p13.rememberedValue();
        if ((v12_2 != 0) || (v2_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v2_3 = new com.yunke.helper.compose.components.PagingComponentsKt$c(p11, v7_2);
            p13.updateRememberedValue(v2_3);
        }
        p13.endReplaceableGroup();
        int v2_6 = ((kotlin.jvm.functions.Function0) v2_3);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(p10, new com.yunke.helper.compose.components.PagingComponentsKt$b(v7_2, p10, 0), p13, ((androidx.paging.compose.LazyPagingItems.$stable | 64) | v0_0));
        int v0_1 = v3_0;
        com.yunke.helper.compose.components.PagingPullRefreshUiState v10_2 = new com.yunke.helper.compose.components.PagingPullRefreshUiState(com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.rememberPullRefreshState-UuyPYSY(v0_1, v2_6, 0, 0, p13, 0, 12), v0_1);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p13.endReplaceableGroup();
        return v10_2;
    }

    private static final boolean rememberPagingPullRefreshState$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void rememberPagingPullRefreshState$lambda$5(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    public static final void rememberPagingRefresher(int p5, androidx.paging.compose.LazyPagingItems p6, androidx.compose.runtime.Composer p7, int p8)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "pagingItems");
        androidx.compose.runtime.ScopeUpdateScope v7_1 = p7.startRestartGroup(158975599);
        if ((p8 & 14) != 0) {
            v1_2 = p8;
        } else {
            int v1_1;
            if (!v7_1.changed(p5)) {
                v1_1 = 2;
            } else {
                v1_1 = 4;
            }
            v1_2 = (v1_1 | p8);
        }
        if ((p8 & 112) == 0) {
            com.yunke.helper.compose.components.PagingComponentsKt$d v3_2;
            if (!v7_1.changed(p6)) {
                v3_2 = 16;
            } else {
                v3_2 = 32;
            }
            v1_2 |= v3_2;
        }
        if (((v1_2 & 91) == 18) && (v7_1.getSkipping())) {
            v7_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(158975599, v1_2, -1, "com.yunke.helper.compose.components.rememberPagingRefresher (PagingComponents.kt:107)");
            }
            v7_1.startReplaceableGroup(-492369756);
            com.yunke.helper.compose.components.PagingComponentsKt$e v0_3 = v7_1.rememberedValue();
            if (v0_3 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v0_3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(p5), 0, 2, 0);
                v7_1.updateRememberedValue(v0_3);
            }
            v7_1.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(Integer.valueOf(p5), p6, new com.yunke.helper.compose.components.PagingComponentsKt$d(p5, p6, ((androidx.compose.runtime.MutableState) v0_3), 0), v7_1, ((((v1_2 & 14) | 512) | (androidx.paging.compose.LazyPagingItems.$stable << 3)) | (v1_2 & 112)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_2 = v7_1.endRestartGroup();
        if (v7_2 != null) {
            v7_2.updateScope(new com.yunke.helper.compose.components.PagingComponentsKt$e(p5, p6, p8));
            return;
        } else {
            return;
        }
    }

    private static final int rememberPagingRefresher$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void rememberPagingRefresher$lambda$2(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }
}

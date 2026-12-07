package com.yunke.helper.compose.components;
public final class DragReorderKt {

    public static final synthetic void access$ensureVisibleOnRelease(com.yunke.helper.compose.components.DragReorderState p0, int p1)
    {
        com.yunke.helper.compose.components.DragReorderKt.ensureVisibleOnRelease(p0, p1);
        return;
    }

    public static final androidx.compose.ui.Modifier dragReorderDetector(androidx.compose.ui.Modifier p2, com.yunke.helper.compose.components.DragReorderState p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "state");
        return androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(p2, p3, new com.yunke.helper.compose.components.DragReorderKt$a(p3, 0));
    }

    public static final androidx.compose.ui.Modifier dragReorderItem(androidx.compose.ui.Modifier p1, androidx.compose.foundation.lazy.LazyItemScope p2, com.yunke.helper.compose.components.DragReorderState p3, int p4)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "itemScope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "state");
        if (p3.a() != p4) {
            v0_1 = 0;
        } else {
            v0_1 = 1065353216;
        }
        androidx.compose.ui.Modifier v2_1;
        androidx.compose.ui.Modifier v1_2 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(androidx.compose.ui.ZIndexModifierKt.zIndex(p1, v0_1), new com.yunke.helper.compose.components.DragReorderKt$b(p3, p4));
        if (p3.a() != p4) {
            v2_1 = androidx.compose.foundation.lazy.LazyItemScope.animateItemPlacement$default(p2, androidx.compose.ui.Modifier.Companion, 0, 1, 0);
        } else {
            v2_1 = androidx.compose.ui.Modifier.Companion;
        }
        return v1_2.then(v2_1);
    }

    public static final float dragReorderListHeight-qDBjuR0(int p1, float p2, float p3, float p4, float p5)
    {
        return ((androidx.compose.ui.unit.Dp) kotlin.ranges.RangesKt.coerceIn(androidx.compose.ui.unit.Dp.box-impl(androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((p2 * ((float) p1))) + androidx.compose.ui.unit.Dp.constructor-impl((p3 * ((float) kotlin.ranges.RangesKt.coerceAtLeast((p1 - 1), 0))))))), androidx.compose.ui.unit.Dp.box-impl(p4), androidx.compose.ui.unit.Dp.box-impl(p5))).unbox-impl();
    }

    private static final void ensureVisibleOnRelease(com.yunke.helper.compose.components.DragReorderState p9, int p10)
    {
        kotlinx.coroutines.CoroutineScope v0 = p9.h();
        if (v0 != null) {
            int v1_2 = p9.d().getLayoutInfo();
            int v2_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) kotlin.collections.CollectionsKt.firstOrNull(v1_2.getVisibleItemsInfo()));
            if ((v2_1 == 0) || (v2_1.getOffset() >= v1_2.getViewportStartOffset())) {
                if (p10 >= 0) {
                    int v2_3 = v1_2.getVisibleItemsInfo().iterator();
                    while (v2_3.hasNext()) {
                        com.yunke.helper.compose.components.DragReorderKt$d v3_2 = v2_3.next();
                        if (((androidx.compose.foundation.lazy.LazyListItemInfo) v3_2).getIndex() == p10) {
                        }
                        int v6_1;
                        com.yunke.helper.compose.components.DragReorderKt$d v3_3 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v3_2);
                        int v2_4 = 0;
                        if ((v3_3 == null) || (v3_3.getOffset() >= v1_2.getViewportStartOffset())) {
                            v6_1 = 0;
                        } else {
                            v6_1 = 1;
                        }
                        if ((v3_3 != null) && ((v3_3.getOffset() + v3_3.getSize()) > v1_2.getViewportEndOffset())) {
                            v2_4 = 1;
                        }
                        if ((v3_3 == null) || ((v6_1 != 0) || (v2_4 != 0))) {
                            kotlinx.coroutines.BuildersKt.launch$default(v0, 0, 0, new com.yunke.helper.compose.components.DragReorderKt$d(p9, p10, 0), 3, 0);
                        }
                    }
                    v3_2 = 0;
                }
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(v0, 0, 0, new com.yunke.helper.compose.components.DragReorderKt$c(p9, v2_1, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public static final com.yunke.helper.compose.components.DragReorderState rememberDragReorder-TN_CM5M(androidx.compose.foundation.lazy.LazyListState p2, kotlin.jvm.functions.Function0 p3, float p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function1 p6, androidx.compose.runtime.Composer p7, int p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onMove");
        p7.startReplaceableGroup(893115636);
        if ((p9 & 16) != 0) {
            p6 = com.yunke.helper.compose.components.DragReorderKt$e.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(893115636, p8, -1, "com.yunke.helper.compose.components.rememberDragReorder (DragReorder.kt:91)");
        }
        p7.startReplaceableGroup(1157296644);
        Object v8_2 = p7.changed(p2);
        com.yunke.helper.compose.components.DragReorderState v9_3 = p7.rememberedValue();
        if ((v8_2 != null) || (v9_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v9_3 = new com.yunke.helper.compose.components.DragReorderState(p2);
            p7.updateRememberedValue(v9_3);
        }
        p7.endReplaceableGroup();
        com.yunke.helper.compose.components.DragReorderState v9_5 = ((com.yunke.helper.compose.components.DragReorderState) v9_3);
        v9_5.k(p3);
        v9_5.m(p5);
        v9_5.l(p6);
        v9_5.n(p4);
        p7.startReplaceableGroup(773894976);
        p7.startReplaceableGroup(-492369756);
        boolean v2_3 = p7.rememberedValue();
        if (v2_3 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller v3_4 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, p7));
            p7.updateRememberedValue(v3_4);
            v2_3 = v3_4;
        }
        p7.endReplaceableGroup();
        boolean v2_7 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) v2_3).getCoroutineScope();
        p7.endReplaceableGroup();
        v9_5.o(v2_7);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p7.endReplaceableGroup();
        return v9_5;
    }
}

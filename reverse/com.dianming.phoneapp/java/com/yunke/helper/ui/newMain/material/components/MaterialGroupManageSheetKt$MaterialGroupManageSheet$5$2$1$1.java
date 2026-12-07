package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    long b;
    int c;
    private synthetic Object d;
    final synthetic long e;
    final synthetic androidx.compose.foundation.lazy.LazyListState f;
    final synthetic androidx.compose.runtime.MutableState g;
    final synthetic androidx.compose.runtime.MutableState h;
    final synthetic androidx.compose.runtime.State i;
    final synthetic float j;
    final synthetic androidx.compose.runtime.State k;
    final synthetic androidx.compose.runtime.State l;

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1(long p1, androidx.compose.foundation.lazy.LazyListState p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5, androidx.compose.runtime.State p6, float p7, androidx.compose.runtime.State p8, androidx.compose.runtime.State p9, kotlin.coroutines.Continuation p10)
    {
        this.e = p1;
        this.f = p3;
        this.g = p4;
        this.h = p5;
        this.i = p6;
        this.j = p7;
        this.k = p8;
        this.l = p9;
        super(2, p10);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1 v0_1 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1(this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, p13);
        v0_1.d = p12;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.AwaitPointerEventScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p25)
    {
        kotlin.jvm.functions.Function1 v0_21;
        Boolean v1_1;
        Boolean v1_11;
        kotlin.jvm.functions.Function1 v0_4;
        Float v4_15;
        Boolean v1_7;
        boolean v2_15;
        float v5_21;
        kotlin.jvm.functions.Function1 v0_24;
        kotlin.jvm.functions.Function1 v0_2;
        androidx.compose.runtime.MutableState v6_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.functions.Function1 v0_20 = this.c;
        int v7_1 = 4;
        int v10_0 = 0;
        float v11_0 = 0;
        boolean v12_0 = 1;
        if (v0_20 == null) {
            kotlin.ResultKt.throwOnFailure(p25);
            v0_2 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
            this.d = v0_2;
            this.c = 1;
            v1_7 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(v0_2, 0, 0, this, 2, 0);
            if (v1_7 != v6_0) {
                Boolean v1_10 = ((androidx.compose.ui.input.pointer.PointerInputChange) v1_7);
                boolean v2_14 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1$graceFail$1(0);
                this.d = v0_2;
                this.a = v1_10;
                this.b = 200;
                this.c = 2;
                v2_15 = v0_2.withTimeoutOrNull(200, v2_14, this);
                if (v2_15 != v6_0) {
                    v5_21 = v0_2;
                    v4_15 = v1_10;
                    v0_21 = 200;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v2_15), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                        kotlin.jvm.functions.Function1 v0_23 = kotlin.ranges.RangesKt.coerceAtLeast((this.e - v0_21), 0);
                        boolean v2_21 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1$holdFail$1(0);
                        this.d = v5_21;
                        this.a = v4_15;
                        this.c = 3;
                        v0_24 = v5_21.withTimeoutOrNull(v0_23, v2_21, this);
                        if (v0_24 != v6_0) {
                            v1_11 = v5_21;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v0_24), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                                kotlin.jvm.functions.Function1 v0_33 = this.f.getLayoutInfo().getVisibleItemsInfo().iterator();
                                while (v0_33.hasNext()) {
                                    boolean v2_0 = v0_33.next();
                                    float v5_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v2_0);
                                    if ((androidx.compose.ui.geometry.Offset.getY-impl(v4_15.getPosition-F1C5BW0()) >= ((float) v5_1.getOffset())) && (androidx.compose.ui.geometry.Offset.getY-impl(v4_15.getPosition-F1C5BW0()) < ((float) (v5_1.getOffset() + v5_1.getSize())))) {
                                    }
                                    boolean v2_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v2_0);
                                    if (v2_1) {
                                        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$2(this.g, v2_1.getIndex());
                                        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$5(this.h, 0);
                                        v0_4 = v1_11;
                                        this.d = v0_4;
                                        this.a = v10_0;
                                        this.c = v7_1;
                                        v1_1 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(v0_4, v10_0, this, v12_0, v10_0);
                                        if (v1_1 == v6_0) {
                                            return v6_0;
                                        } else {
                                            Boolean v1_2 = ((androidx.compose.ui.input.pointer.PointerEvent) v1_1);
                                            boolean v2_3 = v1_2.getChanges();
                                            Float v4_0 = 0;
                                            if ((!v2_3) || (!v2_3.isEmpty())) {
                                                boolean v2_4 = v2_3.iterator();
                                                while (v2_4.hasNext()) {
                                                    if (((androidx.compose.ui.input.pointer.PointerInputChange) v2_4.next()).isConsumed()) {
                                                        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$2(this.g, -1);
                                                        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$5(this.h, v11_0);
                                                        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$8(this.i).invoke(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                                                    }
                                                }
                                                float v8_10 = this.f;
                                                int v9_4 = this.j;
                                                Integer v13_0 = this.g;
                                                androidx.compose.runtime.MutableState v14 = this.h;
                                                androidx.compose.runtime.State v15 = this.k;
                                                int v7_0 = this.l;
                                                boolean v2_7 = v1_2.getChanges().iterator();
                                                while (v2_7.hasNext()) {
                                                    androidx.compose.runtime.MutableState v6_5;
                                                    int v10_10;
                                                    androidx.compose.foundation.lazy.LazyListItemInfo v16_2 = ((androidx.compose.ui.input.pointer.PointerInputChange) v2_7.next());
                                                    Object v17_1 = v6_0;
                                                    float v5_8 = androidx.compose.ui.input.pointer.PointerEventKt.positionChange(v16_2);
                                                    boolean v19_1 = v12_0;
                                                    androidx.compose.runtime.MutableState v20 = v13_0;
                                                    if (androidx.compose.ui.geometry.Offset.equals-impl0(v5_8, androidx.compose.ui.geometry.Offset.Companion.getZero-F1C5BW0())) {
                                                        v10_10 = v4_0;
                                                        v6_5 = v20;
                                                    } else {
                                                        v16_2.consume();
                                                        boolean v12_3 = com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$1(v20);
                                                        Integer v13_2 = v8_10.getLayoutInfo().getVisibleItemsInfo();
                                                        androidx.compose.foundation.lazy.LazyListItemInfo v16_3 = v13_2.iterator();
                                                        int v18_1 = v4_0;
                                                        while (v16_3.hasNext()) {
                                                            if (((androidx.compose.foundation.lazy.LazyListItemInfo) v16_3.next()).getIndex() != v12_3) {
                                                                v18_1++;
                                                            } else {
                                                                int v10_1 = v18_1;
                                                            }
                                                            if ((v12_3) && (v10_1 >= 0)) {
                                                                Float v4_6;
                                                                androidx.compose.foundation.lazy.LazyListItemInfo v16_5 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v13_2.get(v10_1));
                                                                Float v4_2 = (v10_1 + 1);
                                                                int v21_3 = v11_0;
                                                                if (v4_2 >= v13_2.size()) {
                                                                    int v10_3 = (v10_1 - 1);
                                                                    if (v10_3 < 0) {
                                                                        v4_6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat((((float) v16_5.getSize()) + v9_4));
                                                                    } else {
                                                                        v4_6 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v16_5.getOffset() - ((androidx.compose.foundation.lazy.LazyListItemInfo) v13_2.get(v10_3)).getOffset()));
                                                                    }
                                                                } else {
                                                                    v4_6 = kotlin.coroutines.jvm.internal.Boxing.boxInt((((androidx.compose.foundation.lazy.LazyListItemInfo) v13_2.get(v4_2)).getOffset() - v16_5.getOffset()));
                                                                }
                                                                float v5_12;
                                                                Float v4_13 = v4_6.floatValue();
                                                                com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$5(v14, (com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$4(v14) + androidx.compose.ui.geometry.Offset.getY-impl(v5_8)));
                                                                if ((v12_3) || (com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$4(v14) >= v21_3)) {
                                                                    v5_12 = v21_3;
                                                                } else {
                                                                    v5_12 = v21_3;
                                                                    com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$5(v14, v5_12);
                                                                }
                                                                if ((v12_3 == kotlin.collections.CollectionsKt.getLastIndex(com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$6(v15))) && (com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$4(v14) > v5_12)) {
                                                                    com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$5(v14, v5_12);
                                                                }
                                                                float v5_15 = ((int) (com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$4(v14) / v4_13));
                                                                if (v5_15 == 0) {
                                                                    v6_5 = v20;
                                                                    v10_10 = 0;
                                                                } else {
                                                                    v10_10 = 0;
                                                                    float v5_17 = kotlin.ranges.RangesKt.coerceIn((v5_15 + v12_3), 0, kotlin.collections.CollectionsKt.getLastIndex(com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$6(v15)));
                                                                    if (v5_17 == v12_3) {
                                                                        v6_5 = v20;
                                                                    } else {
                                                                        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$7(v7_0).invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(v12_3), kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_17));
                                                                        v6_5 = v20;
                                                                        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$2(v6_5, v5_17);
                                                                    }
                                                                    com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$5(v14, (com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$4(v14) - (((float) (v5_17 - v12_3)) * v4_13)));
                                                                }
                                                            }
                                                        }
                                                        v10_1 = -1;
                                                    }
                                                    v13_0 = v6_5;
                                                    v4_0 = v10_10;
                                                    v6_0 = v17_1;
                                                    v12_0 = v19_1;
                                                    int v10 = 0;
                                                    v11_0 = 0;
                                                }
                                                Object v17_0 = v6_0;
                                                boolean v19_0 = v12_0;
                                                Boolean v1_5 = v1_2.getChanges();
                                                if ((v1_5 == null) || (!v1_5.isEmpty())) {
                                                    Boolean v1_6 = v1_5.iterator();
                                                    while (v1_6.hasNext()) {
                                                        if (((androidx.compose.ui.input.pointer.PointerInputChange) v1_6.next()).getPressed()) {
                                                            v6_0 = v17_0;
                                                            v12_0 = v19_0;
                                                            v7_1 = 4;
                                                            v10_0 = 0;
                                                            v11_0 = 0;
                                                        }
                                                    }
                                                }
                                                com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$2(this.g, -1);
                                                com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$5(this.h, 0);
                                                com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$8(this.i).invoke(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_0));
                                            }
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                                v2_0 = 0;
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v0_20 == 1) {
                v0_2 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                kotlin.ResultKt.throwOnFailure(p25);
                v1_7 = p25;
            } else {
                if (v0_20 == 2) {
                    v0_21 = this.b;
                    boolean v2_17 = ((androidx.compose.ui.input.pointer.PointerInputChange) this.a);
                    Float v4_17 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                    kotlin.ResultKt.throwOnFailure(p25);
                    v5_21 = v4_17;
                    v4_15 = v2_17;
                    v2_15 = p25;
                } else {
                    if (v0_20 == 3) {
                        kotlin.jvm.functions.Function1 v0_27 = ((androidx.compose.ui.input.pointer.PointerInputChange) this.a);
                        v1_11 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                        kotlin.ResultKt.throwOnFailure(p25);
                        v4_15 = v0_27;
                        v0_24 = p25;
                    } else {
                        if (v0_20 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_4 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                            kotlin.ResultKt.throwOnFailure(p25);
                            v1_1 = p25;
                        }
                    }
                }
            }
        }
        return v6_0;
    }
}

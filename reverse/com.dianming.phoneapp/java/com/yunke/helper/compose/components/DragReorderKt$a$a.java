package com.yunke.helper.compose.components;
final class DragReorderKt$a$a extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    long b;
    int c;
    private synthetic Object d;
    final synthetic long e;
    final synthetic com.yunke.helper.compose.components.DragReorderState f;
    final synthetic float g;

    DragReorderKt$a$a(long p1, com.yunke.helper.compose.components.DragReorderState p3, float p4, kotlin.coroutines.Continuation p5)
    {
        this.e = p1;
        this.f = p3;
        this.g = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.compose.components.DragReorderKt$a$a v0_1 = new com.yunke.helper.compose.components.DragReorderKt$a$a(this.e, this.f, this.g, p8);
        v0_1.d = p7;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.DragReorderKt$a$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.AwaitPointerEventScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p23)
    {
        com.yunke.helper.compose.components.DragReorderState v1_11;
        Float v5_19;
        int v0_20;
        int v0_2;
        int v4_3;
        boolean v2_18;
        com.yunke.helper.compose.components.DragReorderState v1_18;
        int v0_17;
        int v0_4;
        com.yunke.helper.compose.components.DragReorderState v1_1;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v0_16 = this.c;
        float v7_0 = 4;
        float v10_0 = 0;
        boolean v12_0 = 1;
        if (v0_16 == 0) {
            kotlin.ResultKt.throwOnFailure(p23);
            v0_2 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
            this.d = v0_2;
            this.c = 1;
            v1_11 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(v0_2, 0, 0, this, 2, 0);
            if (v1_11 != v6) {
                com.yunke.helper.compose.components.DragReorderState v1_17 = ((androidx.compose.ui.input.pointer.PointerInputChange) v1_11);
                boolean v2_17 = new com.yunke.helper.compose.components.DragReorderKt$a$a$a(0);
                this.d = v0_2;
                this.a = v1_17;
                this.b = 200;
                this.c = 2;
                v2_18 = v0_2.withTimeoutOrNull(200, v2_17, this);
                if (v2_18 != v6) {
                    v5_19 = v0_2;
                    v4_3 = v1_17;
                    v0_17 = 200;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v2_18), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                        int v0_19 = kotlin.ranges.RangesKt.coerceAtLeast((this.e - v0_17), 0);
                        boolean v2_24 = new com.yunke.helper.compose.components.DragReorderKt$a$a$b(0);
                        this.d = v5_19;
                        this.a = v4_3;
                        this.c = 3;
                        v0_20 = v5_19.withTimeoutOrNull(v0_19, v2_24, this);
                        if (v0_20 != v6) {
                            v1_18 = v5_19;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v0_20), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                                int v0_30 = this.f.d().getLayoutInfo().getVisibleItemsInfo().iterator();
                                while (v0_30.hasNext()) {
                                    boolean v2_0 = v0_30.next();
                                    Float v5_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v2_0);
                                    if ((androidx.compose.ui.geometry.Offset.getY-impl(v4_3.getPosition-F1C5BW0()) >= ((float) v5_1.getOffset())) && (androidx.compose.ui.geometry.Offset.getY-impl(v4_3.getPosition-F1C5BW0()) < ((float) (v5_1.getOffset() + v5_1.getSize())))) {
                                    }
                                    boolean v2_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v2_0);
                                    if (v2_1) {
                                        this.f.i(v2_1.getIndex());
                                        this.f.j(0);
                                        v0_4 = v1_18;
                                        this.d = v0_4;
                                        this.a = v10_0;
                                        this.c = v7_0;
                                        v1_1 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(v0_4, v10_0, this, v12_0, v10_0);
                                        if (v1_1 == v6) {
                                            return v6;
                                        } else {
                                            com.yunke.helper.compose.components.DragReorderState v1_2 = ((androidx.compose.ui.input.pointer.PointerEvent) v1_1);
                                            boolean v2_3 = v1_2.getChanges();
                                            Float v5_5 = -1;
                                            if ((!v2_3) || (!v2_3.isEmpty())) {
                                                boolean v2_4 = v2_3.iterator();
                                                while (v2_4.hasNext()) {
                                                    if (((androidx.compose.ui.input.pointer.PointerInputChange) v2_4.next()).isConsumed()) {
                                                        int v0_11 = this.f.a();
                                                        this.f.i(-1);
                                                        this.f.j(0);
                                                        this.f.e().invoke(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                                                        com.yunke.helper.compose.components.DragReorderKt.access$ensureVisibleOnRelease(this.f, v0_11);
                                                    }
                                                }
                                                float v8_10 = this.f;
                                                int v9_4 = this.g;
                                                boolean v2_8 = v1_2.getChanges().iterator();
                                                while (v2_8.hasNext()) {
                                                    Integer v13_2 = ((androidx.compose.ui.input.pointer.PointerInputChange) v2_8.next());
                                                    Integer v14_0 = androidx.compose.ui.input.pointer.PointerEventKt.positionChange(v13_2);
                                                    boolean v17_1 = v12_0;
                                                    if (!androidx.compose.ui.geometry.Offset.equals-impl0(v14_0, androidx.compose.ui.geometry.Offset.Companion.getZero-F1C5BW0())) {
                                                        v13_2.consume();
                                                        boolean v12_3 = v8_10.a();
                                                        Integer v13_5 = v8_10.d().getLayoutInfo().getVisibleItemsInfo();
                                                        androidx.compose.foundation.lazy.LazyListItemInfo v16_1 = v13_5.iterator();
                                                        int v18 = 0;
                                                        while (v16_1.hasNext()) {
                                                            if (((androidx.compose.foundation.lazy.LazyListItemInfo) v16_1.next()).getIndex() != v12_3) {
                                                                v18++;
                                                            } else {
                                                                float v7_1 = v18;
                                                            }
                                                            if ((v12_3) && (v7_1 >= 0)) {
                                                                Float v5_11;
                                                                androidx.compose.foundation.lazy.LazyListItemInfo v16_3 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v13_5.get(v7_1));
                                                                float v10_1 = (v7_1 + 1);
                                                                if (v10_1 >= v13_5.size()) {
                                                                    float v7_3 = (v7_1 - 1);
                                                                    if (v7_3 < 0) {
                                                                        v5_11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat((((float) v16_3.getSize()) + v9_4));
                                                                    } else {
                                                                        v5_11 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v16_3.getOffset() - ((androidx.compose.foundation.lazy.LazyListItemInfo) v13_5.get(v7_3)).getOffset()));
                                                                    }
                                                                } else {
                                                                    v5_11 = kotlin.coroutines.jvm.internal.Boxing.boxInt((((androidx.compose.foundation.lazy.LazyListItemInfo) v13_5.get(v10_1)).getOffset() - v16_3.getOffset()));
                                                                }
                                                                Float v5_18 = v5_11.floatValue();
                                                                v8_10.j((v8_10.b() + androidx.compose.ui.geometry.Offset.getY-impl(v14_0)));
                                                                if ((!v12_3) && (v8_10.b() < 0)) {
                                                                    v8_10.j(0);
                                                                }
                                                                if ((v12_3 == (((Number) v8_10.c().invoke()).intValue() - 1)) && (v8_10.b() > 0)) {
                                                                    v8_10.j(0);
                                                                }
                                                                float v7_21 = ((int) (v8_10.b() / v5_18));
                                                                if (v7_21 != 0) {
                                                                    float v7_23 = kotlin.ranges.RangesKt.coerceIn((v7_21 + v12_3), 0, (((Number) v8_10.c().invoke()).intValue() - 1));
                                                                    if (v7_23 != v12_3) {
                                                                        v8_10.f().invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(v12_3), kotlin.coroutines.jvm.internal.Boxing.boxInt(v7_23));
                                                                        v8_10.i(v7_23);
                                                                    }
                                                                    v8_10.j((v8_10.b() - (((float) (v7_23 - v12_3)) * v5_18)));
                                                                }
                                                            }
                                                        }
                                                        v7_1 = v5_5;
                                                    }
                                                    v12_0 = v17_1;
                                                    v5_5 = -1;
                                                    float v10 = 0;
                                                }
                                                boolean v17_0 = v12_0;
                                                com.yunke.helper.compose.components.DragReorderState v1_9 = v1_2.getChanges();
                                                if ((v1_9 == null) || (!v1_9.isEmpty())) {
                                                    com.yunke.helper.compose.components.DragReorderState v1_10 = v1_9.iterator();
                                                    while (v1_10.hasNext()) {
                                                        if (((androidx.compose.ui.input.pointer.PointerInputChange) v1_10.next()).getPressed()) {
                                                            v12_0 = v17_0;
                                                            v7_0 = 4;
                                                            v10_0 = 0;
                                                        }
                                                    }
                                                }
                                                int v0_13 = this.f.a();
                                                this.f.i(-1);
                                                this.f.j(0);
                                                this.f.e().invoke(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0));
                                                com.yunke.helper.compose.components.DragReorderKt.access$ensureVisibleOnRelease(this.f, v0_13);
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
            if (v0_16 == 1) {
                v0_2 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                kotlin.ResultKt.throwOnFailure(p23);
                v1_11 = p23;
            } else {
                if (v0_16 == 2) {
                    v0_17 = this.b;
                    boolean v2_20 = ((androidx.compose.ui.input.pointer.PointerInputChange) this.a);
                    int v4_5 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                    kotlin.ResultKt.throwOnFailure(p23);
                    v5_19 = v4_5;
                    v4_3 = v2_20;
                    v2_18 = p23;
                } else {
                    if (v0_16 == 3) {
                        int v0_23 = ((androidx.compose.ui.input.pointer.PointerInputChange) this.a);
                        v1_18 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                        kotlin.ResultKt.throwOnFailure(p23);
                        v4_3 = v0_23;
                        v0_20 = p23;
                    } else {
                        if (v0_16 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_4 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.d);
                            kotlin.ResultKt.throwOnFailure(p23);
                            v1_1 = p23;
                        }
                    }
                }
            }
        }
        return v6;
    }
}

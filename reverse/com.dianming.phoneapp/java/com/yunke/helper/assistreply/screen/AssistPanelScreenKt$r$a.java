package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$r$a extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    long b;
    int c;
    int d;
    private synthetic Object e;
    final synthetic float f;
    final synthetic kotlin.jvm.functions.Function0 g;
    final synthetic float h;
    final synthetic boolean i;

    AssistPanelScreenKt$r$a(float p1, kotlin.jvm.functions.Function0 p2, float p3, boolean p4, kotlin.coroutines.Continuation p5)
    {
        this.f = p1;
        this.g = p2;
        this.h = p3;
        this.i = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r$a v0_1 = new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r$a(this.f, this.g, this.h, this.i, p8);
        v0_1.e = p7;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.AwaitPointerEventScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p19)
    {
        float v1_4;
        float v11_0;
        int v0_7;
        float v1_6;
        float v4_3;
        IllegalStateException v5_1;
        int v0_0;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v0_10 = this.d;
        boolean v8_0 = 2;
        if (v0_10 == 0) {
            kotlin.ResultKt.throwOnFailure(p19);
            v0_0 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.e);
            this.e = v0_0;
            this.a = 0;
            this.d = 1;
            v1_4 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(v0_0, 0, 0, this, 2, 0);
            if (v1_4 != v6) {
                float v1_5 = ((androidx.compose.ui.input.pointer.PointerInputChange) v1_4);
                v4_3 = v1_5;
                v1_6 = v1_5.getPosition-F1C5BW0();
                v5_1 = v0_0;
                v0_7 = 0;
                this.e = v5_1;
                this.a = v4_3;
                this.b = v1_6;
                this.c = v0_7;
                this.d = v8_0;
                v11_0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(v5_1, 0, this, 1, 0);
                if (v11_0 == v6) {
                }
            }
        } else {
            if (v0_10 == 1) {
                v0_0 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.e);
                kotlin.ResultKt.throwOnFailure(p19);
                v1_4 = p19;
            } else {
                if (v0_10 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_7 = this.c;
                    v1_6 = this.b;
                    v4_3 = ((androidx.compose.ui.input.pointer.PointerInputChange) this.a);
                    v5_1 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.e);
                    kotlin.ResultKt.throwOnFailure(p19);
                    v11_0 = p19;
                    float v11_1 = ((androidx.compose.ui.input.pointer.PointerEvent) v11_0);
                    java.util.Iterator v12_1 = v11_1.getChanges().iterator();
                    while (v12_1.hasNext()) {
                        androidx.compose.ui.input.pointer.PointerInputChange v13_1 = v12_1.next();
                        if (androidx.compose.ui.input.pointer.PointerId.equals-impl0(((androidx.compose.ui.input.pointer.PointerInputChange) v13_1).getId-J3iCeTQ(), v4_3.getId-J3iCeTQ())) {
                        }
                        androidx.compose.ui.input.pointer.PointerInputChange v13_2 = ((androidx.compose.ui.input.pointer.PointerInputChange) v13_1);
                        if (v13_2 != null) {
                            int v7_6 = v11_1.getChanges();
                            if ((v7_6 == 0) || (!v7_6.isEmpty())) {
                                int v7_7 = v7_6.iterator();
                                while (v7_7.hasNext()) {
                                    if (((androidx.compose.ui.input.pointer.PointerInputChange) v7_7.next()).isConsumed()) {
                                        v0_0 = v5_1;
                                        v8_0 = 2;
                                    }
                                }
                            }
                            if (v13_2.getPressed()) {
                                if (v0_7 == 0) {
                                    int v7_11 = (androidx.compose.ui.geometry.Offset.getY-impl(v13_2.getPosition-F1C5BW0()) - androidx.compose.ui.geometry.Offset.getY-impl(v1_6));
                                    if (Math.abs(v7_11) >= this.h) {
                                        int v7_13;
                                        if (v7_11 <= 0) {
                                            v7_13 = 0;
                                        } else {
                                            v7_13 = 1;
                                        }
                                        if (v7_13 == this.i) {
                                            this.g.invoke();
                                            v0_7 = 1;
                                        }
                                    }
                                }
                                v8_0 = 2;
                            } else {
                                float v4_0 = (androidx.compose.ui.geometry.Offset.getY-impl(v13_2.getPosition-F1C5BW0()) - androidx.compose.ui.geometry.Offset.getY-impl(v1_6));
                                int v7_3 = (androidx.compose.ui.geometry.Offset.getX-impl(v13_2.getPosition-F1C5BW0()) - androidx.compose.ui.geometry.Offset.getX-impl(v1_6));
                                if ((v0_7 == 0) && ((Math.abs(v4_0) < this.f) && (Math.abs(v7_3) < this.f))) {
                                    this.g.invoke();
                                }
                            }
                        }
                    }
                    v13_1 = 0;
                }
            }
        }
        return v6;
    }
}

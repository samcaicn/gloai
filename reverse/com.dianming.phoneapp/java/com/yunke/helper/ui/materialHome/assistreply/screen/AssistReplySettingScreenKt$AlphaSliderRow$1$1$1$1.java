package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    float c;
    float d;
    int e;
    int f;
    private synthetic Object g;
    final synthetic float h;
    final synthetic kotlin.jvm.functions.Function1 i;
    final synthetic androidx.compose.runtime.MutableState j;
    final synthetic androidx.compose.ui.input.pointer.PointerInputScope k;

    AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1(float p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.MutableState p3, androidx.compose.ui.input.pointer.PointerInputScope p4, kotlin.coroutines.Continuation p5)
    {
        this.h = p1;
        this.i = p2;
        this.j = p3;
        this.k = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1 v0_1 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1(this.h, this.i, this.j, this.k, p8);
        v0_1.g = p7;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.AwaitPointerEventScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p17)
    {
        androidx.compose.ui.input.pointer.PointerInputChange v5_3;
        String v1_1;
        int v0_1;
        kotlin.jvm.functions.Function1 v4_4;
        androidx.compose.ui.input.pointer.AwaitPointerEventScope v10_2;
        int v0_0;
        float v2_1;
        String v1_3;
        float v11_3;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v0_8 = this.f;
        float v7_7 = 2;
        float v8_4 = 0;
        if (v0_8 == 0) {
            kotlin.ResultKt.throwOnFailure(p17);
            v0_0 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.g);
            this.g = v0_0;
            this.f = 1;
            v1_1 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(v0_0, 0, 0, this, 2, 0);
            if (v1_1 != v6) {
                String v1_2 = ((androidx.compose.ui.input.pointer.PointerInputChange) v1_1);
                v2_1 = androidx.compose.ui.geometry.Offset.getX-impl(v1_2.getPosition-F1C5BW0());
                v10_2 = v0_0;
                v0_1 = 0;
                v5_3 = v1_2;
                v1_3 = androidx.compose.ui.geometry.Offset.getY-impl(v1_2.getPosition-F1C5BW0());
                v4_4 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1$apply$1(this.i, this.j);
                this.g = v10_2;
                this.a = v5_3;
                this.b = v4_4;
                this.c = v2_1;
                this.d = v1_3;
                this.e = v0_1;
                this.f = v7_7;
                v11_3 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(v10_2, v8_4, this, 1, v8_4);
                if (v11_3 == v6) {
                    return v6;
                } else {
                    float v11_7 = ((androidx.compose.ui.input.pointer.PointerEvent) v11_3).getChanges().iterator();
                    while (v11_7.hasNext()) {
                        androidx.compose.ui.input.pointer.PointerInputChange v12_1 = v11_7.next();
                        if (!androidx.compose.ui.input.pointer.PointerId.equals-impl0(((androidx.compose.ui.input.pointer.PointerInputChange) v12_1).getId-J3iCeTQ(), v5_3.getId-J3iCeTQ())) {
                            float v8 = 0;
                        }
                        androidx.compose.ui.input.pointer.PointerInputChange v12_2 = ((androidx.compose.ui.input.pointer.PointerInputChange) v12_1);
                        if (v12_2 != null) {
                            if (v12_2.getPressed()) {
                                if (v0_1 == 0) {
                                    if (v12_2.isConsumed()) {
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                        float v7_14 = (androidx.compose.ui.geometry.Offset.getX-impl(v12_2.getPosition-F1C5BW0()) - v2_1);
                                        float v8_1 = (androidx.compose.ui.geometry.Offset.getY-impl(v12_2.getPosition-F1C5BW0()) - v1_3);
                                        if ((Math.abs(v7_14) <= this.h) || (Math.abs(v7_14) <= Math.abs(v8_1))) {
                                            if (Math.abs(v8_1) > this.h) {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            v0_1 = 1;
                                        }
                                    }
                                }
                                if (v0_1 != 0) {
                                    v4_4.invoke(kotlin.coroutines.jvm.internal.Boxing.boxFloat(com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1.a(this.k, androidx.compose.ui.geometry.Offset.getX-impl(v12_2.getPosition-F1C5BW0()))));
                                    v12_2.consume();
                                }
                                v7_7 = 2;
                                v8_4 = 0;
                            } else {
                                if ((v0_1 == 0) && (!v12_2.isConsumed())) {
                                    v4_4.invoke(kotlin.coroutines.jvm.internal.Boxing.boxFloat(com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1.a(this.k, v2_1)));
                                }
                            }
                        }
                    }
                    v12_1 = 0;
                }
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v0_8 == 1) {
                v0_0 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.g);
                kotlin.ResultKt.throwOnFailure(p17);
                v1_1 = p17;
            } else {
                if (v0_8 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_1 = this.e;
                    v1_3 = this.d;
                    v2_1 = this.c;
                    v4_4 = ((kotlin.jvm.functions.Function1) this.b);
                    v5_3 = ((androidx.compose.ui.input.pointer.PointerInputChange) this.a);
                    v10_2 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.g);
                    kotlin.ResultKt.throwOnFailure(p17);
                    v11_3 = p17;
                }
            }
        }
        return v6;
    }
}

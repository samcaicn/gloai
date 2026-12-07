package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1$holdFail$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1$holdFail$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1$holdFail$1 v0_1 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1$holdFail$1(p3);
        v0_1.b = p2;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1$holdFail$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.AwaitPointerEventScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p6)
    {
        androidx.compose.ui.input.pointer.AwaitPointerEventScope v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.ui.input.pointer.AwaitPointerEventScope v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            v1_1 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.b);
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_1 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.b);
                kotlin.ResultKt.throwOnFailure(p6);
                androidx.compose.ui.input.pointer.PointerInputChange v3_0 = ((androidx.compose.ui.input.pointer.PointerEvent) p6).getChanges();
                if ((v3_0 == null) || (!v3_0.isEmpty())) {
                    androidx.compose.ui.input.pointer.PointerInputChange v3_1 = v3_0.iterator();
                    while (v3_1.hasNext()) {
                        if (((androidx.compose.ui.input.pointer.PointerInputChange) v3_1.next()).isConsumed()) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                }
                androidx.compose.ui.input.pointer.PointerInputChange v3_2 = ((androidx.compose.ui.input.pointer.PointerEvent) p6).getChanges();
                if ((v3_2 == null) || (!v3_2.isEmpty())) {
                    androidx.compose.ui.input.pointer.PointerInputChange v3_3 = v3_2.iterator();
                    while (v3_3.hasNext()) {
                        if (((androidx.compose.ui.input.pointer.PointerInputChange) v3_3.next()).getPressed()) {
                            java.util.Iterator v6_6 = ((androidx.compose.ui.input.pointer.PointerEvent) p6).getChanges().iterator();
                            while (v6_6.hasNext()) {
                                ((androidx.compose.ui.input.pointer.PointerInputChange) v6_6.next()).consume();
                            }
                            this.b = v1_1;
                            this.a = 1;
                            p6 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(v1_1, 0, this, 1, 0);
                            if (p6 == v0_0) {
                                return v0_0;
                            }
                        }
                    }
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        }
    }
}

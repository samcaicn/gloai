package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic androidx.compose.foundation.lazy.LazyListState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic androidx.compose.runtime.State f;
    final synthetic androidx.compose.runtime.State g;
    final synthetic androidx.compose.runtime.State h;

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1(androidx.compose.foundation.lazy.LazyListState p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.State p4, androidx.compose.runtime.State p5, androidx.compose.runtime.State p6, kotlin.coroutines.Continuation p7)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        this.f = p4;
        this.g = p5;
        this.h = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1 v0_1 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1(this.c, this.d, this.e, this.f, this.g, this.h, p10);
        v0_1.b = p9;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p15)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        float v1_2 = this.a;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p15);
            kotlin.Unit v15_6 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1 v3_1 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1$1(v15_6.getViewConfiguration().getLongPressTimeoutMillis(), this.c, this.d, this.e, this.f, v15_6.toPx-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Ca()), this.g, this.h, 0);
            this.a = 1;
            if (androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(v15_6, v3_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p15);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

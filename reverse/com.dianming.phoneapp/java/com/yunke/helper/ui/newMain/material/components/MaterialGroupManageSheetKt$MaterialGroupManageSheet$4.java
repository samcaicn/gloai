package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic java.util.List c;
    final synthetic androidx.compose.foundation.lazy.LazyListState d;
    final synthetic kotlin.jvm.functions.Function0 e;

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$4(int p1, java.util.List p2, androidx.compose.foundation.lazy.LazyListState p3, kotlin.jvm.functions.Function0 p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$4(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$4) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$4 v6;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            if ((this.b > 0) && (!this.c.isEmpty())) {
                androidx.compose.foundation.lazy.LazyListState v3 = this.d;
                int v4 = kotlin.collections.CollectionsKt.getLastIndex(this.c);
                this.a = 1;
                v6 = this;
                if (androidx.compose.foundation.lazy.LazyListState.scrollToItem$default(v3, v4, 0, this, 2, 0) != v0_0) {
                    v6.e.invoke();
                } else {
                    return v0_0;
                }
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
                v6 = this;
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$ZoomableImage$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic boolean c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic kotlin.jvm.functions.Function0 f;

    MediaViewerKt$ZoomableImage$1$1(boolean p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, kotlin.jvm.functions.Function0 p4, kotlin.coroutines.Continuation p5)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        this.f = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1 v0_1 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1(this.c, this.d, this.e, this.f, p8);
        v0_1.b = p7;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.runtime.MutableState v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            androidx.compose.ui.input.pointer.PointerInputScope v3_1 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1$1 v4_0 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1$1(this.c, this.d, this.e);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1$2 v7_1 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1$2(this.f);
            this.a = 1;
            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(v3_1, v4_0, 0, 0, v7_1, this, 6, 0) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p12);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

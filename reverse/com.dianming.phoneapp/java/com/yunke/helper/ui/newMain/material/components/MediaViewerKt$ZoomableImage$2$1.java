package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$ZoomableImage$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic boolean c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;

    MediaViewerKt$ZoomableImage$2$1(boolean p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$2$1 v0_1 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$2$1(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.runtime.MutableState v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            androidx.compose.ui.input.pointer.PointerInputScope v3_1 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            if (this.c) {
                com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$2$1$1 v5_1 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$2$1$1(this.d, this.e);
                this.a = 1;
                if (androidx.compose.foundation.gestures.TransformGestureDetectorKt.detectTransformGestures$default(v3_1, 0, v5_1, this, 1, 0) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

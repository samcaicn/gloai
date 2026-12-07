package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$VideoContent$3$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic android.media.MediaPlayer c;
    final synthetic androidx.compose.runtime.MutableState d;

    MediaViewerKt$VideoContent$3$1$2(android.media.MediaPlayer p1, androidx.compose.runtime.MutableState p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$1$2 v0_1 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$1$2(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$1$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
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
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$1$2$1 v7_0 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$1$2$1(v3_1, this.c, this.d);
            this.a = 1;
            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(v3_1, 0, 0, 0, v7_0, this, 7, 0) == v0_0) {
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

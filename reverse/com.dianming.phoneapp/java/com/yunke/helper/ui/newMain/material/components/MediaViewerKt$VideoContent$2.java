package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$VideoContent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.media.MediaPlayer b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;

    MediaViewerKt$VideoContent$2(android.media.MediaPlayer p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$2(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        if ((v1_0 != 0) && (v1_0 != 1)) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p6);
            while ((com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$15(this.c)) && (!com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$24(this.d))) {
                try {
                    long v3_0 = ((long) this.b.getCurrentPosition());
                } catch (IllegalStateException) {
                    v3_0 = 0;
                }
                com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$19(this.e, v3_0);
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, this) == v0_0) {
                    return v0_0;
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}

package com.yunke.helper.compose.components;
final class MediaPickerKt$b$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic com.yunke.helper.compose.components.MediaKind c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic android.content.Context e;
    final synthetic android.net.Uri f;

    MediaPickerKt$b$a(kotlin.jvm.functions.Function1 p1, com.yunke.helper.compose.components.MediaKind p2, kotlin.jvm.functions.Function1 p3, android.content.Context p4, android.net.Uri p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.compose.components.MediaPickerKt$b$a(this.b, this.c, this.d, this.e, this.f, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.MediaPickerKt$b$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.jvm.functions.Function1 v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.compose.components.MediaPickerKt$b$a$a v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            kotlin.Unit v8_6 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.compose.components.MediaPickerKt$b$a$a v1_0 = new com.yunke.helper.compose.components.MediaPickerKt$b$a$a(this.c, this.e, this.f, 0);
            this.a = 1;
            p8 = kotlinx.coroutines.BuildersKt.withContext(v8_6, v1_0, this);
            if (p8 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
            }
        }
        if (((com.yunke.helper.compose.components.PickedMedia) p8) != null) {
            this.d.invoke(((com.yunke.helper.compose.components.PickedMedia) p8));
        } else {
            this.b.invoke(this.c);
        }
        return kotlin.Unit.INSTANCE;
    }
}

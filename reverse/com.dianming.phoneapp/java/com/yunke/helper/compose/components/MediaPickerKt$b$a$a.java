package com.yunke.helper.compose.components;
final class MediaPickerKt$b$a$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.compose.components.MediaKind c;
    final synthetic android.content.Context d;
    final synthetic android.net.Uri e;

    MediaPickerKt$b$a$a(com.yunke.helper.compose.components.MediaKind p1, android.content.Context p2, android.net.Uri p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.compose.components.MediaPickerKt$b$a$a v0_1 = new com.yunke.helper.compose.components.MediaPickerKt$b$a$a(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.MediaPickerKt$b$a$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            try {
                String v7_3 = kotlin.Result.constructor-impl(com.yunke.common.utils.z.b(this.d, this.e.toString()));
            } catch (String v7_4) {
                v7_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_4));
            }
            com.yunke.helper.compose.components.PickedMedia v1_0 = 0;
            if (kotlin.Result.isFailure-impl(v7_3)) {
                v7_3 = 0;
            }
            String v7_7 = ((String) v7_3);
            if ((v7_7 != null) && (!kotlin.text.StringsKt.isBlank(v7_7))) {
                com.yunke.helper.compose.components.MediaKind v0_5 = this.c;
                String v2_0 = com.yunke.helper.utils.TaskPushFileUtils.a;
                String v3_1 = v2_0.e(this.d, this.e);
                if (v3_1 == null) {
                    v3_1 = new java.io.File(v7_7).getName();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "TaskPushFileUtils.getFil…       ?: File(path).name");
                v1_0 = new com.yunke.helper.compose.components.PickedMedia(v0_5, v7_7, v3_1, v2_0.a(this.d, this.e));
            }
            return v1_0;
        }
    }
}

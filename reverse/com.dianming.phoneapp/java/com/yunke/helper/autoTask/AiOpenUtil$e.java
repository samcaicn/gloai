package com.yunke.helper.autoTask;
final class AiOpenUtil$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AiOpenUtil$e(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.autoTask.AiOpenUtil$e(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiOpenUtil$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            try {
                String v0_2 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append(v0_2);
                v2_1.append(java.io.File.separator);
                v2_1.append("Android/yunke/disableVoip");
                Boolean v4_2 = new java.io.File(v2_1.toString()).exists();
            } catch (Exception) {
                v4_2 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_2);
        }
    }
}

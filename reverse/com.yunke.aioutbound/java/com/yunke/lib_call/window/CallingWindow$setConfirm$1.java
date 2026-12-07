package com.yunke.lib_call.window;
final class CallingWindow$setConfirm$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $count;
    int label;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$setConfirm$1(com.yunke.lib_call.window.CallingWindow p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.this$0 = p1;
        this.$count = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.lib_call.window.CallingWindow$setConfirm$1(this.this$0, this.$count, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$setConfirm$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            android.widget.TextView v3_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.this$0.getMViewBinding());
            if (v3_2 != null) {
                android.widget.TextView v3_3 = v3_2.tvConfirm;
                if (v3_3 != null) {
                    String v2_1 = this.$count;
                    StringBuilder v0_2 = new StringBuilder("确定（");
                    v0_2.append(v2_1);
                    v0_2.append("s）");
                    v3_3.setText(v0_2.toString());
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}

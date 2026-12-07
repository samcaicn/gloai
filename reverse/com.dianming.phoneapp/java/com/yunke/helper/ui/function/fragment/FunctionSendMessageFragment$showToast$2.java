package com.yunke.helper.ui.function.fragment;
final class FunctionSendMessageFragment$showToast$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic long b;
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment c;
    final synthetic String d;

    FunctionSendMessageFragment$showToast$2(long p1, com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p3, String p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p3;
        this.d = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$showToast$2(this.b, this.c, this.d, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$showToast$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            long v3 = this.b;
            if (v3 > 0) {
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(v3, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
            }
        }
        if (this.c.isAdded()) {
            kotlin.Unit v8_7 = this.c.b;
            if (v8_7 != null) {
                com.yunke.common.util.a.b(v8_7, this.d);
                kotlin.Unit v8_8 = this.d;
                String v0_4 = new StringBuilder();
                v0_4.append("-----发消息异常--");
                v0_4.append(v8_8);
                com.yunke.util.j.c("发消息异常", v0_4.toString());
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }
}

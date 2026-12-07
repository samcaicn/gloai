package com.yunke.helper.script.util;
final class WechatScriptUtil$y extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic kotlin.jvm.internal.Ref$IntRef b;

    WechatScriptUtil$y(kotlin.jvm.internal.Ref$IntRef p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.util.WechatScriptUtil$y(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.util.WechatScriptUtil$y) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            com.yunke.rpa.api.By.a.f();
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        this.b.element = com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.b("com.tencent.mm", "微信");
        kotlin.Unit v4_6 = com.yunke.helper.script.Script.a.n();
        String v0_5 = this.b.element;
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("获取个数");
        v1_4.append(v0_5);
        com.yunke.util.j.a(v4_6, v1_4.toString());
        return kotlin.Unit.INSTANCE;
    }
}

package com.yunke.helper.script.util;
final class WechatScriptUtil$h0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.graphics.Rect b;

    WechatScriptUtil$h0(android.graphics.Rect p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.util.WechatScriptUtil$h0(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.util.WechatScriptUtil$h0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(400, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        kotlin.Unit v4_3 = this.b;
        if (v4_3 != null) {
            com.yunke.helper.script.util.WechatScriptUtil.c(com.yunke.helper.script.util.WechatScriptUtil.a, v4_3);
            kotlin.Unit v4_4 = this.b;
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("---scrollNotificationPopup---在横幅范围内上滑 bounds=");
            v0_4.append(v4_4);
            com.yunke.util.j.d(v0_4.toString());
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.util.j.d("---scrollNotificationPopup---未找到横幅通知节点，本次不滑动（避免误触下方列表）");
            return kotlin.Unit.INSTANCE;
        }
    }
}

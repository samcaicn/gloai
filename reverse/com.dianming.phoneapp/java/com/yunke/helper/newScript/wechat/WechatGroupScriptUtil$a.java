package com.yunke.helper.newScript.wechat;
final class WechatGroupScriptUtil$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    int c;
    final synthetic com.yunke.common.net.request.TaskCompleteBody d;

    WechatGroupScriptUtil$a(com.yunke.common.net.request.TaskCompleteBody p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$a(this.d, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v10_1;
        int v2_3;
        int v4_4;
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_4 = this.c;
        if (v2_4 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            Object v10_12 = com.yunke.helper.script.Script.a.n();
            int v2_1 = com.yunke.util.GsonUtils.a.d(this.d);
            int v4_2 = new StringBuilder();
            v4_2.append("---addTaskLog---");
            v4_2.append(v2_1);
            com.yunke.util.j.c(v10_12, v4_2.toString());
            v10_1 = 0;
            v2_3 = 1;
        } else {
            if (v2_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_3 = this.b;
                v4_4 = ((com.yunke.common.net.entity.TaskLog) this.a);
                kotlin.ResultKt.throwOnFailure(p10);
                v10_1 = v4_4;
                v2_3++;
            }
        }
        if (v2_3 >= 4) {
            return v10_1;
        } else {
            try {
                v4_4 = ((com.yunke.common.net.entity.TaskLog) com.yunke.common.net.d.with().O0(this.d).execute().body());
            } catch (int v4_10) {
                v4_4 = v10_1;
                Object v10_4 = v4_10;
                long v5_6 = com.yunke.helper.script.Script.a.n();
                Object v10_8 = v10_4.getMessage();
                StringBuilder v6_2 = new StringBuilder();
                v6_2.append("---addTaskLog第");
                v6_2.append(v2_3);
                v6_2.append("次上报异常---");
                v6_2.append(v10_8);
                com.yunke.util.j.c(v5_6, v6_2.toString());
                if (v2_3 >= 3) {
                } else {
                    this.a = v4_4;
                    this.b = v2_3;
                    this.c = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, this) != v1) {
                    } else {
                        return v1;
                    }
                }
            }
            if (v4_4 == 0) {
                try {
                    Object v10_6 = com.yunke.helper.script.Script.a.n();
                    long v5_3 = new StringBuilder();
                    v5_3.append("---addTaskLog第");
                    v5_3.append(v2_3);
                    v5_3.append("次响应为空---");
                    com.yunke.util.j.c(v10_6, v5_3.toString());
                } catch (Object v10_4) {
                }
            } else {
                return v4_4;
            }
        }
    }
}

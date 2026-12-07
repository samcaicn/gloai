package com.yunke.helper.script.wechat;
final class WechatMassTextingScript$b0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic int b;
    final synthetic com.yunke.helper.script.wechat.WechatMassTextingScript c;

    WechatMassTextingScript$b0(com.yunke.helper.script.wechat.WechatMassTextingScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.script.wechat.WechatMassTextingScript$b0 v0_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$b0(this.c, p4);
        v0_1.b = ((Number) p3).intValue();
        return v0_1;
    }

    public final Object invoke(int p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatMassTextingScript$b0) this.create(Integer.valueOf(p1), p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((Number) p1).intValue(), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.helper.script.wechat.WechatMassTextingScript$b0 v7_1;
        com.yunke.helper.script.wechat.WechatMassTextingScript v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatMassTextingScript v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            Object v11_7 = this.b;
            com.yunke.helper.script.wechat.WechatMassTextingScript v1_0 = com.yunke.helper.script.wechat.WechatMassTextingScript.m0(this.c);
            com.yunke.helper.script.util.WechatScriptUtil v4_0 = this.c;
            if ((v1_0 == null) || (!v1_0.isEmpty())) {
                com.yunke.helper.script.wechat.WechatMassTextingScript v1_1 = v1_0.iterator();
                while (v1_1.hasNext()) {
                    if (!com.yunke.helper.script.wechat.WechatMassTextingScript.n0(v4_0).contains(((String) v1_1.next()))) {
                        com.yunke.helper.script.wechat.WechatMassTextingScript v1_3 = this.c;
                        com.yunke.helper.script.util.WechatScriptUtil v4_2 = new StringBuilder();
                        v4_2.append("第 ");
                        v4_2.append(v11_7);
                        v4_2.append(" 批发送失败,执行复位");
                        com.yunke.helper.script.wechat.WechatMassTextingScript.q0(v1_3, v4_2.toString());
                        this.a = 1;
                        v7_1 = this;
                        if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, this, 2, 0) != v0_0) {
                            v7_1.a = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                                return v0_0;
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
            com.yunke.helper.script.wechat.WechatMassTextingScript v0_1 = this.c;
            com.yunke.helper.script.wechat.WechatMassTextingScript v1_5 = new StringBuilder();
            v1_5.append("第 ");
            v1_5.append(v11_7);
            v1_5.append(" 批失败但所有标签已处理完毕,跳过复位(后续 backToHome 会统一处理)");
            com.yunke.helper.script.wechat.WechatMassTextingScript.q0(v0_1, v1_5.toString());
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p11);
                v7_1 = this;
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p11);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsgSuspend$l extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.util.WechatFileUtil$FileType b;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef c;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef d;

    WechatWorkGetSendPrivateMsgSuspend$l(com.yunke.util.WechatFileUtil$FileType p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$l(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$l) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备获取公共内容");
                String v1_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
                String v3_1 = this.b;
                this.a = 1;
                p6 = com.yunke.util.WechatFileUtil.a.j(v1_0, v3_1, "企微", this);
                if (p6 != v0_0) {
                    if (((kotlin.Pair) p6) == null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "协程测试结果 - 未找到文件");
                    } else {
                        StringBuilder v2_2;
                        String v0_4 = ((String) ((kotlin.Pair) p6).component1());
                        String v6_8 = ((String) ((kotlin.Pair) p6).component2());
                        String v1_2 = this.c;
                        if (!android.text.TextUtils.isEmpty(v0_4)) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                            v2_2 = v0_4;
                        } else {
                            v2_2 = "";
                        }
                        v1_2.element = v2_2;
                        this.d.element = v6_8;
                        String v1_5 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v2_4 = new StringBuilder();
                        v2_4.append("协程测试结果 - 文件路径: ");
                        v2_4.append(v0_4);
                        v2_4.append(", 文件类型: ");
                        v2_4.append(v6_8);
                        com.yunke.util.j.a(v1_5, v2_4.toString());
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (String v6_11) {
            String v0_7 = com.yunke.helper.script.Script.a.n();
            String v6_12 = v6_11.getMessage();
            String v1_7 = new StringBuilder();
            v1_7.append("协程执行异常: ");
            v1_7.append(v6_12);
            com.yunke.util.j.a(v0_7, v1_7.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}

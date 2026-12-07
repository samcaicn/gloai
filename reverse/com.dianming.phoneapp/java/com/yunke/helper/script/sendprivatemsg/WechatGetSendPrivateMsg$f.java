package com.yunke.helper.script.sendprivatemsg;
final class WechatGetSendPrivateMsg$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.util.WechatFileUtil$FileType b;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef c;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef d;

    WechatGetSendPrivateMsg$f(com.yunke.util.WechatFileUtil$FileType p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$f(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$f v5;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p9);
            try {
                StringBuilder v2_6 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "mContext");
                String v3_0 = this.b;
                this.a = 1;
                v5 = this;
            } catch (String v0_1) {
                String v9_3 = v0_1;
                String v0_9 = com.yunke.helper.script.Script.a.n();
                String v9_11 = v9_3.getMessage();
                String v1_7 = new StringBuilder();
                v1_7.append("协程执行异常: ");
                v1_7.append(v9_11);
                com.yunke.util.j.a(v0_9, v1_7.toString());
            }
            p9 = com.yunke.util.WechatFileUtil.k(com.yunke.util.WechatFileUtil.a, v2_6, v3_0, 0, this, 4, 0);
            if (p9 != v0_0) {
                if (((kotlin.Pair) p9) == null) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "协程测试结果 - 未找到文件");
                } else {
                    StringBuilder v2_2;
                    String v0_6 = ((String) ((kotlin.Pair) p9).component1());
                    String v9_8 = ((String) ((kotlin.Pair) p9).component2());
                    String v1_1 = v5.c;
                    if (!android.text.TextUtils.isEmpty(v0_6)) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                        v2_2 = v0_6;
                    } else {
                        v2_2 = "";
                    }
                    v1_1.element = v2_2;
                    v5.d.element = v9_8;
                    String v1_4 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("协程测试结果 - 文件路径: ");
                    v2_4.append(v0_6);
                    v2_4.append(", 文件类型: ");
                    v2_4.append(v9_8);
                    com.yunke.util.j.a(v1_4, v2_4.toString());
                }
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                try {
                    kotlin.ResultKt.throwOnFailure(p9);
                    v5 = this;
                } catch (String v0_3) {
                    v9_3 = v0_3;
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

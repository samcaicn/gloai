package com.yunke.helper.ui.wxWindows;
final class WechatHomeWindowActivity$startTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic String c;
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity d;
    final synthetic String e;

    WechatHomeWindowActivity$startTask$1(String p1, com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public static synthetic void a(String p0, kotlin.jvm.internal.Ref$ObjectRef p1)
    {
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startTask$1.b(p0, p1);
        return;
    }

    private static final void b(String p2, kotlin.jvm.internal.Ref$ObjectRef p3)
    {
        com.yunke.helper.script.Script.a.N(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startTask$1$1$1(p2, p3), "获取客户信息");
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startTask$1(this.c, this.d, this.e, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startTask$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v6_4;
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = this.b;
        try {
            if (v1_3 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                v6_4 = new kotlin.jvm.internal.Ref$ObjectRef();
                String v1_9 = this.c;
                v6_4.element = v1_9;
                if (!android.text.TextUtils.isEmpty(((CharSequence) v1_9))) {
                    new android.os.Handler().postDelayed(new com.yunke.helper.ui.wxWindows.q(this.e, v6_4), 500);
                    this.d.finish();
                } else {
                    String v1_2 = kotlinx.coroutines.Dispatchers.getIO();
                    long v3_1 = new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startTask$1$slCode$1(0);
                    this.a = v6_4;
                    this.b = 1;
                    String v1_4 = kotlinx.coroutines.BuildersKt.withContext(v1_2, v3_1, this);
                    if (v1_4 != v0_0) {
                        v0_1 = v6_4;
                        p6 = v1_4;
                        if (!android.text.TextUtils.isEmpty(((String) p6))) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(((String) p6), "slCode");
                            v0_1.element = ((String) p6);
                            v6_4 = v0_1;
                        } else {
                            com.yunke.common.util.a.b(this.d, "获取授权码异常");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_1 = ((kotlin.jvm.internal.Ref$ObjectRef) this.a);
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (String v6_8) {
            String v6_9 = v6_8.getMessage();
            String v0_8 = new StringBuilder();
            v0_8.append("执行任务异常: ");
            v0_8.append(v6_9);
            com.yunke.util.j.c("startTask", v0_8.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}

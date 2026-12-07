package com.yunke.rpa.business.scripts.wechatvideo;
final class WechatVideoErrorHandler$onFoundBackToLauncher$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.scripts.wechatvideo.e this$0;

    public WechatVideoErrorHandler$onFoundBackToLauncher$1(com.yunke.rpa.business.scripts.wechatvideo.e p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundBackToLauncher$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundBackToLauncher$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p11);
                String v11_7 = this.this$0;
                com.yunke.api.live.errlog.ErrorLogUploadRepository v3_1 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.base.YKAppContext v4 = com.yunke.base.YKAppContext.Companion.getContext();
                String v5 = v11_7.a;
                this.label = 1;
                if (v3_1.i(v4, v5, com.yunke.api.live.model.LivePlatform.WX_VIDEO, "platform_info", "视频号直播中回到了桌面，请检查是否需要恢复直播", this) != v0_0) {
                    com.yunke.base.utils.UsageUtils$Companion.getUsageEventsInLast5Minutes$default(com.yunke.base.utils.UsageUtils.Companion, 0, 1, 0);
                    String v11_5 = com.yunke.base.utils.l.a.b();
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("isKeyguardLocked = ");
                    v0_3.append(v11_5);
                    Object[] v0_5 = new Object[0];
                    timber.log.Timber.a.a(v0_3.toString(), v0_5);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v10_2 = new IllegalStateException;
                    v10_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_2;
                } else {
                    kotlin.e.b(p11);
                }
            }
        } catch (Object[] v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        return kotlin.l.a;
    }
}

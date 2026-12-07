package com.yunke.rpa.business.scripts.kuaishou;
final class KSErrorHandler$onFoundBackToLauncher$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.scripts.kuaishou.a this$0;

    public KSErrorHandler$onFoundBackToLauncher$1(com.yunke.rpa.business.scripts.kuaishou.a p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.kuaishou.KSErrorHandler$onFoundBackToLauncher$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.kuaishou.KSErrorHandler$onFoundBackToLauncher$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext$Companion v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p13);
                timber.log.Timber$a v13_3 = this.this$0;
                com.yunke.base.utils.UsageUtils$Companion.getUsageEventsInLast5Minutes$default(com.yunke.base.utils.UsageUtils.Companion, 0, 1, 0);
                String v3_1 = com.yunke.base.utils.l.a.b();
                Object[] v4_1 = new StringBuilder();
                v4_1.append("isKeyguardLocked = ");
                v4_1.append(v3_1);
                Object[] v4_3 = new Object[0];
                timber.log.Timber.a.a(v4_1.toString(), v4_3);
                com.yunke.api.live.errlog.ErrorLogUploadRepository v5_2 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.base.YKAppContext v6 = com.yunke.base.YKAppContext.Companion.getContext();
                String v7 = v13_3.a;
                this.label = 1;
                if (v5_2.i(v6, v7, com.yunke.api.live.model.LivePlatform.KS, "others", "直播中回到桌面", this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v12_2 = new IllegalStateException;
                    v12_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_2;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (Throwable v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        return kotlin.l.a;
    }
}

package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundBackToLauncher$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DYErrorHandler$onFoundBackToLauncher$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundBackToLauncher$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundBackToLauncher$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.errlog.ErrorLogUploadRepository v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p9);
                com.yunke.api.live.errlog.ErrorLogUploadRepository v1_1 = 0;
                com.yunke.base.utils.UsageUtils$Companion.getUsageEventsInLast5Minutes$default(com.yunke.base.utils.UsageUtils.Companion, 0, 1, 0);
                String v3_1 = com.yunke.base.utils.l.a.b();
                com.yunke.api.live.model.LivePlatform v4_1 = new StringBuilder();
                v4_1.append("isKeyguardLocked = ");
                v4_1.append(v3_1);
                com.yunke.api.live.model.LivePlatform v4_3 = new Object[0];
                timber.log.Timber.a.a(v4_1.toString(), v4_3);
                com.yunke.base.YKAppContext v9_3 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                if (v9_3 != null) {
                    v1_1 = v9_3.getRealRoomCode();
                }
                String v3_3 = v1_1;
                com.yunke.api.live.errlog.ErrorLogUploadRepository v1_3 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.base.YKAppContext v9_5 = com.yunke.base.YKAppContext.Companion.getContext();
                this.label = 1;
                if (v1_3.i(v9_5, v3_3, com.yunke.api.live.model.LivePlatform.DY, "others", "直播中回到桌面", this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    Object v8_2 = new IllegalStateException;
                    v8_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_2;
                } else {
                    kotlin.e.b(p9);
                }
            }
        } catch (Throwable v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        return kotlin.l.a;
    }
}

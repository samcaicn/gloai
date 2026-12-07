package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onHandleBdTuringLiveDetectGuide$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DYErrorHandler$onHandleBdTuringLiveDetectGuide$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleBdTuringLiveDetectGuide$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleBdTuringLiveDetectGuide$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        try {
            if (v1 == 0) {
                kotlin.e.b(p11);
                com.yunke.base.YKAppContext$Companion v11_2;
                com.yunke.base.YKAppContext$Companion v11_1 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                if (v11_1 == null) {
                    v11_2 = 0;
                } else {
                    v11_2 = v11_1.getRealRoomCode();
                }
                int v5 = v11_2;
                com.yunke.api.live.errlog.ErrorLogUploadRepository v3_1 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.base.YKAppContext v4 = com.yunke.base.YKAppContext.Companion.getContext();
                this.label = 1;
                if (v3_1.i(v4, v5, com.yunke.api.live.model.LivePlatform.DY, "platform_warning", "图灵验证提醒", this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1 != 1) {
                    Object v10_2 = new IllegalStateException;
                    v10_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_2;
                } else {
                    kotlin.e.b(p11);
                }
            }
        } catch (Throwable v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        return kotlin.l.a;
    }
}

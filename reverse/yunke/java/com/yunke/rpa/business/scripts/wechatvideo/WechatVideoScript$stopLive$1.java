package com.yunke.rpa.business.scripts.wechatvideo;
final class WechatVideoScript$stopLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public WechatVideoScript$stopLive$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$stopLive$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$stopLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.errlog.ErrorLogUploadRepository v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p9);
                com.yunke.api.live.errlog.ErrorLogUploadRepository v1_2 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                timber.log.Timber$a v9_1 = com.yunke.base.YKAppContext.Companion.getContext();
                this.label = 1;
                if (v1_2.i(v9_1, com.yunke.rpa.business.scripts.wechatvideo.g.f, com.yunke.api.live.model.LivePlatform.WX_VIDEO, "platform_warning", "请手动关播", this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v8_2 = new IllegalStateException;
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

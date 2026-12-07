package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundInteractionTips$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $text;
    Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.scripts.douyin.b this$0;

    public DYErrorHandler$onFoundInteractionTips$1(com.yunke.rpa.business.scripts.douyin.b p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$text = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundInteractionTips$1(this.this$0, this.$text, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundInteractionTips$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        timber.log.Timber$a v10_0;
        Throwable v4_0;
        Object v1 = kotlin.coroutines.intrinsics.a.e();
        Throwable v0_0 = this.label;
        try {
            if (v0_0 == null) {
                kotlin.e.b(p12);
                Throwable v12_4 = this.this$0;
                Throwable v0_8 = this.$text;
                try {
                    int v6;
                    com.yunke.base.YKAppContext v5_2 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                } catch (Throwable v0_3) {
                    v10_0 = this;
                    v4_0 = v12_4;
                    Throwable v12_1 = v0_3;
                    timber.log.Timber.a.s(v12_1);
                    v10_0.L$0 = 0;
                    v10_0.label = 2;
                    if (com.yunke.rpa.business.scripts.douyin.b.b(v4_0, v10_0) != v1) {
                        com.yunke.api.live.LiveConfig.a.p0(System.currentTimeMillis());
                    } else {
                        return v1;
                    }
                }
                if (v5_2 == null) {
                    v6 = 0;
                } else {
                    try {
                        v6 = v5_2.getRealRoomCode();
                    } catch (Throwable v0_1) {
                        v10_0 = this;
                        v4_0 = v12_4;
                        v12_1 = v0_1;
                    }
                }
                Throwable v4_2 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                timber.log.Timber$a v10_2 = new StringBuilder();
                v10_2.append(v0_8);
                Throwable v0_2 = v10_2.toString();
                this.L$0 = v12_4;
                this.label = 1;
                v10_0 = this;
                try {
                    if (v4_2.i(com.yunke.base.YKAppContext.Companion.getContext(), v6, com.yunke.api.live.model.LivePlatform.DY, "platform_warning", v0_2, this) != v1) {
                        v4_0 = v12_4;
                    }
                } catch (Throwable v0_3) {
                }
            } else {
                if (v0_0 == 1) {
                    v4_0 = ((com.yunke.rpa.business.scripts.douyin.b) this.L$0);
                    try {
                        kotlin.e.b(p12);
                        v10_0 = this;
                    } catch (Throwable v0_5) {
                        v12_1 = v0_5;
                        v10_0 = this;
                    }
                } else {
                    if (v0_0 != 2) {
                        Object v11_5 = new IllegalStateException;
                        v11_5("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_5;
                    } else {
                        kotlin.e.b(p12);
                    }
                }
            }
        } catch (Throwable v0_6) {
            timber.log.Timber.a.s(v0_6);
        }
        return kotlin.l.a;
    }
}

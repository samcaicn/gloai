package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$handleViolation$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $errorType;
    final synthetic String $text;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.rpa.business.scripts.douyin.b this$0;

    public DYErrorHandler$handleViolation$1(com.yunke.rpa.business.scripts.douyin.b p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$errorType = p2;
        this.$text = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$handleViolation$1(this.this$0, this.$errorType, this.$text, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$handleViolation$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Long v12_3;
        com.yunke.api.live.model.LiveInfo v10_0;
        Throwable v0_1;
        String v4_0;
        int v1_0 = kotlin.coroutines.intrinsics.a.e();
        Throwable v0_5 = this.label;
        Long v2 = 0;
        try {
            if (v0_5 == null) {
                kotlin.e.b(p13);
                String v13_13 = this.this$0;
                Throwable v0_12 = this.$errorType;
                long v5_0 = this.$text;
                try {
                    int v6_3;
                    int v6_2 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                } catch (Throwable v0_9) {
                    v10_0 = this;
                    v4_0 = v13_13;
                    String v13_9 = v0_9;
                    timber.log.Timber.a.s(v13_9);
                    Long v12_11 = com.yunke.live.YKLiveService.Companion;
                    String v13_11 = v12_11.getInstance().getLivingInfo();
                    if (v13_11 != null) {
                        String v13_12 = v13_11.getTaskInfo();
                        if (v13_12 != null) {
                            v2 = d4.a.d(v13_12.getTaskId());
                        }
                    }
                    Long v12_14;
                    Long v12_13 = v12_11.getInstance().getLivingInfo();
                    if (v12_13 == null) {
                        v12_14 = "";
                    } else {
                        v12_14 = v12_13.getLiveTaskId();
                        if (v12_14 == null) {
                        }
                    }
                    v0_1 = v12_14;
                    v10_0.L$0 = v2;
                    v10_0.L$1 = v0_1;
                    v10_0.label = 2;
                    if (com.yunke.rpa.business.scripts.douyin.b.b(v4_0, v10_0) != v1_0) {
                        v12_3 = v2;
                        if (!com.yunke.api.home.f.a.a()) {
                            Throwable v0_2 = new Object[0];
                            timber.log.Timber.a.r("违规通知，已关闭自动下播", v0_2);
                        } else {
                            com.yunke.rpa.YKRpaService.Companion.getInstance().stopLive(v12_3, v0_1);
                            Throwable v0_3 = new Object[0];
                            timber.log.Timber.a.r("违规通知，结束直播", v0_3);
                        }
                    } else {
                        return v1_0;
                    }
                }
                if (v6_2 == 0) {
                    v6_3 = 0;
                } else {
                    try {
                        v6_3 = v6_2.getRealRoomCode();
                    } catch (Throwable v0_6) {
                        v10_0 = this;
                        v4_0 = v13_13;
                        v13_9 = v0_6;
                    }
                }
                String v4_2 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.api.live.model.LiveInfo v10_1 = v5_0;
                StringBuilder v11_1 = new StringBuilder();
                v11_1.append(v0_12);
                v11_1.append(":");
                v11_1.append(v10_1);
                Throwable v0_8 = v11_1.toString();
                this.L$0 = v13_13;
                this.label = 1;
                v10_0 = this;
                try {
                    if (v4_2.i(com.yunke.base.YKAppContext.Companion.getContext(), v6_3, com.yunke.api.live.model.LivePlatform.DY, "platform_error", v0_8, this) != v1_0) {
                        v4_0 = v13_13;
                    }
                } catch (Throwable v0_9) {
                }
            } else {
                if (v0_5 == 1) {
                    v4_0 = ((com.yunke.rpa.business.scripts.douyin.b) this.L$0);
                    try {
                        kotlin.e.b(p13);
                        v10_0 = this;
                    } catch (Throwable v0_11) {
                        v13_9 = v0_11;
                        v10_0 = this;
                    }
                } else {
                    if (v0_5 != 2) {
                        Long v12_1 = new IllegalStateException;
                        v12_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v12_1;
                    } else {
                        v0_1 = ((String) this.L$1);
                        v12_3 = ((Long) this.L$0);
                        kotlin.e.b(p13);
                    }
                }
            }
        } catch (Throwable v0_4) {
            timber.log.Timber.a.s(v0_4);
        }
        return kotlin.l.a;
    }
}

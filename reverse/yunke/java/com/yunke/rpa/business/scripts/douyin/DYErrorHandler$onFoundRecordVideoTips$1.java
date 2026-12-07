package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundRecordVideoTips$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $text;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.rpa.business.scripts.douyin.b this$0;

    public DYErrorHandler$onFoundRecordVideoTips$1(com.yunke.rpa.business.scripts.douyin.b p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$text = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRecordVideoTips$1(this.this$0, this.$text, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRecordVideoTips$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        com.yunke.api.live.model.LiveInfo v10_0;
        Throwable v0_1;
        String v4_0;
        Long v11_2;
        int v1_0 = kotlin.coroutines.intrinsics.a.e();
        Throwable v0_5 = this.label;
        Long v2 = 0;
        try {
            if (v0_5 == null) {
                kotlin.e.b(p12);
                String v12_12 = this.this$0;
                Throwable v0_11 = this.$text;
                try {
                    int v6;
                    long v5_2 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                } catch (Throwable v0_8) {
                    v10_0 = this;
                    v4_0 = v12_12;
                    String v12_8 = v0_8;
                    timber.log.Timber.a.s(v12_8);
                    Long v11_10 = com.yunke.live.YKLiveService.Companion;
                    String v12_10 = v11_10.getInstance().getLivingInfo();
                    if (v12_10 != null) {
                        String v12_11 = v12_10.getTaskInfo();
                        if (v12_11 != null) {
                            v2 = d4.a.d(v12_11.getTaskId());
                        }
                    }
                    Long v11_13;
                    Long v11_12 = v11_10.getInstance().getLivingInfo();
                    if (v11_12 == null) {
                        v11_13 = "";
                    } else {
                        v11_13 = v11_12.getLiveTaskId();
                        if (v11_13 == null) {
                        }
                    }
                    v0_1 = v11_13;
                    v10_0.L$0 = v2;
                    v10_0.L$1 = v0_1;
                    v10_0.label = 2;
                    if (com.yunke.rpa.business.scripts.douyin.b.b(v4_0, v10_0) != v1_0) {
                        v11_2 = v2;
                        if (!com.yunke.api.home.f.a.a()) {
                            Throwable v0_2 = new Object[0];
                            timber.log.Timber.a.r("违规通知，已关闭自动下播", v0_2);
                        } else {
                            com.yunke.rpa.YKRpaService.Companion.getInstance().stopLive(v11_2, v0_1);
                            Throwable v0_3 = new Object[0];
                            timber.log.Timber.a.r("违规通知，结束直播", v0_3);
                        }
                    } else {
                        return v1_0;
                    }
                }
                if (v5_2 == 0) {
                    v6 = 0;
                } else {
                    try {
                        v6 = v5_2.getRealRoomCode();
                    } catch (Throwable v0_6) {
                        v10_0 = this;
                        v4_0 = v12_12;
                        v12_8 = v0_6;
                    }
                }
                String v4_2 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                com.yunke.api.live.model.LiveInfo v10_2 = new StringBuilder();
                v10_2.append(v0_11);
                Throwable v0_7 = v10_2.toString();
                this.L$0 = v12_12;
                this.label = 1;
                v10_0 = this;
                try {
                    if (v4_2.i(com.yunke.base.YKAppContext.Companion.getContext(), v6, com.yunke.api.live.model.LivePlatform.DY, "platform_error", v0_7, this) != v1_0) {
                        v4_0 = v12_12;
                    }
                } catch (Throwable v0_8) {
                }
            } else {
                if (v0_5 == 1) {
                    v4_0 = ((com.yunke.rpa.business.scripts.douyin.b) this.L$0);
                    try {
                        kotlin.e.b(p12);
                        v10_0 = this;
                    } catch (Throwable v0_10) {
                        v12_8 = v0_10;
                        v10_0 = this;
                    }
                } else {
                    if (v0_5 != 2) {
                        Long v11_15 = new IllegalStateException;
                        v11_15("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_15;
                    } else {
                        v0_1 = ((String) this.L$1);
                        v11_2 = ((Long) this.L$0);
                        kotlin.e.b(p12);
                    }
                }
            }
        } catch (Throwable v0_4) {
            timber.log.Timber.a.s(v0_4);
        }
        return kotlin.l.a;
    }
}

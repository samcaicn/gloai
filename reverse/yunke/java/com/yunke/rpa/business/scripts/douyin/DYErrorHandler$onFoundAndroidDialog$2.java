package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundAndroidDialog$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DYErrorHandler$onFoundAndroidDialog$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundAndroidDialog$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundAndroidDialog$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext$Companion v1_0 = this.label;
        Long v2 = 0;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p11);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1000, this) != v0_0) {
                    int v5;
                    String v11_4 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                    if (v11_4 == null) {
                        v5 = 0;
                    } else {
                        v5 = v11_4.getRealRoomCode();
                    }
                    com.yunke.api.live.errlog.ErrorLogUploadRepository v3_1 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                    com.yunke.base.YKAppContext v4_0 = com.yunke.base.YKAppContext.Companion.getContext();
                    this.label = 2;
                    if (v3_1.i(v4_0, v5, com.yunke.api.live.model.LivePlatform.DY, "platform_room_banned", "房间被封禁", this) != v0_0) {
                        Object v10_4 = com.yunke.rpa.YKRpaService.Companion.getInstance();
                        String v11_8 = com.yunke.live.YKLiveService.Companion;
                        long v0_2 = v11_8.getInstance().getLivingInfo();
                        if (v0_2 != 0) {
                            long v0_3 = v0_2.getTaskInfo();
                            if (v0_3 != 0) {
                                v2 = d4.a.d(v0_3.getTaskId());
                            }
                        }
                        String v11_11;
                        String v11_10 = v11_8.getInstance().getLivingInfo();
                        if (v11_10 == null) {
                            v11_11 = "";
                        } else {
                            v11_11 = v11_10.getLiveTaskId();
                            if (v11_11 == null) {
                            }
                        }
                        v10_4.stopLive(v2, v11_11);
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.e.b(p11);
                } else {
                    if (v1_0 != 2) {
                        Object v10_2 = new IllegalStateException;
                        v10_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_2;
                    } else {
                        kotlin.e.b(p11);
                    }
                }
            }
        } catch (long v0_5) {
            timber.log.Timber.a.s(v0_5);
        }
        return kotlin.l.a;
    }
}

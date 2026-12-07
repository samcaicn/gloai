package com.yunke.rpa.business;
final class RPAManager$onStopLiveFailed$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $errorText;
    final synthetic boolean $forceStop;
    final synthetic String $liveTaskId;
    final synthetic String $pkg;
    final synthetic Long $taskId;
    final synthetic boolean $uploadError;
    Object L$0;
    int label;

    public RPAManager$onStopLiveFailed$1(Long p1, String p2, boolean p3, boolean p4, String p5, String p6, kotlin.coroutines.c p7)
    {
        this.$taskId = p1;
        this.$liveTaskId = p2;
        this.$uploadError = p3;
        this.$forceStop = p4;
        this.$pkg = p5;
        this.$errorText = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.rpa.business.RPAManager$onStopLiveFailed$1(this.$taskId, this.$liveTaskId, this.$uploadError, this.$forceStop, this.$pkg, this.$errorText, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$onStopLiveFailed$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p28)
    {
        Object v0_3;
        Object v7 = kotlin.coroutines.intrinsics.a.e();
        Object v0_4 = this.label;
        try {
            if (v0_4 == null) {
                kotlin.e.b(p28);
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                Object v0_2 = this.$taskId;
                if (v0_2 == null) {
                    v0_3 = 0;
                } else {
                    v0_3 = new com.yunke.rpa.model.db.EndLiveEntity(v0_2.longValue(), this.$liveTaskId, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16380, 0);
                }
                if (v0_3 == null) {
                    com.yunke.rpa.business.d.e(v0_3);
                    if (this.$uploadError) {
                        String v5 = this.$errorText;
                        String v4_2;
                        Object v0_8 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                        String v4_0 = com.yunke.rpa.business.d.c;
                        if (v4_0 == null) {
                            v4_2 = com.yunke.api.live.model.LivePlatform.CUSTOM;
                        } else {
                            String v4_1 = v4_0.getTaskInfo();
                            if (v4_1 == null) {
                            } else {
                                v4_2 = v4_1.getLivePlatform();
                                if (v4_2 == null) {
                                }
                            }
                        }
                        this.L$0 = 0;
                        this.label = 2;
                        if (v0_8.i(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.rpa.business.d.d, v4_2, "script_error", v5, this) == v7) {
                            return v7;
                        }
                    }
                } else {
                    this.L$0 = v0_3;
                    this.label = 1;
                    if (com.yunke.rpa.data.d.e(v0_3, this) != v7) {
                    }
                }
            } else {
                if (v0_4 == 1) {
                    v0_3 = ((com.yunke.rpa.model.db.EndLiveEntity) this.L$0);
                    kotlin.e.b(p28);
                } else {
                    if (v0_4 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(p28);
                    }
                }
            }
        } catch (Object v0_12) {
            timber.log.Timber.a.s(v0_12);
        }
        if (this.$forceStop) {
            com.yunke.rpa.business.scripts.c.d(this.$pkg, 0);
        }
        return kotlin.l.a;
    }
}

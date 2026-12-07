package com.yunke.rpa.business.scripts;
final class AIScript$startPlatform$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic j4.l $onFailed;
    final synthetic j4.a $onSuccess;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    public AIScript$startPlatform$1(com.yunke.api.live.model.LiveInfo p1, j4.l p2, j4.a p3, kotlin.coroutines.c p4)
    {
        this.$liveInfo = p1;
        this.$onFailed = p2;
        this.$onSuccess = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.scripts.AIScript$startPlatform$1(this.$liveInfo, this.$onFailed, this.$onSuccess, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.AIScript$startPlatform$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object[] v1_7;
        Object[] v0_13;
        j4.l v2_11;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_10 = this.label;
        try {
            if (v1_10 == null) {
                kotlin.e.b(p13);
                j4.l v13_5 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(this.$liveInfo.getTaskInfo().getLivePlatform());
                v1_7 = this.$liveInfo.getPlatformPackage();
                Object[] v5_2 = "";
                if (v1_7 == null) {
                    v1_7 = "";
                }
                com.yunke.rpa.business.scripts.c v6_2 = this.$liveInfo.getTaskInfo().getLiveTitle();
                if (v6_2 != null) {
                    v5_2 = v6_2;
                } else {
                }
                if (v1_7.length() != 0) {
                    this.L$0 = v13_5;
                    this.L$1 = v1_7;
                    this.L$2 = v5_2;
                    this.label = 1;
                    if (com.yunke.rpa.business.scripts.c.a.a(v1_7, this) != v0_0) {
                        v2_11 = v13_5;
                        v0_13 = v5_2;
                        com.yunke.rpa.business.scripts.c v6_5 = com.yunke.rpa.business.scripts.a.a(v2_11, v1_7, v0_13);
                        j4.l v13_20 = timber.log.Timber.a;
                        Object[] v0_18 = new StringBuilder();
                        v0_18.append("开始执行AI开启直播任务，平台：");
                        v0_18.append(v2_11);
                        v0_18.append("，包名：");
                        v0_18.append(v1_7);
                        Object[] v5_5 = new Object[0];
                        v13_20.a(v0_18.toString(), v5_5);
                        Object[] v0_20 = this.$liveInfo;
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_20, "liveInfo");
                        Object[] v5_8 = new com.yunke.rpa.business.scripts.custom.b(v0_20, v1_7);
                        com.yunke.rpa.business.d.e = v5_8;
                        v5_8.a();
                        Object[] v0_22 = new StringBuilder();
                        v0_22.append("开启");
                        v0_22.append(v2_11);
                        v0_22.append("直播");
                        Object[] v0_23 = com.yunke.live.business.guitask.TaskExecutor.Companion;
                        Object[] v1_0 = v0_23.getInstance().d(v6_5, v0_22.toString(), 1, 50, 300000);
                        if (!v1_0.b()) {
                            Object[] v1_1 = v1_0.a();
                            if (v1_1 == null) {
                                v1_1 = "AI开启直播失败";
                            }
                            j4.l v2_2 = new StringBuilder();
                            v2_2.append("AI开启直播失败: ");
                            v2_2.append(v1_1);
                            Object[] v5_1 = new Object[0];
                            v13_20.d(v2_2.toString(), v5_1);
                            j4.l v13_3 = this.$liveInfo;
                            v0_23.getInstance().g();
                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                            Object[] v0_4 = com.yunke.live.YKLiveService.Companion;
                            v0_4.getInstance().stopCurrentLive();
                            v0_4.getInstance().stopTask(v13_3);
                            j4.l v13_6 = v0_4.getInstance().getMHomeUICallback();
                            if (v13_6 != null) {
                                v13_6.r();
                            }
                            j4.l v13_7 = this.$onFailed;
                            if (v13_7 != null) {
                                v13_7.invoke(v1_1);
                            }
                        } else {
                            Object[] v0_6;
                            Object[] v0_5 = v1_0.c();
                            if (v0_5 == null) {
                                v0_6 = 0;
                            } else {
                                v0_6 = v0_5.getMessage();
                            }
                            Object[] v1_4 = new StringBuilder();
                            v1_4.append("AI开启直播成功: ");
                            v1_4.append(v0_6);
                            Object[] v1_5 = new Object[0];
                            v13_20.a(v1_4.toString(), v1_5);
                            j4.l v13_8 = this.$onSuccess;
                            if (v13_8 != null) {
                                v13_8.invoke();
                            }
                        }
                    } else {
                        return v0_0;
                    }
                } else {
                    Object[] v1_11 = new Object[0];
                    timber.log.Timber.a.d("包名为空，无法开启直播", v1_11);
                    j4.l v13_18 = this.$onFailed;
                    if (v13_18 != null) {
                        v13_18.invoke("包名为空");
                    }
                    this = kotlin.l.a;
                    return this;
                }
            } else {
                if (v1_10 != 1) {
                    kotlin.l v12_5 = new IllegalStateException;
                    v12_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_5;
                } else {
                    v0_13 = ((String) this.L$2);
                    v1_7 = ((String) this.L$1);
                    v2_11 = ((String) this.L$0);
                    kotlin.e.b(p13);
                }
            }
        } catch (Object[] v0_8) {
            j4.l v13_9 = v0_8;
            Object[] v1_6 = new Object[0];
            timber.log.Timber.a.f(v13_9, "AI开启直播异常", v1_6);
            Object[] v0_10 = this.$onFailed;
            if (v0_10 != null) {
                j4.l v13_10 = v13_9.getMessage();
                Object[] v1_9 = new StringBuilder();
                v1_9.append("执行异常: ");
                v1_9.append(v13_10);
                v0_10.invoke(v1_9.toString());
            }
            kotlin.l v12_1 = this.$liveInfo;
            com.yunke.live.business.guitask.TaskExecutor.Companion.getInstance().g();
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
            j4.l v13_16 = com.yunke.live.YKLiveService.Companion;
            v13_16.getInstance().stopCurrentLive();
            v13_16.getInstance().stopTask(v12_1);
            kotlin.l v12_3 = v13_16.getInstance().getMHomeUICallback();
            if (v12_3 != null) {
                v12_3.r();
            }
        }
        return kotlin.l.a;
    }
}

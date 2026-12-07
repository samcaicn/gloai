package com.yunke.home.ui.liveStream;
final class QuickLiveViewModel$submitLocalImmediateTask2Server$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $coverUrl;
    final synthetic com.yunke.api.live.model.MixWindowParam $mixWindowParam;
    final synthetic String $title;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.QuickLiveViewModel this$0;

    public QuickLiveViewModel$submitLocalImmediateTask2Server$1(com.yunke.home.ui.liveStream.QuickLiveViewModel p1, String p2, String p3, com.yunke.api.live.model.MixWindowParam p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$title = p2;
        this.$coverUrl = p3;
        this.$mixWindowParam = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalImmediateTask2Server$1 v0_1 = new com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalImmediateTask2Server$1(this.this$0, this.$title, this.$coverUrl, this.$mixWindowParam, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalImmediateTask2Server$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p16)
    {
        IllegalArgumentException v2_3;
        Object v0_4;
        Object v0_15;
        Object v0_31;
        Object v9 = kotlin.coroutines.intrinsics.a.e();
        Object v0_27 = this.label;
        try {
            if (v0_27 == null) {
                kotlin.e.b(p16);
                Object v0_0 = ((kotlinx.coroutines.m0) this.L$0);
                com.yunke.home.ui.liveStream.QuickLiveViewModel.x(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.loading());
                IllegalArgumentException v2_5 = this.this$0;
                java.util.List v3_11 = this.this$0.f();
                int v5_2 = this.$title;
                int v4_1 = com.yunke.home.ui.liveStream.QuickLiveViewModel.v(this.this$0);
                int v6_2 = this.$coverUrl;
                int v7_0 = this.$mixWindowParam;
                this.L$0 = v0_0;
                this.label = 1;
                v0_31 = v2_5.B(System.currentTimeMillis(), v3_11, v4_1, v5_2, v6_2, v7_0, this);
                if (v0_31 != v9) {
                    v2_3 = ((com.yunke.api.live.model.LiveInfo) v0_31);
                    if (v2_3 != null) {
                        Object v0_35;
                        if (this.this$0.T() == null) {
                            v0_35 = 0;
                        } else {
                            v0_35 = "baidu";
                        }
                        Object v0_38;
                        v2_3.setHumanType(v0_35);
                        Object v0_37 = this.this$0.T();
                        if (v0_37 == null) {
                            v0_38 = 0;
                        } else {
                            v0_38 = d4.a.c(v0_37.getRoom_id()).toString();
                        }
                        int v4_4;
                        v2_3.setHumanRoomId(v0_38);
                        Object v0_42 = com.yunke.home.ui.liveStream.QuickLiveViewModel.t(this.this$0);
                        com.yunke.home.model.request.AddTaskRequest v1_18 = com.yunke.home.ui.liveStream.QuickLiveViewModel.w(this.this$0);
                        java.util.List v3_13 = this.this$0.c();
                        int v4_3 = this.this$0.T();
                        if (v4_3 == 0) {
                            v4_4 = 0;
                        } else {
                            v4_4 = d4.a.c(v4_3.getRoom_id());
                        }
                        com.yunke.home.model.request.AddTaskRequest v1_19 = com.yunke.home.data.l.m(v1_18, v2_3, v3_13, v4_4, 0, 8, 0);
                        this.L$0 = v2_3;
                        this.label = 2;
                        v0_4 = v0_42.k(v1_19, this);
                        if (v0_4 != v9) {
                            Object v0_9;
                            Object v0_5 = ((com.yunke.home.model.response.AddTaskResponse) v0_4);
                            v2_3.getTaskInfo().setTaskId(v0_5.getTaskNumber());
                            v2_3.setLiveTaskId(v0_5.getId());
                            Object v0_8 = this.this$0.T();
                            if (v0_8 == null) {
                                v0_9 = 0;
                            } else {
                                v0_9 = d4.a.c(v0_8.getScript_id());
                            }
                            v2_3.setHumanScriptId(v0_9);
                            v2_3.setHbxUseInteractionType(this.this$0.U());
                            com.yunke.home.model.request.AddTaskRequest v1_3 = this.this$0.T();
                            java.util.List v3_4 = new StringBuilder();
                            v3_4.append("hbxHBStreamInfoData:");
                            v3_4.append(v1_3);
                            java.util.List v3_6 = new Object[0];
                            timber.log.Timber.a.a(v3_4.toString(), v3_6);
                            Object v0_14 = kotlinx.coroutines.x0.b();
                            com.yunke.home.model.request.AddTaskRequest v1_6 = new com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalImmediateTask2Server$1$isSuccess$1(this.this$0, v2_3, 0);
                            this.L$0 = v2_3;
                            this.label = 3;
                            v0_15 = kotlinx.coroutines.g.e(v0_14, v1_6, this);
                            if (v0_15 != v9) {
                                if (!((Boolean) v0_15).booleanValue()) {
                                    com.yunke.home.ui.liveStream.QuickLiveViewModel.x(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("发布失败")));
                                } else {
                                    com.yunke.home.ui.liveStream.QuickLiveViewModel.x(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v2_3));
                                }
                            } else {
                                return v9;
                            }
                        } else {
                            return v9;
                        }
                    } else {
                        com.yunke.home.ui.liveStream.QuickLiveViewModel.x(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("任务开始失败， 请检查配置")));
                        return kotlin.l.a;
                    }
                } else {
                    return v9;
                }
            } else {
                if (v0_27 == 1) {
                    kotlin.e.b(p16);
                    v0_31 = p16;
                } else {
                    if (v0_27 == 2) {
                        Object v0_3 = ((com.yunke.api.live.model.LiveInfo) this.L$0);
                        kotlin.e.b(p16);
                        v2_3 = v0_3;
                        v0_4 = p16;
                    } else {
                        if (v0_27 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            Object v0_19 = ((com.yunke.api.live.model.LiveInfo) this.L$0);
                            kotlin.e.b(p16);
                            v2_3 = v0_19;
                            v0_15 = p16;
                        }
                    }
                }
            }
        } catch (Object v0_26) {
            timber.log.Timber.a.s(v0_26);
            com.yunke.home.ui.liveStream.QuickLiveViewModel.x(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_26));
        }
        return kotlin.l.a;
    }
}

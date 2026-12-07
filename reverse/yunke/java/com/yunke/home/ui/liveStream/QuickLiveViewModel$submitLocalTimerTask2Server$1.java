package com.yunke.home.ui.liveStream;
final class QuickLiveViewModel$submitLocalTimerTask2Server$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.home.ui.liveStream.QuickLiveViewModel this$0;

    public QuickLiveViewModel$submitLocalTimerTask2Server$1(com.yunke.home.ui.liveStream.QuickLiveViewModel p1, com.yunke.api.live.model.LiveInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$liveInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalTimerTask2Server$1(this.this$0, this.$liveInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalTimerTask2Server$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.AddTaskRequest v1_7 = this.label;
        try {
            if (v1_7 == null) {
                kotlin.e.b(p13);
                com.yunke.home.ui.liveStream.QuickLiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.loading());
                com.yunke.home.model.request.AddTaskRequest v1_8;
                if (this.this$0.T() == null) {
                    v1_8 = 0;
                } else {
                    v1_8 = "baidu";
                }
                com.yunke.home.model.request.AddTaskRequest v1_11;
                this.$liveInfo.setHumanType(v1_8);
                Object v13_11 = this.$liveInfo;
                com.yunke.home.model.request.AddTaskRequest v1_10 = this.this$0.T();
                if (v1_10 == null) {
                    v1_11 = 0;
                } else {
                    v1_11 = d4.a.c(v1_10.getRoom_id()).toString();
                }
                int v8;
                v13_11.setHumanRoomId(v1_11);
                Object v13_13 = com.yunke.home.ui.liveStream.QuickLiveViewModel.t(this.this$0);
                com.yunke.home.data.l v5_0 = com.yunke.home.ui.liveStream.QuickLiveViewModel.w(this.this$0);
                com.yunke.api.live.model.LiveInfo v6 = this.$liveInfo;
                java.util.List v7 = this.this$0.c();
                com.yunke.home.model.request.AddTaskRequest v1_17 = this.this$0.T();
                if (v1_17 == null) {
                    v8 = 0;
                } else {
                    v8 = d4.a.c(v1_17.getRoom_id());
                }
                com.yunke.home.model.request.AddTaskRequest v1_20 = com.yunke.home.data.l.m(v5_0, v6, v7, v8, 0, 8, 0);
                v1_20.setTimerTask(1);
                this.label = 1;
                p13 = v13_13.k(v1_20, this);
                if (p13 != v0_0) {
                    this.$liveInfo.getTaskInfo().setTaskId(((com.yunke.home.model.response.AddTaskResponse) p13).getTaskNumber());
                    this.$liveInfo.setLiveTaskId(((com.yunke.home.model.response.AddTaskResponse) p13).getId());
                    this.$liveInfo.setHbxUseInteractionType(this.this$0.U());
                    this.$liveInfo.setTimerTask(1);
                    Object v13_19 = kotlinx.coroutines.x0.b();
                    com.yunke.home.model.request.AddTaskRequest v1_27 = new com.yunke.home.ui.liveStream.QuickLiveViewModel$submitLocalTimerTask2Server$1$isSuccess$1(this.this$0, this.$liveInfo, 0);
                    this.label = 2;
                    p13 = kotlinx.coroutines.g.e(v13_19, v1_27, this);
                    if (p13 != v0_0) {
                        if (!((Boolean) p13).booleanValue()) {
                            com.yunke.home.ui.liveStream.QuickLiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("发布失败，和当前任务时间冲突")));
                        } else {
                            com.yunke.home.ui.liveStream.QuickLiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(this.$liveInfo));
                        }
                    } else {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_7 == 1) {
                    kotlin.e.b(p13);
                } else {
                    if (v1_7 != 2) {
                        kotlin.l v12_4 = new IllegalStateException;
                        v12_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v12_4;
                    } else {
                        kotlin.e.b(p13);
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v0_5) {
            Object v13_8 = v0_5;
            timber.log.Timber.a.s(v13_8);
            com.yunke.home.ui.liveStream.QuickLiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v13_8));
        }
        return kotlin.l.a;
    }
}

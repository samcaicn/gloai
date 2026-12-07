package com.yunke.home.ui.liveStream.quicklive.studio;
final class LiveViewModel$submitLocalTimerTask2Server$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $backgroundPath;
    final synthetic java.util.List $components;
    final synthetic String $coverUrl;
    final synthetic com.yunke.home.model.response.DigitalStreamInfoData $hbxDigitalStreamInfoData;
    final synthetic int $liveRadio;
    final synthetic int $micVolume;
    final synthetic com.yunke.api.live.model.RatioType $ratioType;
    final synthetic String $roomId;
    final synthetic String $roomName;
    final synthetic String $roomThumbnail;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    final synthetic long $startTime;
    final synthetic String $title;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel this$0;

    public LiveViewModel$submitLocalTimerTask2Server$1(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p1, long p2, int p4, int p5, String p6, String p7, String p8, String p9, String p10, com.yunke.api.live.model.RoomType p11, com.yunke.api.live.model.RatioType p12, java.util.List p13, String p14, com.yunke.home.model.response.DigitalStreamInfoData p15, kotlin.coroutines.c p16)
    {
        this.this$0 = p1;
        this.$startTime = p2;
        this.$liveRadio = p4;
        this.$micVolume = p5;
        this.$title = p6;
        this.$coverUrl = p7;
        this.$roomId = p8;
        this.$roomName = p9;
        this.$roomThumbnail = p10;
        this.$roomType = p11;
        this.$ratioType = p12;
        this.$components = p13;
        this.$backgroundPath = p14;
        this.$hbxDigitalStreamInfoData = p15;
        super(2, p16);
        return;
    }

    public final kotlin.coroutines.c create(Object p18, kotlin.coroutines.c p19)
    {
        Object v0_0 = this;
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalTimerTask2Server$1 v2_1 = new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalTimerTask2Server$1(v0_0.this$0, v0_0.$startTime, v0_0.$liveRadio, v0_0.$micVolume, v0_0.$title, v0_0.$coverUrl, v0_0.$roomId, v0_0.$roomName, v0_0.$roomThumbnail, v0_0.$roomType, v0_0.$ratioType, v0_0.$components, v0_0.$backgroundPath, this.$hbxDigitalStreamInfoData, p19);
        v2_1.L$0 = p18;
        return v2_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalTimerTask2Server$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p23)
    {
        com.yunke.api.live.model.LivePlatform v9_1;
        kotlin.l v0_10;
        int v3_6;
        Object v1_10;
        com.yunke.api.live.model.LivePlatform v21;
        Object v1_25;
        kotlin.l v0_22;
        Object v15 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v0_20 = this.label;
        try {
            if (v0_20 == null) {
                kotlin.e.b(p23);
                kotlin.l v0_1 = ((kotlinx.coroutines.m0) this.L$0);
                com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.z(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.loading());
                int v8_3;
                int v6_2 = this.this$0;
                Object v1_22 = this.$startTime;
                int v3_9 = v6_2.f();
                String v10_1 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.w(this.this$0);
                int v5_7 = this.$liveRadio;
                int v6_3 = this.$micVolume;
                int v7_4 = this.$title;
                if (android.text.TextUtils.isEmpty(this.$coverUrl)) {
                    v8_3 = 0;
                } else {
                    v8_3 = this.$coverUrl;
                }
                com.yunke.api.live.model.LivePlatform v9_3 = this.$roomId;
                com.yunke.api.live.model.LiveType v17 = v10_1;
                String v10_2 = this.$roomName;
                int v11_2 = this.$roomThumbnail;
                com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v19 = v6_2;
                com.yunke.api.live.model.RoomType v12_1 = this.$roomType;
                com.yunke.api.live.model.RatioType v13_1 = this.$ratioType;
                this.L$0 = v0_1;
                this.label = 1;
                v21 = "发布失败，和当前任务时间冲突";
                v0_22 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.t(v19, v1_22, v3_9, v17, v5_7, v6_3, v7_4, v8_3, v9_3, v10_2, v11_2, v12_1, v13_1, this);
                if (v0_22 != v15) {
                    v0_10 = ((com.yunke.api.live.model.LiveInfo) v0_22);
                    if (v0_10 != null) {
                        Object v1_37 = com.yunke.base.YKAppContext.Companion;
                        com.yunke.home.model.request.AddTaskRequest v2_17 = v1_37.getContext().getLiveService().getLivingInfo();
                        if (v2_17 == null) {
                            v9_1 = v21;
                        } else {
                            if ((v0_10.getTaskInfo().getStartTime() < v2_17.getTaskInfo().getStartTime()) || (v0_10.getTaskInfo().getStartTime() > v2_17.getTaskInfo().getEndTime())) {
                                v9_1 = v21;
                                if ((v0_10.getTaskInfo().getEndTime() >= v2_17.getTaskInfo().getStartTime()) && (v0_10.getTaskInfo().getEndTime() <= v2_17.getTaskInfo().getEndTime())) {
                                    com.android.lib.base.utils.l.a.d(v1_37.getContext(), v9_1);
                                    return kotlin.l.a;
                                }
                            } else {
                                com.android.lib.base.utils.l.a.d(v1_37.getContext(), v21);
                                return kotlin.l.a;
                            }
                        }
                        Object v1_0 = this.$components;
                        if (v1_0 == null) {
                            v1_0 = kotlin.collections.o.j();
                        }
                        int v5_3;
                        v0_10.setComponents(v1_0);
                        v0_10.setDurationByComponentId(this.this$0.F());
                        v0_10.setBackgroundPath(this.$backgroundPath);
                        if (this.$hbxDigitalStreamInfoData == null) {
                            v5_3 = 0;
                        } else {
                            v5_3 = "baidu";
                        }
                        int v5_4;
                        v0_10.setHumanType(v5_3);
                        Object v1_5 = this.$hbxDigitalStreamInfoData;
                        if (v1_5 == null) {
                            v5_4 = 0;
                        } else {
                            v5_4 = d4.a.c(v1_5.getRoom_id()).toString();
                        }
                        int v5_5;
                        v0_10.setHumanRoomId(v5_4);
                        Object v1_9 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.u(this.this$0);
                        com.yunke.home.model.request.AddTaskRequest v2_3 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.x(this.this$0);
                        int v3_5 = this.this$0.c();
                        String v4_0 = this.$hbxDigitalStreamInfoData;
                        if (v4_0 == null) {
                            v5_5 = 0;
                        } else {
                            v5_5 = d4.a.c(v4_0.getRoom_id());
                        }
                        com.yunke.home.model.request.AddTaskRequest v2_4 = v2_3.l(v0_10, v3_5, v5_5, this.$roomId);
                        v3_6 = 1;
                        v2_4.setTimerTask(1);
                        this.L$0 = v0_10;
                        this.label = 2;
                        v1_10 = v1_9.k(v2_4, this);
                        if (v1_10 != v15) {
                            int v5_6;
                            Object v1_15 = ((com.yunke.home.model.response.AddTaskResponse) v1_10);
                            v0_10.getTaskInfo().setTaskId(v1_15.getTaskNumber());
                            v0_10.setLiveTaskId(v1_15.getId());
                            Object v1_17 = this.$hbxDigitalStreamInfoData;
                            if (v1_17 == null) {
                                v5_6 = 0;
                            } else {
                                v5_6 = d4.a.c(v1_17.getScript_id());
                            }
                            v0_10.setHumanScriptId(v5_6);
                            v0_10.setHbxUseInteractionType(this.this$0.H());
                            Object v1_21 = this.$components;
                            if (v1_21 == null) {
                                v1_21 = kotlin.collections.o.j();
                            }
                            v0_10.setComponents(v1_21);
                            v0_10.setTimerTask(v3_6);
                            v0_10.setComponentsContent(v0_10.syncComponentsToContent());
                            Object v1_24 = kotlinx.coroutines.x0.b();
                            com.yunke.home.model.request.AddTaskRequest v2_9 = new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalTimerTask2Server$1$isSuccess$1(this.this$0, v0_10, 0);
                            this.L$0 = v0_10;
                            this.label = 3;
                            v1_25 = kotlinx.coroutines.g.e(v1_24, v2_9, this);
                            if (v1_25 != v15) {
                                if (!((Boolean) v1_25).booleanValue()) {
                                    com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.z(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException(v9_1)));
                                } else {
                                    com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.z(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_10));
                                }
                            } else {
                                return v15;
                            }
                        } else {
                            return v15;
                        }
                    } else {
                        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.z(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("任务发布失败， 请检查配置")));
                        return kotlin.l.a;
                    }
                } else {
                    return v15;
                }
            } else {
                if (v0_20 == 1) {
                    kotlin.e.b(p23);
                    v0_22 = p23;
                    v21 = "发布失败，和当前任务时间冲突";
                } else {
                    if (v0_20 == 2) {
                        v0_10 = ((com.yunke.api.live.model.LiveInfo) this.L$0);
                        kotlin.e.b(p23);
                        v1_10 = p23;
                        v9_1 = "发布失败，和当前任务时间冲突";
                        v3_6 = 1;
                    } else {
                        if (v0_20 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_10 = ((com.yunke.api.live.model.LiveInfo) this.L$0);
                            kotlin.e.b(p23);
                            v1_25 = p23;
                            v9_1 = "发布失败，和当前任务时间冲突";
                        }
                    }
                }
            }
        } catch (kotlin.l v0_17) {
            timber.log.Timber.a.s(v0_17);
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.z(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_17));
        }
        return kotlin.l.a;
    }
}

package com.yunke.home.ui.liveStream.quicklive.studio;
final class LiveViewModel$submitLocalImmediateTask2Server$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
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
    final synthetic String $title;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel this$0;

    public LiveViewModel$submitLocalImmediateTask2Server$1(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p1, int p2, int p3, String p4, String p5, String p6, String p7, String p8, com.yunke.api.live.model.RoomType p9, com.yunke.api.live.model.RatioType p10, java.util.List p11, String p12, com.yunke.home.model.response.DigitalStreamInfoData p13, kotlin.coroutines.c p14)
    {
        this.this$0 = p1;
        this.$liveRadio = p2;
        this.$micVolume = p3;
        this.$title = p4;
        this.$coverUrl = p5;
        this.$roomId = p6;
        this.$roomName = p7;
        this.$roomThumbnail = p8;
        this.$roomType = p9;
        this.$ratioType = p10;
        this.$components = p11;
        this.$backgroundPath = p12;
        this.$hbxDigitalStreamInfoData = p13;
        super(2, p14);
        return;
    }

    public final kotlin.coroutines.c create(Object p16, kotlin.coroutines.c p17)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalImmediateTask2Server$1 v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalImmediateTask2Server$1(this.this$0, this.$liveRadio, this.$micVolume, this.$title, this.$coverUrl, this.$roomId, this.$roomName, this.$roomThumbnail, this.$roomType, this.$ratioType, this.$components, this.$backgroundPath, this.$hbxDigitalStreamInfoData, p17);
        v0_1.L$0 = p16;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalImmediateTask2Server$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p22)
    {
        androidx.lifecycle.MutableLiveData v0_6;
        Object v1_11;
        androidx.lifecycle.MutableLiveData v0_18;
        Object v1_0;
        Object v15 = kotlin.coroutines.intrinsics.a.e();
        androidx.lifecycle.MutableLiveData v0_16 = this.label;
        try {
            if (v0_16 == null) {
                kotlin.e.b(p22);
                androidx.lifecycle.MutableLiveData v0_1 = ((kotlinx.coroutines.m0) this.L$0);
                com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.loading());
                com.yunke.api.live.model.RatioType v13_2;
                String v5_3 = this.this$0;
                Object v1_22 = System.currentTimeMillis();
                int v8_1 = this.this$0.f();
                String v9_1 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.w(this.this$0);
                String v5_4 = this.$liveRadio;
                int v6_4 = this.$micVolume;
                int v7_2 = this.$title;
                if (android.text.TextUtils.isEmpty(this.$coverUrl)) {
                    v13_2 = 0;
                } else {
                    v13_2 = this.$coverUrl;
                }
                int v4_5 = v9_1;
                String v9_2 = this.$roomId;
                com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v17 = v5_3;
                String v10_1 = this.$roomName;
                String v11_1 = this.$roomThumbnail;
                com.yunke.api.live.model.RoomType v12_1 = this.$roomType;
                com.yunke.api.live.model.LivePlatform v20 = v8_1;
                int v8_2 = v13_2;
                com.yunke.api.live.model.RatioType v13_3 = this.$ratioType;
                this.L$0 = v0_1;
                this.label = 1;
                v0_18 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.t(v17, v1_22, v20, v4_5, v5_4, v6_4, v7_2, v8_2, v9_2, v10_1, v11_1, v12_1, v13_3, this);
                if (v0_18 != v15) {
                    v0_6 = ((com.yunke.api.live.model.LiveInfo) v0_18);
                    if (v0_6 != null) {
                        Object v1_24 = this.$components;
                        if (v1_24 == null) {
                            v1_24 = kotlin.collections.o.j();
                        }
                        int v4_7;
                        v0_6.setComponents(v1_24);
                        v0_6.setDurationByComponentId(this.this$0.F());
                        v0_6.setBackgroundPath(this.$backgroundPath);
                        if (this.$hbxDigitalStreamInfoData == null) {
                            v4_7 = 0;
                        } else {
                            v4_7 = "baidu";
                        }
                        int v4_8;
                        v0_6.setHumanType(v4_7);
                        Object v1_29 = this.$hbxDigitalStreamInfoData;
                        if (v1_29 == null) {
                            v4_8 = 0;
                        } else {
                            v4_8 = d4.a.c(v1_29.getRoom_id()).toString();
                        }
                        int v4_1;
                        v0_6.setHumanRoomId(v4_8);
                        Object v1_33 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.u(this.this$0);
                        com.yunke.home.model.request.AddTaskRequest v2_0 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.x(this.this$0);
                        java.util.List v3_1 = this.this$0.c();
                        int v4_0 = this.$hbxDigitalStreamInfoData;
                        if (v4_0 == 0) {
                            v4_1 = 0;
                        } else {
                            v4_1 = d4.a.c(v4_0.getRoom_id());
                        }
                        com.yunke.home.model.request.AddTaskRequest v2_1 = v2_0.l(v0_6, v3_1, v4_1, this.$roomId);
                        this.L$0 = v0_6;
                        this.label = 2;
                        v1_0 = v1_33.k(v2_1, this);
                        if (v1_0 != v15) {
                            int v4_3;
                            Object v1_3 = ((com.yunke.home.model.response.AddTaskResponse) v1_0);
                            v0_6.getTaskInfo().setTaskId(v1_3.getTaskNumber());
                            v0_6.setLiveTaskId(v1_3.getId());
                            Object v1_5 = this.$hbxDigitalStreamInfoData;
                            if (v1_5 == null) {
                                v4_3 = 0;
                            } else {
                                v4_3 = d4.a.c(v1_5.getScript_id());
                            }
                            v0_6.setHumanScriptId(v4_3);
                            v0_6.setHbxUseInteractionType(this.this$0.H());
                            v0_6.setComponentsContent(v0_6.syncComponentsToContent());
                            Object v1_10 = kotlinx.coroutines.x0.b();
                            com.yunke.home.model.request.AddTaskRequest v2_6 = new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalImmediateTask2Server$1$isSuccess$1(this.this$0, v0_6, 0);
                            this.L$0 = v0_6;
                            this.label = 3;
                            v1_11 = kotlinx.coroutines.g.e(v1_10, v2_6, this);
                            if (v1_11 != v15) {
                                if (!((Boolean) v1_11).booleanValue()) {
                                    com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("发布失败")));
                                } else {
                                    com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_6));
                                }
                            } else {
                                return v15;
                            }
                        } else {
                            return v15;
                        }
                    } else {
                        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("任务开始失败， 请检查配置")));
                        return kotlin.l.a;
                    }
                } else {
                    return v15;
                }
            } else {
                if (v0_16 == 1) {
                    kotlin.e.b(p22);
                    v0_18 = p22;
                } else {
                    if (v0_16 == 2) {
                        v0_6 = ((com.yunke.api.live.model.LiveInfo) this.L$0);
                        kotlin.e.b(p22);
                        v1_0 = p22;
                    } else {
                        if (v0_16 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_6 = ((com.yunke.api.live.model.LiveInfo) this.L$0);
                            kotlin.e.b(p22);
                            v1_11 = p22;
                        }
                    }
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v0_13) {
            timber.log.Timber.a.s(v0_13);
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.y(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_13));
        }
        return kotlin.l.a;
    }
}

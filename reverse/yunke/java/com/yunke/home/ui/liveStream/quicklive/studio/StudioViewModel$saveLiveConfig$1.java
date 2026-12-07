package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$saveLiveConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $backgroundPath;
    final synthetic java.util.List $commentReplayItems;
    final synthetic java.util.List $components;
    final synthetic String $coverUrl;
    final synthetic int $customDuration;
    final synthetic String $durationByComponentId;
    final synthetic int $interactionReplyVoiceRatio;
    final synthetic boolean $isCoverEnabled;
    final synthetic boolean $isRemoteReply;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic int $liveRadio;
    final synthetic String $liveTitle;
    final synthetic int $micVolume;
    final synthetic String $name;
    final synthetic String $roomId;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    final synthetic com.yunke.api.studio.model.NewShopCarRuleVO $shopCarRuleVO;
    final synthetic String $thumbnail;
    final synthetic int $userActionReplyVoiceRatio;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$saveLiveConfig$1(com.yunke.api.studio.model.NewShopCarRuleVO p1, com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p2, String p3, com.yunke.api.live.model.LivePlatform p4, com.yunke.api.live.model.RoomType p5, String p6, String p7, String p8, String p9, boolean p10, java.util.List p11, int p12, String p13, int p14, int p15, java.util.List p16, boolean p17, int p18, int p19, String p20, kotlin.coroutines.c p21)
    {
        this.$shopCarRuleVO = p1;
        this.this$0 = p2;
        this.$name = p3;
        this.$livePlatform = p4;
        this.$roomType = p5;
        this.$coverUrl = p6;
        this.$thumbnail = p7;
        this.$backgroundPath = p8;
        this.$liveTitle = p9;
        this.$isCoverEnabled = p10;
        this.$components = p11;
        this.$customDuration = p12;
        this.$durationByComponentId = p13;
        this.$liveRadio = p14;
        this.$micVolume = p15;
        this.$commentReplayItems = p16;
        this.$isRemoteReply = p17;
        this.$interactionReplyVoiceRatio = p18;
        this.$userActionReplyVoiceRatio = p19;
        this.$roomId = p20;
        super(2, p21);
        return;
    }

    public final kotlin.coroutines.c create(Object p23, kotlin.coroutines.c p24)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$saveLiveConfig$1 v0_0 = this;
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$saveLiveConfig$1(this.$shopCarRuleVO, v0_0.this$0, v0_0.$name, v0_0.$livePlatform, v0_0.$roomType, v0_0.$coverUrl, v0_0.$thumbnail, v0_0.$backgroundPath, v0_0.$liveTitle, v0_0.$isCoverEnabled, v0_0.$components, v0_0.$customDuration, v0_0.$durationByComponentId, v0_0.$liveRadio, v0_0.$micVolume, this.$commentReplayItems, this.$isRemoteReply, v0_0.$interactionReplyVoiceRatio, v0_0.$userActionReplyVoiceRatio, this.$roomId, p24);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$saveLiveConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p38)
    {
        com.android.lib.base.data.Resource v1_0;
        int v36;
        java.net.UnknownServiceException v2_0;
        com.android.lib.base.data.Resource v1_11;
        com.android.lib.base.utils.common.SingleLiveData v0_0 = this;
        com.android.lib.base.data.Resource v1_19 = kotlin.coroutines.intrinsics.a.e();
        java.net.UnknownServiceException v2_13 = this.label;
        if (v2_13 == null) {
            java.net.UnknownServiceException v2_12;
            kotlin.e.b(p38);
            com.yunke.api.studio.model.StudioLiveConfig v6_1 = this.$shopCarRuleVO;
            if (v6_1 == null) {
                v2_12 = this.$shopCarRuleVO;
            } else {
                v2_12 = com.yunke.api.studio.model.NewShopCarRuleVO.copy$default(v6_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.api.live.model.LiveType.LIVE_STUDIO, 0, 24575, 0);
                if (v2_12 == null) {
                }
            }
            v36 = 0;
            com.yunke.api.studio.model.StudioLiveConfig v6_2 = new com.yunke.api.studio.model.StudioLiveConfig(0, this.$name, this.$livePlatform, this.$roomType, this.$coverUrl, this.$thumbnail, this.$backgroundPath, this.$liveTitle, this.$isCoverEnabled, 1, this.$components, ((Number) com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.d(this.this$0).getValue()).intValue(), ((Number) com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.c(v0_0.this$0).getValue()).intValue(), System.currentTimeMillis(), System.currentTimeMillis(), this.$customDuration, this.$durationByComponentId, this.$liveRadio, this.$micVolume, v2_12, v0_0.$commentReplayItems, v0_0.$isRemoteReply, v0_0.$interactionReplyVoiceRatio, v0_0.$userActionReplyVoiceRatio, 0, 16777217, 0);
            if (this.$roomId == null) {
                java.net.UnknownServiceException v2_29 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.b(this.this$0);
                this.label = 2;
                java.net.UnknownServiceException v2_30 = v2_29.p(v6_2, this);
                if (v2_30 != v1_19) {
                    v1_11 = v2_30;
                    if (!kotlin.Result.isSuccess-impl(v1_11)) {
                        if (kotlin.Result.isFailure-impl(v1_11)) {
                            com.android.lib.base.utils.common.SingleLiveData v0_9 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.j(this.this$0);
                            com.android.lib.base.data.Resource v1_12 = kotlin.Result.exceptionOrNull-impl(v1_11);
                            if (v1_12 == null) {
                                v1_12 = new java.net.UnknownServiceException();
                            }
                            v0_9.setValue(com.android.lib.base.data.Resource.Companion.error(v1_12));
                        }
                    } else {
                        java.net.UnknownServiceException v2_11 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.j(this.this$0);
                        kotlin.e.b(v1_11);
                        v2_11.setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.request.RoomInfo) v1_11).getRoomId()));
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.h(this.this$0).setValue(d4.a.a(v36));
                    }
                    return kotlin.l.a;
                }
            } else {
                java.net.UnknownServiceException v2_32 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.b(this.this$0);
                this.L$0 = v6_2;
                this.label = 1;
                v2_0 = v2_32.v(v6_2, this);
                if (v2_0 != v1_19) {
                    v1_0 = v6_2;
                    if (!kotlin.Result.isSuccess-impl(v2_0)) {
                        if (kotlin.Result.isFailure-impl(v2_0)) {
                            com.android.lib.base.utils.common.SingleLiveData v0_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.j(this.this$0);
                            java.net.UnknownServiceException v2_3 = kotlin.Result.exceptionOrNull-impl(v2_0);
                            if (v2_3 == null) {
                                v2_3 = new java.net.UnknownServiceException();
                            }
                            v0_2.setValue(com.android.lib.base.data.Resource.Companion.error(v2_3));
                        }
                    } else {
                        java.net.UnknownServiceException v2_6 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.j(this.this$0);
                        com.android.lib.base.data.Resource v1_5 = v1_0.getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                        v2_6.setValue(com.android.lib.base.data.Resource.Companion.success(v1_5));
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.h(this.this$0).setValue(d4.a.a(v36));
                    }
                    return kotlin.l.a;
                }
            }
            return v1_19;
        } else {
            if (v2_13 == 1) {
                v1_0 = ((com.yunke.api.studio.model.StudioLiveConfig) this.L$0);
                kotlin.e.b(p38);
                v2_0 = ((kotlin.Result) p38).unbox-impl();
                v36 = 0;
            } else {
                if (v2_13 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p38);
                    v1_11 = ((kotlin.Result) p38).unbox-impl();
                    v36 = 0;
                }
            }
        }
    }
}

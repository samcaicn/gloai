package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$updateLiveConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $backgroundPath;
    final synthetic java.util.List $commentReplayItems;
    final synthetic java.util.List $components;
    final synthetic String $coverUrl;
    final synthetic int $customDuration;
    final synthetic String $durationByComponentId;
    final synthetic com.yunke.api.studio.model.StudioLiveConfig $editStudioLiveConfig;
    final synthetic int $interactionReplyVoiceRatio;
    final synthetic boolean $isCoverEnabled;
    final synthetic boolean $isRemoteReply;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic int $liveRadio;
    final synthetic String $liveTitle;
    final synthetic int $micVolume;
    final synthetic String $name;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    final synthetic com.yunke.api.studio.model.NewShopCarRuleVO $shopCarRuleVO;
    final synthetic String $thumbnail;
    final synthetic int $userActionReplyVoiceRatio;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$updateLiveConfig$1(com.yunke.api.studio.model.NewShopCarRuleVO p1, com.yunke.api.studio.model.StudioLiveConfig p2, String p3, com.yunke.api.live.model.LivePlatform p4, com.yunke.api.live.model.RoomType p5, String p6, String p7, boolean p8, java.util.List p9, com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p10, int p11, String p12, int p13, int p14, java.util.List p15, boolean p16, int p17, int p18, String p19, String p20, kotlin.coroutines.c p21)
    {
        this.$shopCarRuleVO = p1;
        this.$editStudioLiveConfig = p2;
        this.$name = p3;
        this.$livePlatform = p4;
        this.$roomType = p5;
        this.$coverUrl = p6;
        this.$liveTitle = p7;
        this.$isCoverEnabled = p8;
        this.$components = p9;
        this.this$0 = p10;
        this.$customDuration = p11;
        this.$durationByComponentId = p12;
        this.$liveRadio = p13;
        this.$micVolume = p14;
        this.$commentReplayItems = p15;
        this.$isRemoteReply = p16;
        this.$interactionReplyVoiceRatio = p17;
        this.$userActionReplyVoiceRatio = p18;
        this.$thumbnail = p19;
        this.$backgroundPath = p20;
        super(2, p21);
        return;
    }

    public final kotlin.coroutines.c create(Object p23, kotlin.coroutines.c p24)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$updateLiveConfig$1 v0_0 = this;
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$updateLiveConfig$1(this.$shopCarRuleVO, v0_0.$editStudioLiveConfig, v0_0.$name, v0_0.$livePlatform, v0_0.$roomType, v0_0.$coverUrl, v0_0.$liveTitle, v0_0.$isCoverEnabled, v0_0.$components, v0_0.this$0, v0_0.$customDuration, v0_0.$durationByComponentId, v0_0.$liveRadio, v0_0.$micVolume, v0_0.$commentReplayItems, this.$isRemoteReply, this.$interactionReplyVoiceRatio, v0_0.$userActionReplyVoiceRatio, v0_0.$thumbnail, this.$backgroundPath, p24);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$updateLiveConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p23)
    {
        com.android.lib.base.data.Resource v1_0;
        com.android.lib.base.utils.common.SingleLiveData v0_0 = this;
        com.android.lib.base.data.Resource v1_11 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v2_10 = this.label;
        if (v2_10 == null) {
            com.android.lib.base.data.Resource$Companion v2_9;
            kotlin.e.b(p23);
            com.yunke.api.studio.model.StudioLiveConfig v4_13 = this.$shopCarRuleVO;
            if (v4_13 == null) {
                v2_9 = this.$shopCarRuleVO;
            } else {
                v2_9 = com.yunke.api.studio.model.NewShopCarRuleVO.copy$default(v4_13, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.api.live.model.LiveType.LIVE_STUDIO, 0, 24575, 0);
                if (v2_9 == null) {
                }
            }
            this.$editStudioLiveConfig.setName(this.$name);
            v0_0.$editStudioLiveConfig.setLivePlatform(v0_0.$livePlatform);
            v0_0.$editStudioLiveConfig.setRoomType(v0_0.$roomType);
            v0_0.$editStudioLiveConfig.setCoverUrl(v0_0.$coverUrl);
            v0_0.$editStudioLiveConfig.setLiveTitle(v0_0.$liveTitle);
            v0_0.$editStudioLiveConfig.setCoverEnabled(v0_0.$isCoverEnabled);
            this.$editStudioLiveConfig.setCoverSwitchMigrated(1);
            this.$editStudioLiveConfig.setComponents(this.$components);
            this.$editStudioLiveConfig.setCanvasWidth(((Number) com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.d(this.this$0).getValue()).intValue());
            this.$editStudioLiveConfig.setCanvasHeight(((Number) com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.c(this.this$0).getValue()).intValue());
            this.$editStudioLiveConfig.setCustomDuration(this.$customDuration);
            v0_0.$editStudioLiveConfig.setDurationByComponentId(v0_0.$durationByComponentId);
            v0_0.$editStudioLiveConfig.setLiveRadio(v0_0.$liveRadio);
            v0_0.$editStudioLiveConfig.setMicVolume(v0_0.$micVolume);
            this.$editStudioLiveConfig.setShopCarRule(v2_9);
            this.$editStudioLiveConfig.setCommentReplayItems(this.$commentReplayItems);
            v0_0.$editStudioLiveConfig.setRemoteReply(v0_0.$isRemoteReply);
            v0_0.$editStudioLiveConfig.setInteractionReplyVoiceRatio(v0_0.$interactionReplyVoiceRatio);
            v0_0.$editStudioLiveConfig.setUserActionReplyVoiceRatio(v0_0.$userActionReplyVoiceRatio);
            v0_0.$editStudioLiveConfig.setThumbnail(v0_0.$thumbnail);
            v0_0.$editStudioLiveConfig.setBackgroundPath(v0_0.$backgroundPath);
            com.android.lib.base.data.Resource$Companion v2_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.b(this.this$0);
            com.yunke.api.studio.model.StudioLiveConfig v4_2 = this.$editStudioLiveConfig;
            this.label = 1;
            com.android.lib.base.data.Resource$Companion v2_3 = v2_2.v(v4_2, this);
            if (v2_3 != v1_11) {
                v1_0 = v2_3;
            } else {
                return v1_11;
            }
        } else {
            if (v2_10 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p23);
                v1_0 = ((kotlin.Result) p23).unbox-impl();
            }
        }
        if (!kotlin.Result.isSuccess-impl(v1_0)) {
            if (kotlin.Result.isFailure-impl(v1_0)) {
                com.android.lib.base.utils.common.SingleLiveData v0_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.j(this.this$0);
                com.android.lib.base.data.Resource v1_4 = kotlin.Result.exceptionOrNull-impl(v1_0);
                if (v1_4 == null) {
                    v1_4 = new java.net.UnknownServiceException();
                }
                v0_4.setValue(com.android.lib.base.data.Resource.Companion.error(v1_4));
            }
        } else {
            com.android.lib.base.data.Resource v1_8 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.j(this.this$0);
            String v3_1 = this.$editStudioLiveConfig.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            v1_8.setValue(com.android.lib.base.data.Resource.Companion.success(v3_1));
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.h(this.this$0).setValue(d4.a.a(0));
        }
        return kotlin.l.a;
    }
}

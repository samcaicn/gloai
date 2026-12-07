package com.yunke.home.ui.liveStream.interactivestrategy;
public final class InteractiveStrategyFragment extends com.android.lib.base.fragment.BaseUIFragment implements com.yunke.home.view.InteractiveStrategyView$a {
    public com.yunke.home.model.vo.InteractiveStrategyVO a;
    public com.yunke.home.view.InteractiveStrategyView b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;

    public InteractiveStrategyFragment()
    {
        this.c = kotlin.d.a(new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$liveType$2(this));
        this.d = kotlin.d.a(new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$argumentLivePlatform$2(this));
        this.e = kotlin.d.a(new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$quickLiveViewModel$2(this));
        return;
    }

    public static final synthetic com.yunke.home.view.InteractiveStrategyView A(com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.api.live.model.LiveType B(com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment p0)
    {
        return p0.E();
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment p0, com.yunke.home.model.vo.InteractiveStrategyVO p1)
    {
        p0.a = p1;
        return;
    }

    private final com.yunke.api.live.model.LivePlatform D()
    {
        return ((com.yunke.api.live.model.LivePlatform) this.d.getValue());
    }

    private final com.yunke.api.live.model.LiveType E()
    {
        return ((com.yunke.api.live.model.LiveType) this.c.getValue());
    }

    private final com.yunke.home.ui.liveStream.BaseLiveViewModel F()
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel) this.e.getValue());
    }

    private final com.yunke.api.live.model.LivePlatform G()
    {
        com.yunke.api.live.model.LivePlatform v0 = this.D();
        if (v0 != null) {
            return v0;
        } else {
            return this.F().f();
        }
    }

    private final void I()
    {
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$b(this));
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.h(this));
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvEnter.setOnCoolingTimeClick(this);
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvComment.setOnCoolingTimeClick(this);
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.setOnCoolingTimeClick(this);
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvFollow.setOnCoolingTimeClick(this);
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLiveTimer.setOnCoolingTimeClick(this);
        ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvStopLive.setOnCoolingTimeClick(this);
        return;
    }

    public static final void J(com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) p2.getVb()).isvLike.getEventMaxCount() >= ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) p2.getVb()).isvLike.getEventMinCount()) {
            if (((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) p2.getVb()).isvEnter.getEventMaxCount() >= ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) p2.getVb()).isvEnter.getEventMinCount()) {
                if (((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) p2.getVb()).isvFollow.getEventMaxCount() >= ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) p2.getVb()).isvFollow.getEventMinCount()) {
                    p2.H();
                    p2.L();
                    return;
                } else {
                    void v2_1 = p2.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v2_1, "关注互动：最大值不能小于最小值");
                    return;
                }
            } else {
                void v2_2 = p2.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v2_2, "入场互动：最大值不能小于最小值");
                return;
            }
        } else {
            void v2_3 = p2.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v2_3, "点赞互动：最大值不能小于最小值");
            return;
        }
    }

    private final void K()
    {
        String v0_1 = this.getString(com.yunke.home.R$string.sj_sh);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getString(...)");
        String v2_1 = this.getString(com.yunke.home.R$string.gjc_lq);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getString(...)");
        androidx.lifecycle.LiveData v1_1 = this.F().e();
        androidx.lifecycle.LifecycleOwner v3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$a v5_1 = new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$a;
        v5_1(new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$subscribe$1(this, v0_1, v2_1));
        v1_1.observe(v3, v5_1);
        return;
    }

    private final void L()
    {
        androidx.fragment.app.FragmentTransaction v0_1 = this.getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        android.os.Bundle v1_3 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getChildFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v0_1);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment v3_1 = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("live_type", this.E());
        v1_1.putSerializable("live_platform", this.G());
        v3_1.setArguments(v1_1);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v2_0, v3_1, com.yunke.home.R$id.root, 0, 0, 12, 0);
        v0_1.commit();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment.J(p0, p1);
        return;
    }

    public final void H()
    {
        com.yunke.home.model.vo.InteractiveStrategyVO v0 = this.a;
        if (v0 != null) {
            v0.setEnterSwitch(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvEnter.p());
            v0.setEnterCoolingTime(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvEnter.getCoolingTime());
            v0.setEnterValue(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvEnter.getEventMinCount());
            v0.setEnterMaxValue(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvEnter.getEventMaxCount());
            v0.setEnterMultiType(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvEnter.getMultiType());
            v0.setLikeSwitch(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.p());
            v0.setLikeCoolingTime(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.getCoolingTime());
            v0.setLikeValue(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.getEventMinCount());
            v0.setLikeMaxValue(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.getEventMaxCount());
            v0.setLikeMultiType(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.getMultiType());
            v0.setFollowSwitch(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvFollow.p());
            v0.setFollowCoolingTime(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvFollow.getCoolingTime());
            v0.setFollowValue(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvFollow.getEventMinCount());
            v0.setFollowMaxValue(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvFollow.getEventMaxCount());
            v0.setFollowMultiType(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.getMultiType());
            v0.setCommentSwitch(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvComment.p());
            v0.setCommentCoolingTime(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvComment.getCoolingTime());
            v0.setCommonMultiType(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLike.getMultiType());
            v0.setLiveTimerInteractiveTime(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLiveTimer.getActionTime());
            v0.setLiveTimerMultiType(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLiveTimer.getMultiType());
            v0.setLiveTimerInteractiveSwitch(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvLiveTimer.p());
            v0.setStopLiveInteractiveSwitch(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvStopLive.p());
            v0.setStopLiveMultiType(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvStopLive.getMultiType());
            v0.setStopLiveActionTime(((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.getVb()).isvStopLive.getActionTime());
            this.F().o(v0.getInteractionReplyVoiceRatio());
            this.F().s(v0.getUserActionReplyVoiceRatio());
            this.F().l(v0);
        }
        return;
    }

    public void m(com.yunke.home.view.InteractiveStrategyView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        this.b = p3;
        new com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingFragment((p3.getCoolingTime() / 10), new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$onCollingTileClick$1(this)).show(this.getChildFragmentManager(), "CoolTimeSettingFragment");
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.I();
        this.K();
        return;
    }

    public void t(com.yunke.home.view.InteractiveStrategyView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        this.b = p3;
        new com.yunke.home.ui.liveStream.interactivestrategy.MultiTypeSettingFragment(p3.getMultiType(), new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment$onMultiTypeClick$1(this)).show(this.getChildFragmentManager(), "MultiTypeSettingFragment");
        return;
    }
}

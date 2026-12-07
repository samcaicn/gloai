package com.yunke.home.ui.liveStream.interactivestrategy;
final class InteractiveStrategyFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $commentCoolingTimeLabel;
    final synthetic String $eventCoolingTimeLabel;
    final synthetic com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment this$0;

    public InteractiveStrategyFragment$subscribe$1(com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment p1, String p2, String p3)
    {
        this.this$0 = p1;
        this.$eventCoolingTimeLabel = p2;
        this.$commentCoolingTimeLabel = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.vo.InteractiveStrategyVO) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.vo.InteractiveStrategyVO p18)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment.C(this.this$0, p18);
        boolean v3_4 = ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.this$0.getVb()).isvEnter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "isvEnter");
        com.yunke.home.view.InteractiveStrategyView.r(v3_4, p18.getEnterSwitch(), this.$eventCoolingTimeLabel, p18.getEnterCoolingTime(), p18.getEnterValue(), p18.getEnterMaxValue(), p18.getEnterMultiType(), 0, 0, 0, 0, 0, 1984, 0);
        boolean v3_1 = ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.this$0.getVb()).isvLike;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "isvLike");
        com.yunke.home.view.InteractiveStrategyView.r(v3_1, p18.getLikeSwitch(), this.$eventCoolingTimeLabel, p18.getLikeCoolingTime(), p18.getLikeValue(), p18.getLikeMaxValue(), p18.getLikeMultiType(), 0, 0, 0, 0, 0, 1984, 0);
        boolean v3_2 = ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.this$0.getVb()).isvFollow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "isvFollow");
        com.yunke.home.view.InteractiveStrategyView.r(v3_2, p18.getFollowSwitch(), this.$eventCoolingTimeLabel, p18.getFollowCoolingTime(), p18.getFollowValue(), p18.getFollowMaxValue(), p18.getFollowMultiType(), 0, 0, 0, 0, 0, 1984, 0);
        boolean v3_3 = ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.this$0.getVb()).isvComment;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "isvComment");
        com.yunke.home.view.InteractiveStrategyView.r(v3_3, p18.getCommentSwitch(), this.$commentCoolingTimeLabel, p18.getCommentCoolingTime(), 0, 0, p18.getCommonMultiType(), 0, 0, 0, 0, 0, 1472, 0);
        boolean v3_5 = ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.this$0.getVb()).isvLiveTimer;
        String v4_5 = p18.getLiveTimerInteractiveSwitch();
        String v10_2 = p18.getLiveTimerInteractiveTime();
        int v9_5 = p18.getLiveTimerMultiType();
        int v11_0 = this.this$0.getString(com.yunke.home.R$string.cool_time_timer_time);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v11_0);
        v3_5.q(v4_5, "", 0, 0, 0, v9_5, v10_2, v11_0, 1, 0, 0);
        com.yunke.home.view.InteractiveStrategyView v1_4 = ((com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding) this.this$0.getVb()).isvStopLive;
        boolean v3_0 = p18.getStopLiveInteractiveSwitch();
        int v9_0 = p18.getStopLiveActionTime();
        int v8_0 = p18.getStopLiveMultiType();
        String v10_0 = this.this$0.getString(com.yunke.home.R$string.cool_time_action_time);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_0);
        v1_4.q(v3_0, "", 0, 0, 0, v8_0, v9_0, v10_0, 1, 0, 0);
        return;
    }
}

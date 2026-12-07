package com.yunke.home.ui.liveStream.interactivestrategy;
public final class InteractionReplyRatioFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final kotlin.c b;
    public final kotlin.c c;
    public com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a d;
    public com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a e;

    public InteractionReplyRatioFragment()
    {
        this.a = kotlin.d.a(new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$liveType$2(this));
        this.b = kotlin.d.a(new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$argumentLivePlatform$2(this));
        this.c = kotlin.d.a(new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$quickLiveViewModel$2(this));
        return;
    }

    public static final synthetic com.yunke.api.live.model.LiveType A(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p0)
    {
        return p0.C();
    }

    private final com.yunke.api.live.model.LivePlatform B()
    {
        return ((com.yunke.api.live.model.LivePlatform) this.b.getValue());
    }

    private final com.yunke.api.live.model.LiveType C()
    {
        return ((com.yunke.api.live.model.LiveType) this.a.getValue());
    }

    private final com.yunke.home.ui.liveStream.BaseLiveViewModel D()
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel) this.c.getValue());
    }

    private final com.yunke.api.live.model.LivePlatform E()
    {
        com.yunke.api.live.model.LivePlatform v0 = this.B();
        if (v0 != null) {
            return v0;
        } else {
            return this.D().f();
        }
    }

    private final void G()
    {
        ((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$b(this));
        String v3_2 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).optionScreenOnly.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "bind(...)");
        int v4_2 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).optionVoiceOnly.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "bind(...)");
        int v5_2 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).optionBoth.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "bind(...)");
        int v6_1 = com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).optionRatio.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "bind(...)");
        this.d = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a(v3_2, v4_2, v5_2, v6_1, com.yunke.home.R$string.interaction_reply_mode_screen_only_desc, com.yunke.home.R$string.interaction_reply_mode_voice_only_desc, com.yunke.home.R$string.interaction_reply_mode_both_desc, com.yunke.home.R$string.interaction_reply_mode_by_ratio_desc);
        int v4_3 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).actionOptionScreenOnly.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "bind(...)");
        int v5_3 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).actionOptionVoiceOnly.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "bind(...)");
        int v6_2 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).actionOptionBoth.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "bind(...)");
        com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding v7_1 = com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding.bind(((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).actionOptionRatio.getRoot());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "bind(...)");
        this.e = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a(v4_3, v5_3, v6_2, v7_1, com.yunke.home.R$string.interaction_reply_action_screen_only_desc, com.yunke.home.R$string.interaction_reply_action_voice_only_desc, com.yunke.home.R$string.interaction_reply_action_both_desc, com.yunke.home.R$string.interaction_reply_action_by_ratio_desc);
        com.lihang.ShadowLayout v0_16 = this.d;
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a v2_0 = 0;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commentReplySelector");
            v0_16 = 0;
        }
        v0_16.i(this, com.yunke.home.R$string.interaction_reply_mode_screen_only, com.yunke.home.R$string.interaction_reply_mode_voice_only, com.yunke.home.R$string.interaction_reply_mode_both);
        com.lihang.ShadowLayout v0_2 = this.e;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("actionReplySelector");
            v0_2 = 0;
        }
        v0_2.i(this, com.yunke.home.R$string.interaction_reply_mode_screen_only, com.yunke.home.R$string.interaction_reply_mode_voice_only, com.yunke.home.R$string.interaction_reply_mode_both);
        com.lihang.ShadowLayout v0_4 = this.d;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commentReplySelector");
            v0_4 = 0;
        }
        v0_4.k(this.D().d());
        com.lihang.ShadowLayout v0_5 = this.e;
        if (v0_5 != null) {
            v2_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("actionReplySelector");
        }
        v2_0.k(this.D().i());
        ((com.yunke.home.databinding.FragmentInteractionReplyRatioBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.c(this));
        return;
    }

    public static final void H(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.F();
        return;
    }

    private final void I()
    {
        androidx.fragment.app.FragmentTransaction v0_1 = this.getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        android.os.Bundle v1_3 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getChildFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v0_1);
        com.yunke.home.ui.liveStream.interaction.BindRoomFragment v3_1 = new com.yunke.home.ui.liveStream.interaction.BindRoomFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("live_type", this.C());
        v1_1.putSerializable("live_platform", this.E());
        v3_1.setArguments(v1_1);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v2_0, v3_1, com.yunke.home.R$id.root, 0, 0, 12, 0);
        v0_1.commit();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment.H(p0, p1);
        return;
    }

    public final void F()
    {
        int v0_0 = this.d;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commentReplySelector");
            v0_0 = 0;
        }
        int v0_8 = v0_0.j();
        int v2_1 = this.e;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("actionReplySelector");
            v2_1 = 0;
        }
        int v2_2 = v2_1.j();
        this.D().o(v0_8);
        this.D().s(v2_2);
        String v3_5 = ((com.yunke.home.model.vo.InteractiveStrategyVO) this.D().e().getValue());
        if (v3_5 != null) {
            v3_5.setInteractionReplyVoiceRatio(v0_8);
            v3_5.setUserActionReplyVoiceRatio(v2_2);
            this.D().l(v3_5);
        }
        int v2_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
        com.android.lib.base.utils.l.a.d(v2_3, "保存成功");
        if ((!com.yunke.api.live.d.a.a()) || (this.E() != com.yunke.api.live.model.LivePlatform.KS)) {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        } else {
            this.I();
            return;
        }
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
        this.G();
        return;
    }
}

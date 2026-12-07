package com.yunke.home.ui.interactionbank.show;
public final class ShowInteractionCommentDetailsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public com.yunke.api.live.model.InteractionAction a;
    public final kotlin.c b;

    public ShowInteractionCommentDetailsFragment()
    {
        this.b = kotlin.d.a(new com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment$simpleAudioPlayer$2(this));
        return;
    }

    private final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer A()
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer) this.b.getValue());
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer z(com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment p0)
    {
        return p0.A();
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_2;
        super.onCreate(p2);
        int v2_1 = this.getArguments();
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = ((com.yunke.api.live.model.InteractionAction) v2_1.getParcelable("DATA"));
        }
        this.a = v2_2;
        return;
    }

    public void onViewCreated(android.view.View p8, android.os.Bundle p9)
    {
        java.util.List v9_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        super.onViewCreated(p8, p9);
        com.yunke.home.view.flow.TagFlowLayout v8_19 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).titleBar;
        java.util.List v9_12 = this.a;
        com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment$b v0_1 = 0;
        if (v9_12 == null) {
            v9_1 = 0;
        } else {
            v9_1 = v9_12.getName();
        }
        String[] v1_15;
        v8_19.H(v9_1);
        ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment$a(this));
        com.yunke.home.view.flow.TagFlowLayout v8_16 = new com.yunke.home.ui.interactionbank.add.InteractionCommentVoiceAdapter(new com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment$onViewCreated$addInteractionCommentVoiceAdapter$1(this));
        java.util.List v9_11 = new com.yunke.home.ui.interactionbank.add.InteractionCommentTextAdapter();
        ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).rvReplyVoice.setAdapter(v8_16);
        String[] v1_7 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).rvReplyVoice;
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v1_7.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 5)));
        ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).rvReplyText.setAdapter(v9_11);
        String[] v1_13 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).rvReplyText;
        int v3_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
        v1_13.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_3, 5)));
        String[] v1_14 = this.a;
        if (v1_14 == null) {
            v1_15 = 0;
        } else {
            v1_15 = v1_14.getVoiceDetails();
        }
        if ((v1_15 == null) || (v1_15.isEmpty())) {
            String[] v1_19 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).clReplyVoice;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "clReplyVoice");
            x.c.e(v1_19);
        }
        String[] v1_21;
        String[] v1_20 = this.a;
        if (v1_20 == null) {
            v1_21 = 0;
        } else {
            v1_21 = v1_20.getTextDetails();
        }
        if ((v1_21 == null) || (v1_21.isEmpty())) {
            String[] v1_25 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).clReply;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "clReply");
            x.c.e(v1_25);
        }
        String[] v1_0;
        String[] v1_26 = this.a;
        if (v1_26 == null) {
            v1_0 = kotlin.collections.o.j();
        } else {
            v1_0 = v1_26.getVoiceDetails();
            if (v1_0 == null) {
            }
        }
        com.yunke.home.view.flow.TagFlowLayout v8_2;
        v8_16.b(v1_0);
        com.yunke.home.view.flow.TagFlowLayout v8_1 = this.a;
        if (v8_1 == null) {
            v8_2 = kotlin.collections.o.j();
        } else {
            v8_2 = v8_1.getTextDetails();
            if (v8_2 == null) {
            }
        }
        v9_11.b(v8_2);
        com.yunke.home.view.flow.TagFlowLayout v8_3 = this.a;
        if (v8_3 != null) {
            v0_1 = v8_3.getAction();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "danmu")) {
            androidx.constraintlayout.widget.ConstraintLayout v7_3 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).llChooseLabel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "llChooseLabel");
            x.c.e(v7_3);
            return;
        } else {
            java.util.List v9_5;
            com.yunke.home.view.flow.TagFlowLayout v8_8 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).llChooseLabel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "llChooseLabel");
            x.c.r(v8_8);
            com.yunke.home.view.flow.TagFlowLayout v8_11 = ((com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding) this.getVb()).tvCommentWords;
            java.util.List v9_3 = this.a;
            if (v9_3 == null) {
                v9_5 = kotlin.collections.o.j();
            } else {
                com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment$b v0_2 = v9_3.getValue();
                if (v0_2 == null) {
                } else {
                    v9_5 = kotlin.text.StringsKt__StringsKt.z0(v0_2, new String[] {","}), 0, 0, 6, 0);
                    if (v9_5 == null) {
                    }
                }
            }
            v8_11.setAdapter(new com.yunke.home.ui.interactionbank.show.ShowInteractionCommentDetailsFragment$b(this, v9_5));
            return;
        }
    }
}

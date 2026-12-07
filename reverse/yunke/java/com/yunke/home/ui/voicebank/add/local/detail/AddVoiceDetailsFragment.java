package com.yunke.home.ui.voicebank.add.local.detail;
public final class AddVoiceDetailsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$Companion Companion;
    public com.luck.picture.lib.entity.LocalMedia a;
    public String b;
    public boolean c;
    public final kotlin.c d;
    public com.lxj.xpopup.core.BasePopupView e;
    public final kotlin.c f;

    static AddVoiceDetailsFragment()
    {
        com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.Companion = new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$Companion(0);
        return;
    }

    public AddVoiceDetailsFragment()
    {
        this.b = "";
        this.c = 1;
        kotlin.c v0_1 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel), new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$special$$inlined$viewModels$default$5(this, v0_1));
        this.f = kotlin.d.a(new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$simpleAudioPlayer$2(this));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.R(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.S(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.T(p0, p1);
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView E(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel F(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0)
    {
        return p0.P();
    }

    public static final synthetic void G(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, boolean p1)
    {
        p0.U(p1);
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, com.luck.picture.lib.entity.LocalMedia p1)
    {
        p0.V(p1);
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, com.luck.picture.lib.entity.LocalMedia p1)
    {
        p0.a = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.e = p1;
        return;
    }

    private final void K()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_back_page_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_content_no_save);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$a(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void M()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_del_reply_voice_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_del_voice_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$b(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer O()
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer) this.f.getValue());
    }

    public static final void Q(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        j1.e v4_4 = j1.f.c(p3).e(k1.d.b()).h(9).c(0).a(0).g(l2.a.g());
        if (p3.c) {
            v4_4.f(600).e(104857600);
        }
        v4_4.forResult(new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$d(p3));
        return;
    }

    public static final void R(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.M();
        return;
    }

    public static final void S(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p18, android.view.View p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "this$0");
        int v1_1 = ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) p18.getVb()).etVoiceName.getText().toString();
        if (v1_1.length() != 0) {
            androidx.fragment.app.FragmentActivity v2_1 = p18.a;
            if (v2_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                androidx.fragment.app.FragmentActivity v2_2 = v2_1.getRealPath();
                if ((v2_2 != null) && (v2_2.length() != 0)) {
                    androidx.fragment.app.FragmentActivity v2_4 = p18.requireActivity();
                    android.content.Intent v3_1 = new android.content.Intent();
                    com.yunke.home.model.db.table.VoiceMaterialEntity v4_1 = new com.yunke.home.model.db.table.VoiceMaterialEntity(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
                    v4_1.setFileName(v1_1);
                    int v1_3 = p18.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                    int v1_4 = v1_3.getRealPath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getRealPath(...)");
                    v4_1.setFilePath(v1_4);
                    int v1_5 = p18.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                    v4_1.setVoiceDuration(v1_5.getDuration());
                    v3_1.putExtra("voiceMaterial", v4_1);
                    v2_4.setResult(-1, v3_1);
                }
            }
            p18.requireActivity().finish();
            return;
        } else {
            androidx.fragment.app.FragmentActivity v0_3 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.s("请输入语音文件名称", v0_3);
            return;
        }
    }

    public static final void T(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        String v3_1 = p2.a;
        if (v3_1 != null) {
            com.yunke.home.ui.voicebank.player.SimpleAudioPlayer v2_1 = p2.O();
            String v3_2 = v3_1.getRealPath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getRealPath(...)");
            com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.l(v2_1, v3_2, 0, 2, 0);
        }
        return;
    }

    private final void W()
    {
        androidx.lifecycle.LiveData v0_1 = this.P().c();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$e v3_1 = new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$e;
        v3_1(new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void initView()
    {
        android.widget.ImageView v0_17;
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).titleBar.H(this.b);
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$c(this));
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).titleBar.H(this.b);
        this.U(1);
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).tvChooseFileBtn.setOnClickListener(new com.yunke.home.ui.voicebank.add.local.detail.a(this));
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).ivChooseFileDel.setOnClickListener(new com.yunke.home.ui.voicebank.add.local.detail.b(this));
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.voicebank.add.local.detail.c(this));
        if (!this.c) {
            v0_17 = 86400;
        } else {
            v0_17 = 600;
        }
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).rbSoundRecordingFileBtn.c(v0_17, new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$initView$5(this));
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).tvChooseFilePlay.setOnClickListener(new com.yunke.home.ui.voicebank.add.local.detail.d(this));
        android.widget.ImageView v0_23 = ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).tvReplyMsg;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "tvReplyMsg");
        x.c.s(v0_23, this.c);
        android.widget.ImageView v0_27 = ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).ivReplyUpImg;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_27, "ivReplyUpImg");
        x.c.s(v0_27, this.c);
        android.widget.ImageView v0_30 = ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).tvSoundRecordingMsg;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_30, "tvSoundRecordingMsg");
        x.c.s(v0_30, this.c);
        android.widget.ImageView v0_34 = ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).ivSoundRecordingImg;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_34, "ivSoundRecordingImg");
        x.c.s(v0_34, this.c);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.Q(p0, p1);
        return;
    }

    public final String L(long p5)
    {
        String v5_4 = (p5 / ((long) 1000));
        String v4_3 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf((v5_4 / ((long) 60))), Long.valueOf((v5_4 % ((long) 60)))}), 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "format(...)");
        return v4_3;
    }

    public final String N(long p5)
    {
        if (p5 >= 1024) {
            if (p5 >= 1048576) {
                if (p5 >= 1073741824) {
                    String v4_6 = String.format("%.2f GB", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p5) / 4742290407621132288))}), 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "format(...)");
                    return v4_6;
                } else {
                    String v4_12 = String.format("%.2f MB", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p5) / 4697254411347427328))}), 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_12, "format(...)");
                    return v4_12;
                }
            } else {
                String v4_19 = String.format("%.2f KB", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p5) / 4652218415073722368))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_19, "format(...)");
                return v4_19;
            }
        } else {
            String v4_20 = new StringBuilder;
            v4_20();
            v4_20.append(p5);
            v4_20.append(" B");
            return v4_20.toString();
        }
    }

    public final com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel P()
    {
        return ((com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel) this.d.getValue());
    }

    public final void U(boolean p5)
    {
        int v3_2;
        com.lihang.ShadowLayout v0_0 = this.getVb();
        int v1 = 8;
        if (!p5) {
            v3_2 = 8;
        } else {
            v3_2 = 0;
        }
        int v3_0;
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) v0_0).clReplyVoice.setVisibility(v3_2);
        com.lihang.ShadowLayout v0_1 = this.getVb();
        if (!p5) {
            v3_0 = 8;
        } else {
            v3_0 = 0;
        }
        int v3_1;
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) v0_1).clSoundRecording.setVisibility(v3_0);
        com.lihang.ShadowLayout v0_4 = this.getVb();
        if (p5) {
            v3_1 = 8;
        } else {
            v3_1 = 0;
        }
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) v0_4).clUpVoice.setVisibility(v3_1);
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = this.getVb();
        if (!p5) {
            v1 = 0;
        }
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) v4_1).clBottom.setVisibility(v1);
        return;
    }

    public final void V(com.luck.picture.lib.entity.LocalMedia p5)
    {
        this.U(0);
        this.a = p5;
        ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).tvUpFileName.setText(p5.getFileName());
        android.widget.TextView v0_3 = ((com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding) this.getVb()).tvUpFileMsg;
        String v1_1 = this.L(p5.getDuration());
        String v4_1 = this.N(p5.getSize());
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append(v1_1);
        v5_2.append(" ");
        v5_2.append(v4_1);
        v0_3.setText(v5_2.toString());
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        boolean v3_1;
        super.onCreate(p3);
        boolean v3_4 = this.getArguments();
        if (!v3_4) {
            v3_1 = 0;
        } else {
            v3_1 = v3_4.getString("title", this.b);
        }
        if (!v3_1) {
            v3_1 = this.b;
        }
        boolean v3_3;
        this.b = v3_1;
        boolean v3_2 = this.getArguments();
        if (!v3_2) {
            v3_3 = this.c;
        } else {
            v3_3 = v3_2.getBoolean("durationLimit", this.c);
        }
        this.c = v3_3;
        return;
    }

    public void onDestroyView()
    {
        com.lxj.xpopup.core.BasePopupView v0 = this.e;
        if (v0 != null) {
            v0.p();
        }
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.W();
        this.initView();
        return;
    }
}

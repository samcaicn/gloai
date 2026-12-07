package com.yunke.home.ui.interactionbank.detail;
public final class ShowInteractionFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$Companion Companion;
    public final kotlin.c d;
    public int e;
    public int f;
    public String g;
    public androidx.activity.result.ActivityResultLauncher h;
    public final kotlin.c i;
    public final kotlin.c j;

    static ShowInteractionFragment()
    {
        com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.Companion = new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$Companion(0);
        return;
    }

    public ShowInteractionFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_9 = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.detail.InteractionViewModel), new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$special$$inlined$viewModels$default$3(v0_9), new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$special$$inlined$viewModels$default$4(0, v0_9), new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$special$$inlined$viewModels$default$5(this, v0_9));
        this.i = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$adapter$2(this));
        this.j = kotlin.d.a(new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$audioPlayer$2(this));
        return;
    }

    public static synthetic void J(androidx.activity.result.ActivityResult p0)
    {
        com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.Z(p0);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0, String p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.c0(p0, p1, p2);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0, int p1)
    {
        p0.U(p1);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0, int p1)
    {
        p0.V(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.VoiceAdapter N(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0)
    {
        return p0.W();
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer O(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0)
    {
        return p0.X();
    }

    public static final synthetic int P(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.InteractionViewModel Q(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0)
    {
        return p0.Y();
    }

    public static final synthetic void R(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0)
    {
        p0.a0();
        return;
    }

    public static final synthetic void S(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p0, int p1)
    {
        p0.d0(p1);
        return;
    }

    private final void U(int p8)
    {
        com.yunke.home.model.vo.InteractionVO v0_2 = ((com.yunke.home.model.vo.InteractionVO) this.W().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getAudioInfo().getName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void V(int p5)
    {
        if (((com.yunke.home.model.vo.InteractionVO) this.W().getItem(p5)) != null) {
            int v0_4 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
            String v1_1 = this.getString(com.yunke.home.R$string.dialog_del_material);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getString(...)");
            String v3_1 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(new com.yunke.home.ui.dialog.DelDialog(v0_4, v1_1, v3_1)).J();
            return;
        } else {
            return;
        }
    }

    public static final void Z(androidx.activity.result.ActivityResult p0)
    {
        p0.getResultCode();
        return;
    }

    private final void b0()
    {
        String v0_10 = ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).titleBar;
        android.widget.TextView v1_7 = this.g;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("title");
            v1_7 = 0;
        }
        String v0_7;
        v0_10.H(v1_7);
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$c(this));
        String v0_4 = this.f;
        if (v0_4 == null) {
            v0_7 = this.getString(com.yunke.home.R$string.add_admission_interaction);
        } else {
            if (v0_4 == 1) {
                v0_7 = this.getString(com.yunke.home.R$string.add_thumb_up_comments);
            } else {
                if (v0_4 == 2) {
                    v0_7 = this.getString(com.yunke.home.R$string.add_focus_on_interaction);
                } else {
                    v0_7 = "";
                }
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.interactionbank.detail.b(this, v0_7));
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).tvAdd.setText(v0_7);
        return;
    }

    public static final void c0(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p6, String p7, android.view.View p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "$title");
        int v8_2 = p6.h;
        if (v8_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v8_2 = 0;
        }
        android.content.Context v1 = p6.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        v8_2.launch(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsActivity$Companion.build$default(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsActivity.Companion, v1, p7, 0, 4, 0));
        return;
    }

    private final void d0(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$d(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void e0()
    {
        androidx.lifecycle.LiveData v0_1 = this.Y().h();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$b v3_1 = new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$b;
        v3_1(new com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void C()
    {
        super.C();
        this.e = 0;
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.interactionbank.detail.VoiceAdapter v1 = this.W();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.interactionbank.detail.VoiceAdapter W()
    {
        return ((com.yunke.home.ui.interactionbank.detail.VoiceAdapter) this.i.getValue());
    }

    public final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer X()
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer) this.j.getValue());
    }

    public final com.yunke.home.ui.interactionbank.detail.InteractionViewModel Y()
    {
        return ((com.yunke.home.ui.interactionbank.detail.InteractionViewModel) this.d.getValue());
    }

    public final void a0()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "clBottom");
        x.c.s(v0_2, this.W().isEmpty());
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.activity.result.ActivityResultLauncher v3_2;
        super.onCreate(p3);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        androidx.activity.result.ActivityResultLauncher v3_1 = this.getArguments();
        if (v3_1 == null) {
            v3_2 = this.f;
        } else {
            v3_2 = v3_1.getInt("type", this.f);
        }
        androidx.activity.result.ActivityResultLauncher v3_5;
        this.f = v3_2;
        androidx.activity.result.ActivityResultLauncher v3_3 = this.getArguments();
        if (v3_3 == null) {
            v3_5 = 0;
        } else {
            v3_5 = v3_3.getString("title");
        }
        if (v3_5 != null) {
            this.g = v3_5;
            androidx.activity.result.ActivityResultLauncher v3_8 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.interactionbank.detail.a());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "registerForActivityResult(...)");
            this.h = v3_8;
            return;
        } else {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.b0();
        this.e0();
        this.c();
        return;
    }
}

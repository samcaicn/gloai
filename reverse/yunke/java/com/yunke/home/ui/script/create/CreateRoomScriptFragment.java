package com.yunke.home.ui.script.create;
public final class CreateRoomScriptFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.script.create.CreateRoomScriptFragment$Companion Companion;
    public final kotlin.c a;
    public final androidx.activity.result.ActivityResultLauncher b;

    static CreateRoomScriptFragment()
    {
        com.yunke.home.ui.script.create.CreateRoomScriptFragment.Companion = new com.yunke.home.ui.script.create.CreateRoomScriptFragment$Companion(0);
        return;
    }

    public CreateRoomScriptFragment()
    {
        androidx.activity.result.ActivityResultLauncher v0_6 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.script.create.CreateRoomScriptFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.script.create.CreateRoomScriptFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.script.create.CreateRoomScriptViewModel), new com.yunke.home.ui.script.create.CreateRoomScriptFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.script.create.CreateRoomScriptFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.script.create.CreateRoomScriptFragment$special$$inlined$viewModels$default$5(this, v0_6));
        androidx.activity.result.ActivityResultLauncher v0_5 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.create.a(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "registerForActivityResult(...)");
        this.b = v0_5;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.script.create.CreateRoomScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateRoomScriptFragment.J(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.script.create.CreateRoomScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateRoomScriptFragment.K(p0, p1);
        return;
    }

    public static final synthetic Long C(com.yunke.home.ui.script.create.CreateRoomScriptFragment p0)
    {
        return p0.E();
    }

    public static final void D(com.yunke.home.ui.script.create.CreateRoomScriptFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            android.widget.TextView v3_1;
            android.widget.TextView v3_7 = p3.getData();
            if (v3_7 == null) {
                v3_1 = 0;
            } else {
                v3_1 = ((com.yunke.api.home.model.SpeakInfo) v3_7.getParcelableExtra("speak_info"));
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1, "null cannot be cast to non-null type com.yunke.api.home.model.SpeakInfo");
            p2.F().g(v3_1);
            ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) p2.getVb()).tvSpeakerValue.setText(v3_1.getName());
            ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) p2.getVb()).tvSpeakerValue.setTextColor(p2.getResources().getColor(com.yunke.home.R$color.color_1a1a1a, 0));
            return;
        } else {
            return;
        }
    }

    public static final void J(com.yunke.home.ui.script.create.CreateRoomScriptFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.b.launch(new android.content.Intent(p2.requireContext(), com.yunke.home.ui.timbre.ChooseSpeakerActivity));
        return;
    }

    public static final void K(com.yunke.home.ui.script.create.CreateRoomScriptFragment p6, android.view.View p7)
    {
        Long v7_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        Long v7_15 = ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) p6.getVb()).etTitle.getText();
        if (v7_15 == null) {
            v7_3 = "";
        } else {
            Long v7_1 = v7_15.toString();
            if (v7_1 == null) {
            } else {
                v7_3 = kotlin.text.StringsKt__StringsKt.T0(v7_1).toString();
                if (v7_3 == null) {
                }
            }
        }
        String v3 = v7_3;
        if (!kotlin.text.StringsKt__StringsKt.W(v3)) {
            com.yunke.api.home.model.SpeakInfo v4 = p6.F().d();
            if (v4 != null) {
                if ((!p6.G()) || (p6.E() == null)) {
                    p6.F().f(v3, v4, new com.yunke.home.ui.script.create.CreateRoomScriptFragment$setupClick$2$2(p6));
                    return;
                } else {
                    com.yunke.home.ui.script.create.CreateRoomScriptViewModel v0_3 = p6.F();
                    Long v7_11 = p6.E();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_11);
                    v0_3.h(v7_11.longValue(), v3, v4, new com.yunke.home.ui.script.create.CreateRoomScriptFragment$setupClick$2$1(p6));
                    return;
                }
            } else {
                long v1_1 = p6.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                String v6_1 = p6.getString(com.yunke.home.R$string.please_select_timbre);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "getString(...)");
                com.android.lib.base.utils.l.a.d(v1_1, v6_1);
                return;
            }
        } else {
            String v6_2 = p6.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v6_2, "请输入剧本标题");
            return;
        }
    }

    private final void L()
    {
        ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.script.create.CreateRoomScriptFragment$b(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.script.create.CreateRoomScriptFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.create.CreateRoomScriptFragment.D(p0, p1);
        return;
    }

    public final Long E()
    {
        Long v5_1 = this.getArguments();
        if (v5_1 != null) {
            Long v5_2 = Long.valueOf(v5_1.getLong("script_id", -1));
            if (v5_2.longValue() > 0) {
                return v5_2;
            }
        }
        return 0;
    }

    public final com.yunke.home.ui.script.create.CreateRoomScriptViewModel F()
    {
        return ((com.yunke.home.ui.script.create.CreateRoomScriptViewModel) this.a.getValue());
    }

    public final boolean G()
    {
        if (this.E() == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void H()
    {
        this.F().b().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.script.create.CreateRoomScriptFragment$a(new com.yunke.home.ui.script.create.CreateRoomScriptFragment$observe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.F().c();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.script.create.CreateRoomScriptFragment$a v4_1 = new com.yunke.home.ui.script.create.CreateRoomScriptFragment$a;
        v4_1(new com.yunke.home.ui.script.create.CreateRoomScriptFragment$observe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public final void I()
    {
        ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) this.getVb()).layoutChooseSpeaker.setOnClickListener(new com.yunke.home.ui.script.create.b(this));
        ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) this.getVb()).btnSave.setOnClickListener(new com.yunke.home.ui.script.create.c(this));
        return;
    }

    public void onViewPrepared(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        this.L();
        if (this.G()) {
            ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) this.getVb()).titleBar.H("修改剧本");
            long v2_1 = this.E();
            if (v2_1 != 0) {
                this.F().e(v2_1.longValue());
            }
        }
        this.I();
        this.H();
        return;
    }
}

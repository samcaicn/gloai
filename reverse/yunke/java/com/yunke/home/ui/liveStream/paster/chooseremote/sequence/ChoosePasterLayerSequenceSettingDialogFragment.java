package com.yunke.home.ui.liveStream.paster.chooseremote.sequence;
public final class ChoosePasterLayerSequenceSettingDialogFragment extends com.lxj.xpopup.core.BottomPopupView {
    public androidx.recyclerview.widget.RecyclerView A;
    public android.widget.ImageView B;
    public android.widget.ImageView C;
    public android.widget.EditText D;
    public android.widget.TextView E;
    public android.widget.TextView F;
    public android.widget.TextView G;
    public java.util.List H;
    public final String w;
    public final com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceAdapter x;
    public com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a y;
    public com.yunke.api.live.model.PasterPlayMode z;

    public ChoosePasterLayerSequenceSettingDialogFragment(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "materialTypeName");
        super(p3);
        super.w = p4;
        super.x = new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceAdapter();
        super.z = new com.yunke.api.live.model.PasterPlayMode(0, 0, 3, 0);
        super.H = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment.V(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment.W(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment.X(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment.U(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment.Y(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceAdapter S(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0)
    {
        return p0.x;
    }

    public static final synthetic java.util.List T(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0)
    {
        return p0.H;
    }

    public static final void U(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void W(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.p();
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a v2_5 = p1.D;
        if (v2_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etTime");
            v2_5 = 0;
        }
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a v2_3;
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a v2_2 = kotlin.text.s.l(v2_5.getText().toString());
        if (v2_2 == null) {
            v2_3 = 5;
        } else {
            v2_3 = v2_2.intValue();
        }
        p1.z.setIntervalMinute(v2_3);
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a v2_4 = p1.y;
        if (v2_4 != null) {
            v2_4.a(p1.z, p1.x.getItems());
        }
        return;
    }

    public static final void X(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$onCreate$4$1(p6, 0), 3, 0);
        p6.Z(new com.yunke.api.live.model.PasterPlayMode(0, 0, 3, 0));
        return;
    }

    public static final void Y(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        int v7_1 = 0;
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$onCreate$5$1(p6, 0), 3, 0);
        com.yunke.api.live.model.PasterPlayMode v0_0 = p6.D;
        if (v0_0 != null) {
            v7_1 = v0_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etTime");
        }
        int v7_5;
        int v7_4 = kotlin.text.s.l(v7_1.getText().toString());
        if (v7_4 == 0) {
            v7_5 = 5;
        } else {
            v7_5 = v7_4.intValue();
        }
        p6.Z(new com.yunke.api.live.model.PasterPlayMode(1, v7_5));
        return;
    }

    private final void Z(com.yunke.api.live.model.PasterPlayMode p7)
    {
        int v7_3;
        this.z = p7;
        int v0_1 = 0;
        if (p7.getMode() != 0) {
            v7_3 = 0;
        } else {
            v7_3 = 1;
        }
        this.x.s(v7_3);
        String v2_0 = this.E;
        int v3_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvSequentialPlay");
            v2_0 = 0;
        }
        int v5_0;
        int v4_0 = this.getContext();
        if (v7_3 == 0) {
            v5_0 = com.yunke.home.R$color.color_6c7b92;
        } else {
            v5_0 = com.yunke.home.R$color.color_1d7bff;
        }
        v2_0.setTextColor(v4_0.getColor(v5_0));
        String v2_2 = this.F;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvShufflePlay");
            v2_2 = 0;
        }
        int v5_1;
        int v4_2 = this.getContext();
        if (v7_3 != 0) {
            v5_1 = com.yunke.home.R$color.color_6c7b92;
        } else {
            v5_1 = com.yunke.home.R$color.color_1d7bff;
        }
        v2_2.setTextColor(v4_2.getColor(v5_1));
        String v2_4 = this.B;
        if (v2_4 != null) {
            int v4_4;
            if (v7_3 == 0) {
                v4_4 = com.yunke.home.R$drawable.icon_sequential_play;
            } else {
                v4_4 = com.yunke.home.R$drawable.icon_sequential_play_choose;
            }
            v2_4.setImageResource(v4_4);
        }
        String v2_5 = this.C;
        if (v2_5 != null) {
            int v4_5;
            if (v7_3 == 0) {
                v4_5 = com.yunke.home.R$drawable.icon_shuffle_play;
            } else {
                v4_5 = com.yunke.home.R$drawable.icon_shuffle_play_choose;
            }
            v2_5.setImageResource(v4_5);
        }
        String v2_6 = this.G;
        if (v2_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayWithMaterialTips");
            v2_6 = 0;
        }
        int v5_2;
        x.c.s(v2_6, v7_3);
        android.view.View vtmp6 = this.findViewById(com.yunke.home.R$id.iv_sequential_play_choose);
        if (v7_3 == 0) {
            v5_2 = 8;
        } else {
            v5_2 = 0;
        }
        ((android.widget.ImageView) vtmp6).setVisibility(v5_2);
        android.view.View vtmp7 = this.findViewById(com.yunke.home.R$id.iv_shuffle_play_choose);
        if (v7_3 != 0) {
            v0_1 = 8;
        }
        String v2_14;
        ((android.widget.ImageView) vtmp7).setVisibility(v0_1);
        android.view.View vtmp8 = this.findViewById(com.yunke.home.R$id.sequential_play_base);
        if (v7_3 == 0) {
            v2_14 = com.yunke.home.R$drawable.bg_f7_25;
        } else {
            v2_14 = com.yunke.home.R$drawable.bg_line_1d7bff_25;
        }
        String v2_16;
        ((androidx.constraintlayout.widget.ConstraintLayout) vtmp8).setBackgroundResource(v2_14);
        android.view.View vtmp9 = this.findViewById(com.yunke.home.R$id.shuffle_play_base);
        if (v7_3 != 0) {
            v2_16 = com.yunke.home.R$drawable.bg_f7_25;
        } else {
            v2_16 = com.yunke.home.R$drawable.bg_line_1d7bff_25;
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) vtmp9).setBackgroundResource(v2_16);
        int v0_8 = this.D;
        if (v0_8 != 0) {
            v3_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etTime");
        }
        x.c.s(v3_0, (v7_3 ^ 1));
        int v0_12 = this.findViewById(com.yunke.home.R$id.tv_time_01);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "findViewById(...)");
        x.c.s(v0_12, (v7_3 ^ 1));
        android.view.View v6_1 = this.findViewById(com.yunke.home.R$id.tv_time_02);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "findViewById(...)");
        x.c.s(v6_1, (v7_3 ^ 1));
        return;
    }

    public void D()
    {
        super.D();
        this.A = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        this.B = ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_sequential_play));
        this.C = ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_shuffle_play));
        com.yunke.api.live.model.PasterPlayMode v0_9 = this.findViewById(com.yunke.home.R$id.et_time);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "findViewById(...)");
        this.D = ((android.widget.EditText) v0_9);
        com.yunke.api.live.model.PasterPlayMode v0_12 = this.findViewById(com.yunke.home.R$id.tv_sequential_play);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "findViewById(...)");
        this.E = ((android.widget.TextView) v0_12);
        com.yunke.api.live.model.PasterPlayMode v0_16 = this.findViewById(com.yunke.home.R$id.tv_shuffle_play);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "findViewById(...)");
        this.F = ((android.widget.TextView) v0_16);
        com.yunke.api.live.model.PasterPlayMode v0_19 = this.findViewById(com.yunke.home.R$id.tvPlayWithMaterialTips);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "findViewById(...)");
        com.yunke.api.live.model.PasterPlayMode v0_20 = ((android.widget.TextView) v0_19);
        this.G = v0_20;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayWithMaterialTips");
            v0_20 = 0;
        }
        java.util.List v1_4 = this.w;
        android.content.Context v2_3 = new StringBuilder();
        v2_3.append(v1_4);
        v2_3.append("切换时自动切换下一个场景");
        v0_20.setText(v2_3.toString());
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.c(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.d(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.e(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.sequential_play_base)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.f(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.shuffle_play_base)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.g(this));
        this.x.setAnimationEnable(1);
        com.yunke.api.live.model.PasterPlayMode v0_42 = this.A;
        if (v0_42 != null) {
            v0_42.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        }
        com.yunke.api.live.model.PasterPlayMode v0_43 = this.A;
        if (v0_43 != null) {
            v0_43.setAdapter(this.x);
        }
        this.x.setStateViewEnable(1);
        this.x.setStateView(new com.yunke.home.view.EmptyView(this.getContext(), com.yunke.home.R$drawable.icon_empty_bg, w.d.d(com.yunke.home.R$string.empty_msg), 300));
        this.x.submitList(this.H);
        this.Z(this.z);
        return;
    }

    public final void a0(java.util.List p2, com.yunke.api.live.model.PasterPlayMode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pasterMode");
        this.H.clear();
        this.H.addAll(p2);
        this.z = p3;
        return;
    }

    public final com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment b0(com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_paster_setting;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1061997773));
    }

    public int getMaxWidth()
    {
        return -1;
    }
}

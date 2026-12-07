package com.yunke.home.ui.liveStream.paster.sequence;
public final class ChoosePasterSequenceSettingDialogFragment extends com.lxj.xpopup.core.BottomPopupView {
    public android.widget.ImageView A;
    public android.widget.ImageView B;
    public android.widget.EditText C;
    public java.util.List D;
    public final com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter w;
    public com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment$a x;
    public boolean y;
    public androidx.recyclerview.widget.RecyclerView z;

    public ChoosePasterSequenceSettingDialogFragment(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.w = new com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter();
        super.y = 1;
        super.D = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment.V(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment.X(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment.W(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment.U(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment.Y(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter S(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0)
    {
        return p0.w;
    }

    public static final synthetic java.util.List T(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0)
    {
        return p0.D;
    }

    public static final void U(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void W(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.p();
        int v3_4 = p2.C;
        if (v3_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etTime");
            v3_4 = 0;
        }
        int v3_3;
        int v3_2 = kotlin.text.s.l(v3_4.getText().toString());
        if (v3_2 == 0) {
            v3_3 = 5;
        } else {
            v3_3 = v3_2.intValue();
        }
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment$a v0 = p2.x;
        if (v0 != null) {
            v0.a(p2.y, p2.w.getItems(), v3_3);
        }
        return;
    }

    public static final void X(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment$onCreate$4$1(p6, 0), 3, 0);
        p6.Z(1);
        return;
    }

    public static final void Y(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment$onCreate$5$1(p6, 0), 3, 0);
        p6.Z(0);
        return;
    }

    private final void Z(boolean p5)
    {
        int v2_0;
        this.y = p5;
        this.w.s(p5);
        int v0_12 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_sequential_play));
        String v1_11 = this.getContext();
        if (p5 == 0) {
            v2_0 = com.yunke.home.R$color.color_6c7b92;
        } else {
            v2_0 = com.yunke.home.R$color.color_1d7bff;
        }
        int v2_2;
        v0_12.setTextColor(v1_11.getColor(v2_0));
        int v0_4 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_shuffle_play));
        String v1_1 = this.getContext();
        if (p5 != 0) {
            v2_2 = com.yunke.home.R$color.color_6c7b92;
        } else {
            v2_2 = com.yunke.home.R$color.color_1d7bff;
        }
        v0_4.setTextColor(v1_1.getColor(v2_2));
        int v0_5 = this.A;
        if (v0_5 != 0) {
            int v2_3;
            String v1_4 = com.bumptech.glide.Glide.with(this.getContext());
            if (p5 == 0) {
                v2_3 = com.yunke.home.R$drawable.icon_sequential_play;
            } else {
                v2_3 = com.yunke.home.R$drawable.icon_sequential_play_choose;
            }
            v1_4.load(Integer.valueOf(v2_3)).into(v0_5);
        }
        int v0_7 = this.B;
        if (v0_7 != 0) {
            int v2_5;
            String v1_7 = com.bumptech.glide.Glide.with(this.getContext());
            if (p5 != 0) {
                v2_5 = com.yunke.home.R$drawable.icon_shuffle_play;
            } else {
                v2_5 = com.yunke.home.R$drawable.icon_shuffle_play_choose;
            }
            v1_7.load(Integer.valueOf(v2_5)).into(v0_7);
        }
        com.bumptech.glide.RequestBuilder v3;
        android.view.View vtmp11 = this.findViewById(com.yunke.home.R$id.iv_sequential_play_choose);
        String v1_9 = 8;
        if (p5 == 0) {
            v3 = 8;
        } else {
            v3 = 0;
        }
        ((android.widget.ImageView) vtmp11).setVisibility(v3);
        android.view.View vtmp18 = this.findViewById(com.yunke.home.R$id.iv_shuffle_play_choose);
        if (p5 == 0) {
            v1_9 = 0;
        }
        String v1_10;
        ((android.widget.ImageView) vtmp18).setVisibility(v1_9);
        android.view.View vtmp19 = this.findViewById(com.yunke.home.R$id.sequential_play_base);
        if (p5 == 0) {
            v1_10 = com.yunke.home.R$drawable.bg_f7_25;
        } else {
            v1_10 = com.yunke.home.R$drawable.bg_line_1d7bff_25;
        }
        String v1_12;
        ((androidx.constraintlayout.widget.ConstraintLayout) vtmp19).setBackgroundResource(v1_10);
        android.view.View vtmp20 = this.findViewById(com.yunke.home.R$id.shuffle_play_base);
        if (p5 != 0) {
            v1_12 = com.yunke.home.R$drawable.bg_f7_25;
        } else {
            v1_12 = com.yunke.home.R$drawable.bg_line_1d7bff_25;
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) vtmp20).setBackgroundResource(v1_12);
        int v0_22 = this.C;
        if (v0_22 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etTime");
            v0_22 = 0;
        }
        x.c.s(v0_22, (p5 ^ 1));
        int v0_25 = this.findViewById(com.yunke.home.R$id.tv_time_01);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_25, "findViewById(...)");
        x.c.s(v0_25, (p5 ^ 1));
        android.view.View v4_1 = this.findViewById(com.yunke.home.R$id.tv_time_02);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "findViewById(...)");
        x.c.s(v4_1, (p5 ^ 1));
        return;
    }

    public void D()
    {
        super.D();
        this.z = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        this.A = ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_sequential_play));
        this.B = ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_shuffle_play));
        boolean v0_5 = this.findViewById(com.yunke.home.R$id.et_time);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "findViewById(...)");
        this.C = ((android.widget.EditText) v0_5);
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.sequence.c(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.sequence.d(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.sequence.e(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.sequential_play_base)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.sequence.f(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.shuffle_play_base)).setOnClickListener(new com.yunke.home.ui.liveStream.paster.sequence.g(this));
        this.w.setAnimationEnable(1);
        boolean v0_26 = this.z;
        if (v0_26) {
            v0_26.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        }
        boolean v0_27 = this.z;
        if (v0_27) {
            v0_27.setAdapter(this.w);
        }
        this.w.setStateViewEnable(1);
        this.w.setStateView(new com.yunke.home.view.EmptyView(this.getContext(), com.yunke.home.R$drawable.icon_empty_bg, w.d.d(com.yunke.home.R$string.empty_msg), 300));
        this.w.submitList(this.D);
        this.Z(this.y);
        return;
    }

    public final void a0(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.D.clear();
        this.D.addAll(p2);
        this.y = p3;
        return;
    }

    public final com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment b0(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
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

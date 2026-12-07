package com.yunke.home.ui.liveStream.video.sequence;
public final class ChooseVideoSequenceSettingDialogFragment2 extends com.lxj.xpopup.core.BottomPopupView {
    public android.widget.ImageView A;
    public android.widget.ImageView B;
    public java.util.List C;
    public final com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 w;
    public com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2$a x;
    public boolean y;
    public androidx.recyclerview.widget.RecyclerView z;

    public ChooseVideoSequenceSettingDialogFragment2(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.w = new com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2();
        super.y = 1;
        super.C = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2.V(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2.U(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2.T(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 Q(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0)
    {
        return p0.w;
    }

    public static final synthetic java.util.List R(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0)
    {
        return p0.C;
    }

    public static final synthetic void S(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0, boolean p1)
    {
        p0.W(p1);
        return;
    }

    public static final void T(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void U(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.p();
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2$a v2_1 = p1.x;
        if (v2_1 != null) {
            v2_1.a(p1.y, p1.w.getItems());
        }
        return;
    }

    private final void W(boolean p5)
    {
        Integer v2_0;
        this.y = p5;
        this.w.s(p5);
        int v0_11 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_sequential_play));
        int v1_11 = this.getContext();
        if (p5 == 0) {
            v2_0 = com.yunke.home.R$color.color_6c7b92;
        } else {
            v2_0 = com.yunke.home.R$color.color_1d7bff;
        }
        Integer v2_1;
        v0_11.setTextColor(v1_11.getColor(v2_0));
        int v0_3 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_shuffle_play));
        int v1_1 = this.getContext();
        if (p5 != 0) {
            v2_1 = com.yunke.home.R$color.color_6c7b92;
        } else {
            v2_1 = com.yunke.home.R$color.color_1d7bff;
        }
        v0_3.setTextColor(v1_1.getColor(v2_1));
        int v0_4 = this.A;
        if (v0_4 != 0) {
            Integer v2_2;
            int v1_4 = com.bumptech.glide.Glide.with(this.getContext());
            if (p5 == 0) {
                v2_2 = com.yunke.home.R$drawable.icon_sequential_play;
            } else {
                v2_2 = com.yunke.home.R$drawable.icon_sequential_play_choose;
            }
            v1_4.load(Integer.valueOf(v2_2)).into(v0_4);
        }
        int v0_6 = this.B;
        if (v0_6 != 0) {
            Integer v2_4;
            int v1_7 = com.bumptech.glide.Glide.with(this.getContext());
            if (p5 != 0) {
                v2_4 = com.yunke.home.R$drawable.icon_shuffle_play;
            } else {
                v2_4 = com.yunke.home.R$drawable.icon_shuffle_play_choose;
            }
            v1_7.load(Integer.valueOf(v2_4)).into(v0_6);
        }
        com.bumptech.glide.RequestBuilder v3;
        android.view.View vtmp11 = this.findViewById(com.yunke.home.R$id.iv_sequential_play_choose);
        int v1_9 = 8;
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
        int v1_10;
        ((android.widget.ImageView) vtmp18).setVisibility(v1_9);
        android.view.View vtmp19 = this.findViewById(com.yunke.home.R$id.sequential_play_base);
        if (p5 == 0) {
            v1_10 = com.yunke.home.R$drawable.bg_f7_25;
        } else {
            v1_10 = com.yunke.home.R$drawable.bg_line_1d7bff_25;
        }
        int v5_1;
        ((androidx.constraintlayout.widget.ConstraintLayout) vtmp19).setBackgroundResource(v1_10);
        android.view.View vtmp20 = this.findViewById(com.yunke.home.R$id.shuffle_play_base);
        if (p5 != 0) {
            v5_1 = com.yunke.home.R$drawable.bg_f7_25;
        } else {
            v5_1 = com.yunke.home.R$drawable.bg_line_1d7bff_25;
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) vtmp20).setBackgroundResource(v5_1);
        return;
    }

    public void D()
    {
        super.D();
        this.z = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        this.A = ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_sequential_play));
        this.B = ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_shuffle_play));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_choose_voice)).setText("已选视频");
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.e(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.f(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.g(this));
        java.util.List v1_7 = this.findViewById(com.yunke.home.R$id.sequential_play_base);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "findViewById(...)");
        x.c.n(v1_7, 0, new com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2$onCreate$4(this), 1, 0);
        android.content.Context v2_1 = this.findViewById(com.yunke.home.R$id.shuffle_play_base);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "findViewById(...)");
        x.c.n(v2_1, 0, new com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2$onCreate$5(this), 1, 0);
        this.w.setAnimationEnable(1);
        boolean v0_22 = this.z;
        if (v0_22) {
            v0_22.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        }
        boolean v0_23 = this.z;
        if (v0_23) {
            v0_23.setAdapter(this.w);
        }
        this.w.setStateViewEnable(1);
        this.w.setStateView(new com.yunke.home.view.EmptyView(this.getContext(), com.yunke.home.R$drawable.icon_empty_bg, w.d.d(com.yunke.home.R$string.empty_msg), 300));
        this.w.submitList(this.C);
        this.W(this.y);
        return;
    }

    public final void X(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.C.clear();
        this.C.addAll(p2);
        this.y = p3;
        return;
    }

    public final com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 Y(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_voice_setting;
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

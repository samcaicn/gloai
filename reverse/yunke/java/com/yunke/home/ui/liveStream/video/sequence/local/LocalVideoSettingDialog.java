package com.yunke.home.ui.liveStream.video.sequence.local;
public final class LocalVideoSettingDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 A;
    public int B;
    public final java.util.List C;
    public java.util.List D;
    public kotlin.Pair E;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog F;
    public int w;
    public final boolean x;
    public final com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$a y;
    public com.yunke.home.databinding.DialogLocalVideoSettingBinding z;

    public LocalVideoSettingDialog(android.content.Context p2, java.util.List p3, java.util.HashMap p4, int p5, boolean p6, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$a p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sourceList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "mListener");
        super(p2);
        super.w = p5;
        super.x = p6;
        super.y = p7;
        super.A = new com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2();
        super.C = new java.util.ArrayList();
        super.D = new java.util.ArrayList();
        java.util.Iterator v2_7 = p3.iterator();
        while (v2_7.hasNext()) {
            java.util.List v5_6;
            com.yunke.home.model.vo.ChooseVideoLibraryVO v3_3 = ((com.yunke.home.model.vo.ChooseVideoLibraryVO) v2_7.next());
            super.C.add(v3_3);
            if (p4 == null) {
                v5_6 = new java.util.ArrayList();
            } else {
                java.util.List v5_5 = ((java.util.List) p4.get(v3_3.getVideo().getId()));
                if (v5_5 == null) {
                } else {
                    v5_6 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v5_5);
                    if (v5_6 == null) {
                    }
                }
            }
            super.D.add(new com.yunke.home.model.vo.LocalVideoKeywordVO(v3_3, v5_6));
        }
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.d0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.b0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.f0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.c0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.e0(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog.g0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.databinding.DialogLocalVideoSettingBinding T(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0)
    {
        return p0.z;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 U(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0)
    {
        return p0.A;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$a V(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0)
    {
        return p0.y;
    }

    public static final synthetic java.util.List W(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0)
    {
        return p0.C;
    }

    public static final synthetic void X(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, int p1, com.yunke.home.model.vo.LocalVideoKeywordVO p2, java.util.List p3)
    {
        p0.i0(p1, p2, p3);
        return;
    }

    public static final void b0(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void c0(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        p6.w = 0;
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$setupListeners$2$1(p6, 0), 3, 0);
        p6.j0(0);
        return;
    }

    public static final void d0(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$setupListeners$3$1(p6, 0), 3, 0);
        p6.w = 1;
        p6.j0(1);
        return;
    }

    public static final void e0(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.w = 2;
        p0.j0(2);
        return;
    }

    public static final void f0(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$a v4_1 = p3.y;
        int v0 = p3.w;
        java.util.List v1 = p3.C;
        java.util.List v2_2 = p3.z;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v4_1.b(v0, v1, v2_2.rvKeyword.getList());
        p3.p();
        return;
    }

    public static final void g0(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    private final void h0()
    {
        this.A.setAnimationEnable(1);
        int v0_5 = this.z;
        com.yunke.home.databinding.DialogLocalVideoSettingBinding v2 = 0;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        int v0_1 = this.z;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setAdapter(this.A);
        this.A.setStateViewEnable(1);
        this.A.setStateView(new com.yunke.home.view.EmptyView(this.getContext(), com.yunke.home.R$drawable.icon_empty_bg, w.d.d(com.yunke.home.R$string.empty_msg), 300));
        this.A.submitList(this.C);
        int v0_7 = this.z;
        if (v0_7 != 0) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.rvKeyword.setData(this.D);
        this.j0(this.w);
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogLocalVideoSettingBinding v0_1 = com.yunke.home.databinding.DialogLocalVideoSettingBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.z = v0_1;
        this.h0();
        this.a0();
        return;
    }

    public final void Y(com.android.lib.base.data.Resource p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "resource");
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog v1_1 = this.F;
        if (v1_1 != null) {
            v1_1.U(p2);
        }
        return;
    }

    public final void Z(kotlin.Pair p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.E = p2;
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog v1_1 = this.F;
        if (v1_1 != null) {
            v1_1.V(((java.util.List) p2.getFirst()), ((java.util.List) p2.getSecond()));
        }
        return;
    }

    public final void a0()
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v0_0 = this.z;
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$b v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivClosed.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.c(this));
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v0_1 = this.z;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.sequentialPlayBase.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.d(this));
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v0_3 = this.z;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.shufflePlayBase.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.e(this));
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v0_5 = this.z;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.keywordPlayBase.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.f(this));
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v0_7 = this.z;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.slOk.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.g(this));
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v0_9 = this.z;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.slCancel.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.h(this));
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v0_11 = this.z;
        if (v0_11 != null) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.rvKeyword.setAddKeywordListener(new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$b(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_local_video_setting;
    }

    public final void i0(int p8, com.yunke.home.model.vo.LocalVideoKeywordVO p9, java.util.List p10)
    {
        android.content.Context v0_0 = this.F;
        if (v0_0 != null) {
            v0_0.p();
        }
        this.F = 0;
        this.y.c();
        android.content.Context v0_3 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getContext(...)");
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog v3_0 = new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog(v0_3);
        v3_0.W(new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$c(p10, v3_0, p9, this, p8));
        java.util.List v7_1 = this.E;
        if (v7_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
            java.util.List v7_4 = ((Iterable) v7_1.getSecond()).iterator();
            while (v7_4.hasNext()) {
                ((com.yunke.home.model.vo.ChooseLabelVO) v7_4.next()).setChoose(0);
            }
            java.util.List v7_5 = this.E;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_5);
            java.util.List v7_7 = ((java.util.List) v7_5.getFirst());
            java.util.List v9_2 = this.E;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_2);
            v3_0.V(v7_7, ((java.util.List) v9_2.getSecond()));
        }
        this.F = v3_0;
        java.util.List v7_8 = new y1.a$a;
        v7_8(this.getContext());
        java.util.List v9_6 = Boolean.FALSE;
        v7_8.i(v9_6).p(v9_6).h(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog v8_1).k(0).o(0).d(this.F).J();
        return;
    }

    public final void j0(int p10)
    {
        this.B = p10;
        String v0_0 = this.z;
        com.yunke.home.databinding.DialogLocalVideoSettingBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.sequentialPlayBase.setBackgroundResource(com.yunke.home.R$drawable.bg_f7_25);
        v0_0.shufflePlayBase.setBackgroundResource(com.yunke.home.R$drawable.bg_f7_25);
        v0_0.keywordPlayBase.setBackgroundResource(com.yunke.home.R$drawable.bg_f7_25);
        v0_0.tvSequentialPlay.setTextColor(this.getContext().getColor(com.yunke.home.R$color.color_6c7b92));
        v0_0.tvShufflePlay.setTextColor(this.getContext().getColor(com.yunke.home.R$color.color_6c7b92));
        v0_0.tvKeywordPlay.setTextColor(this.getContext().getColor(com.yunke.home.R$color.color_6c7b92));
        v0_0.ivSequentialPlay.setImageResource(com.yunke.home.R$drawable.icon_sequential_play);
        v0_0.ivShufflePlay.setImageResource(com.yunke.home.R$drawable.icon_shuffle_play);
        v0_0.ivKeywordPlay.setImageResource(com.yunke.home.R$drawable.icon_keyword_play);
        v0_0.ivSequentialPlayChoose.setVisibility(8);
        v0_0.ivShufflePlayChoose.setVisibility(8);
        v0_0.ivKeywordPlayChoose.setVisibility(8);
        int v4_1 = 1;
        if (p10 == 0) {
            v0_0.sequentialPlayBase.setBackgroundResource(com.yunke.home.R$drawable.bg_line_1d7bff_25);
            v0_0.tvSequentialPlay.setTextColor(this.getContext().getColor(com.yunke.home.R$color.color_1d7bff));
            v0_0.ivSequentialPlay.setImageResource(com.yunke.home.R$drawable.icon_sequential_play_choose);
            v0_0.ivSequentialPlayChoose.setVisibility(0);
        } else {
            if (p10 == 1) {
                v0_0.shufflePlayBase.setBackgroundResource(com.yunke.home.R$drawable.bg_line_1d7bff_25);
                v0_0.tvShufflePlay.setTextColor(this.getContext().getColor(com.yunke.home.R$color.color_1d7bff));
                v0_0.ivShufflePlay.setImageResource(com.yunke.home.R$drawable.icon_shuffle_play_choose);
                v0_0.ivShufflePlayChoose.setVisibility(0);
            } else {
                if (p10 == 2) {
                    v0_0.keywordPlayBase.setBackgroundResource(com.yunke.home.R$drawable.bg_line_1d7bff_25);
                    v0_0.tvKeywordPlay.setTextColor(this.getContext().getColor(com.yunke.home.R$color.color_1d7bff));
                    v0_0.ivKeywordPlay.setImageResource(com.yunke.home.R$drawable.icon_keyword_play_choose);
                    v0_0.ivKeywordPlayChoose.setVisibility(0);
                }
            }
        }
        String v0_2 = this.z;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        String v0_3 = v0_2.keywordPlayBase;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "keywordPlayBase");
        x.c.s(v0_3, this.x);
        String v0_4 = this.z;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        int v6_3;
        String v0_5 = v0_4.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "rv");
        if (p10 == 2) {
            v6_3 = 0;
        } else {
            v6_3 = 1;
        }
        x.c.s(v0_5, v6_3);
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v9_1 = this.z;
        if (v9_1 != null) {
            v1 = v9_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v9_2 = v1.rvKeyword;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "rvKeyword");
        if (p10 != 2) {
            v4_1 = 0;
        }
        x.c.s(v9_2, v4_1);
        return;
    }
}

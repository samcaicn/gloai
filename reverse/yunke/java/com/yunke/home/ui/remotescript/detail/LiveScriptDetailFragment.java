package com.yunke.home.ui.remotescript.detail;
public final class LiveScriptDetailFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$Companion Companion;
    public final kotlin.c a;
    public int b;
    public final kotlin.c c;

    static LiveScriptDetailFragment()
    {
        com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment.Companion = new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$Companion(0);
        return;
    }

    public LiveScriptDetailFragment()
    {
        this.a = kotlin.d.a(new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$roomId$2(this));
        kotlin.c v0_1 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$special$$inlined$viewModels$default$1(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel), new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$special$$inlined$viewModels$default$5(this, v0_1));
        return;
    }

    public static final synthetic void A(com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment p0)
    {
        p0.F();
        return;
    }

    public static final synthetic String B(com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment p0)
    {
        return p0.G();
    }

    public static final synthetic int C(com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel D(com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment p0)
    {
        return p0.H();
    }

    private final void F()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, "提示", "确定删除剧本？");
        v0_1.S(new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$a(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final String G()
    {
        return ((String) this.a.getValue());
    }

    private final void I()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$b(this));
        return;
    }

    private final void J()
    {
        this.H().f().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$c(new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$observeData$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.H().e();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$c v4_1 = new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$c;
        v4_1(new com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment$observeData$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic void z(com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment p0, com.yunke.home.model.response.LiveScriptResponse p1)
    {
        p0.E(p1);
        return;
    }

    public final void E(com.yunke.home.model.response.LiveScriptResponse p8)
    {
        com.bumptech.glide.RequestBuilder v0_0 = p8.getGoods();
        if (v0_0 == null) {
            ((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).tvGoodsName.setText("未绑定商品");
            com.bumptech.glide.RequestBuilder v0_3 = ((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).cardGoods;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "cardGoods");
            x.c.e(v0_3);
        } else {
            com.bumptech.glide.RequestBuilder v0_5;
            ((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).tvGoodsName.setText(v0_0.getName());
            com.google.android.material.imageview.ShapeableImageView v2_5 = ((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).tvGoodsDesc;
            String v3_7 = String.format("¥%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) v0_0.getPrice()) / 4636737291354636288))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "format(...)");
            v2_5.setText(v3_7);
            com.bumptech.glide.RequestBuilder v0_4 = v0_0.getMainPicPaths();
            if (v0_4 == null) {
                v0_5 = 0;
            } else {
                v0_5 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_4));
            }
            if ((v0_5 != null) && (v0_5.length() != 0)) {
                com.bumptech.glide.Glide.with(((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).ivGoodsPic).load(v0_5).into(((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).ivGoodsPic);
            }
            com.bumptech.glide.RequestBuilder v0_13 = ((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).cardGoods;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "cardGoods");
            x.c.r(v0_13);
        }
        android.widget.TextView v7_3 = ((com.yunke.home.databinding.FragmentLiveScriptDetailBinding) this.getVb()).tvScriptContent;
        String v8_1 = p8.getContent();
        if (v8_1 == null) {
            v8_1 = "";
        }
        v7_3.setText(v8_1);
        return;
    }

    public final com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel H()
    {
        return ((com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel) this.c.getValue());
    }

    public void onViewPrepared(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        this.I();
        this.J();
        com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel v2_2 = this.getArguments();
        String v3_1 = 0;
        if (v2_2 != null) {
            v3_1 = v2_2.getInt("script_id", 0);
        }
        this.b = v3_1;
        this.H().g(this.G(), this.b);
        return;
    }
}

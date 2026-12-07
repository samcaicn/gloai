package com.yunke.home.ui.ttsbank.remote;
public final class TTSDetailAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.p d;

    public TTSDetailAdapter(j4.l p3, j4.l p4, j4.p p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onDownloadClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onPlayButtonClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onSelectChange");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.G(p0, p1, p2);
        return;
    }

    public static synthetic void B(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.K(p0, p1, p2);
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p0, String p1, int p2)
    {
        p0.N(p1, p2);
        return;
    }

    public static final void E(j4.a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$toggleSelection");
        p0.invoke();
        return;
    }

    public static final void F(j4.a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$toggleSelection");
        p0.invoke();
        return;
    }

    public static final void G(com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void H(com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void I(com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void J(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        Integer v1_2 = p1.getBindingAdapterPosition();
        if (v1_2 >= null) {
            p2.d.invoke(Integer.valueOf(v1_2), Boolean.valueOf(p4));
        }
        return;
    }

    public static final void K(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_1 = p0.getBindingAdapterPosition();
        if (v0_1 >= null) {
            p1.b.invoke(Integer.valueOf(v0_1));
        }
        return;
    }

    public static final void L(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_1 = p0.getBindingAdapterPosition();
        if (v0_1 >= null) {
            p1.c.invoke(Integer.valueOf(v0_1));
        }
        return;
    }

    private final void N(String p3, int p4)
    {
        Boolean v3_3 = ((com.yunke.home.model.response.TTSLibrary) this.getItem(p4));
        if (v3_3 != null) {
            v3_3.setSelected((v3_3.isSelected() ^ 1));
            j4.p v0_2 = this.d;
            if (v0_2 != null) {
                v0_2.invoke(Integer.valueOf(p4), Boolean.valueOf(v3_3.isSelected()));
            }
            this.notifyItemChanged(p4);
        }
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p1, android.widget.CompoundButton p2, boolean p3)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.J(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.L(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.H(p0, p1, p2);
        return;
    }

    public static synthetic void x(j4.a p0, android.view.View p1)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.F(p0, p1);
        return;
    }

    public static synthetic void y(j4.a p0, android.view.View p1)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.E(p0, p1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.I(p0, p1, p2);
        return;
    }

    public void D(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.response.TTSLibrary p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        com.yunke.home.databinding.ItemTtsDetailBinding v0_3 = ((com.yunke.home.databinding.ItemTtsDetailBinding) p8.a());
        int v2 = 1;
        v0_3.tvName.setText(String.valueOf((p10 + 1)));
        v0_3.tvDuration.setText(a3.c.a.a(((int) (p9.getDuration() / ((long) 1000)))));
        androidx.appcompat.widget.AppCompatButton v10_3 = v0_3.cbSelect;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "cbSelect");
        x.c.r(v10_3);
        v0_3.cbSelect.setChecked(p9.isSelected());
        androidx.appcompat.widget.AppCompatButton v10_6 = new com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter$bindItem$1$toggleSelection$1(this, p9, p8);
        v0_3.cbSelect.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.f(v10_6));
        v0_3.layoutPayload.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.g(v10_6));
        androidx.appcompat.widget.AppCompatButton v10_10 = com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter$a.a[p9.getMaterialItem().getState().ordinal()];
        if (v10_10 == 1) {
            androidx.appcompat.widget.AppCompatButton v10_11 = v0_3.downloadProgress;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "downloadProgress");
            x.c.e(v10_11);
            androidx.appcompat.widget.AppCompatButton v10_12 = v0_3.ivDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_12, "ivDownload");
            x.c.r(v10_12);
        } else {
            if (v10_10 == 2) {
                androidx.appcompat.widget.AppCompatButton v10_13 = v0_3.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_13, "downloadProgress");
                x.c.e(v10_13);
                androidx.appcompat.widget.AppCompatButton v10_14 = v0_3.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_14, "ivDownload");
                x.c.e(v10_14);
            } else {
                androidx.appcompat.widget.AppCompatButton v10_15 = v0_3.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_15, "downloadProgress");
                x.c.r(v10_15);
                v0_3.downloadProgress.setProgress(p9.getDownloadProgress());
                androidx.appcompat.widget.AppCompatButton v10_17 = v0_3.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_17, "ivDownload");
                x.c.e(v10_17);
            }
        }
        v0_3.ivAudioCover.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.h(this, p8));
        v0_3.ivAudioPlay.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.i(this, p8));
        v0_3.btnDownload.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.j(this, p8));
        androidx.appcompat.widget.AppCompatButton v7_1 = v0_3.btnDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "btnDownload");
        if (p9.getMaterialItem().getState() != com.yunke.home.view.MaterialState.INIT) {
            v2 = 0;
        }
        x.c.s(v7_1, v2);
        return;
    }

    public com.yunke.home.databinding.ItemTtsDetailBinding M(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemTtsDetailBinding v0_3 = com.yunke.home.databinding.ItemTtsDetailBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.D(p1, ((com.yunke.home.model.response.TTSLibrary) p2), p3);
        return;
    }

    public void s(com.android.lib.base.adapter.recycler.BindingViewHolder p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        androidx.appcompat.widget.AppCompatImageView v0_3 = ((com.yunke.home.databinding.ItemTtsDetailBinding) p4.a());
        v0_3.cbSelect.setOnCheckedChangeListener(new com.yunke.home.ui.ttsbank.remote.c(p4, this));
        v0_3.ivDownload.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.d(p4, this));
        v0_3.ivAudioPlay.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.e(p4, this));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.M(p1, p2);
    }
}

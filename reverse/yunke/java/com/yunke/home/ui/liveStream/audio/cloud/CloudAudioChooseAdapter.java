package com.yunke.home.ui.liveStream.audio.cloud;
public final class CloudAudioChooseAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;
    public final j4.l e;
    public final j4.l f;
    public final j4.l g;
    public final j4.p h;
    public final j4.p i;

    public CloudAudioChooseAdapter()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public CloudAudioChooseAdapter(j4.l p3, j4.l p4, j4.l p5, j4.l p6, j4.l p7, j4.l p8, j4.p p9, j4.p p10)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        super.f = p7;
        super.g = p8;
        super.h = p9;
        super.i = p10;
        return;
    }

    public synthetic CloudAudioChooseAdapter(j4.l p2, j4.l p3, j4.l p4, j4.l p5, j4.l p6, j4.l p7, j4.p p8, j4.p p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 2) != 0) {
            p3 = 0;
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static final synthetic void A(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p0, String p1, int p2)
    {
        p0.K(p1, p2);
        return;
    }

    public static final void C(com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        if ((!p1.getHasChild()) && (p1.getCount() <= 0)) {
            Integer v2_1 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v2_1, "该分组为空");
            return;
        } else {
            com.android.lib.base.utils.l v1_3 = p2.d;
            if (v1_3 != null) {
                v1_3.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
            }
            return;
        }
    }

    public static final void D(j4.a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$toggleSelection");
        p0.invoke();
        return;
    }

    public static final void E(j4.a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$toggleSelection");
        p0.invoke();
        return;
    }

    public static final void F(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void G(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void H(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(j4.a p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter.D(p0, p1);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter.G(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter.F(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter.H(p0, p1, p2);
        return;
    }

    public static synthetic void y(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter.C(p0, p1, p2, p3);
        return;
    }

    public static synthetic void z(j4.a p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter.E(p0, p1);
        return;
    }

    public void B(com.android.lib.base.adapter.recycler.BindingViewHolder p9, com.yunke.home.model.vo.TreeGroupVO p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        if ((!p10.isGroup()) && (p10.getPayload() != null)) {
            com.yunke.home.databinding.ItemAudioCloudChooseBinding v0_12 = ((com.yunke.home.databinding.ItemAudioCloudChooseBinding) p9.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "layoutGroup");
            x.c.e(v0_12);
            com.yunke.home.databinding.ItemAudioCloudChooseBinding v0_17 = ((com.yunke.home.databinding.ItemAudioCloudChooseBinding) p9.a()).layoutPayload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "layoutPayload");
            x.c.r(v0_17);
            com.yunke.home.databinding.ItemAudioCloudChooseBinding v0_19 = ((com.yunke.home.databinding.ItemAudioCloudChooseBinding) p9.a());
            v0_19.tvName.setText(p10.getName());
            int v2_7 = ((com.yunke.home.model.response.AudioLibrary) p10.getPayload());
            v0_19.ivAudioCover.setImageResource(com.yunke.home.R$drawable.icon_voice_icon);
            v0_19.tvDuration.setText(this.I(((int) (v2_7.getDuration() / ((long) 1000)))));
            com.yunke.home.ui.liveStream.audio.cloud.k v3_14 = v0_19.cbSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "cbSelect");
            x.c.r(v3_14);
            v0_19.cbSelect.setChecked(p10.isSelected());
            com.yunke.home.ui.liveStream.audio.cloud.k v3_17 = new com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter$bindItem$2$toggleSelection$1(this, v2_7, p9);
            v0_19.cbSelect.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.g(v3_17));
            v0_19.layoutPayload.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.h(v3_17));
            v0_19.layoutPayload.setOnLongClickListener(0);
            androidx.appcompat.widget.AppCompatButton v1_8 = com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter$a.a[p10.getMaterialItem().getState().ordinal()];
            int v2_0 = 1;
            if (v1_8 == 1) {
                androidx.appcompat.widget.AppCompatButton v1_9 = v0_19.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "downloadProgress");
                x.c.e(v1_9);
                androidx.appcompat.widget.AppCompatButton v1_10 = v0_19.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "ivDownload");
                x.c.r(v1_10);
            } else {
                if (v1_8 == 2) {
                    androidx.appcompat.widget.AppCompatButton v1_11 = v0_19.downloadProgress;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "downloadProgress");
                    x.c.e(v1_11);
                    androidx.appcompat.widget.AppCompatButton v1_12 = v0_19.ivDownload;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "ivDownload");
                    x.c.e(v1_12);
                } else {
                    androidx.appcompat.widget.AppCompatButton v1_13 = v0_19.downloadProgress;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "downloadProgress");
                    x.c.r(v1_13);
                    v0_19.downloadProgress.setProgress(p10.getDownloadProgress());
                    androidx.appcompat.widget.AppCompatButton v1_0 = v0_19.ivDownload;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "ivDownload");
                    x.c.e(v1_0);
                }
            }
            v0_19.ivAudioCover.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.i(this, p9));
            v0_19.ivAudioPlay.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.j(this, p9));
            v0_19.btnDownload.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.k(this, p9));
            androidx.appcompat.widget.AppCompatButton v8_1 = v0_19.btnDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "btnDownload");
            if (p10.getMaterialItem().getState() != com.yunke.home.view.MaterialState.INIT) {
                v2_0 = 0;
            }
            x.c.s(v8_1, v2_0);
            return;
        } else {
            com.yunke.home.databinding.ItemAudioCloudChooseBinding v0_4 = ((com.yunke.home.databinding.ItemAudioCloudChooseBinding) p9.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "layoutGroup");
            x.c.r(v0_4);
            com.yunke.home.databinding.ItemAudioCloudChooseBinding v0_7 = ((com.yunke.home.databinding.ItemAudioCloudChooseBinding) p9.a()).layoutPayload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "layoutPayload");
            x.c.e(v0_7);
            com.yunke.home.databinding.ItemAudioCloudChooseBinding v0_10 = ((com.yunke.home.databinding.ItemAudioCloudChooseBinding) p9.a());
            v0_10.tvGroupName.setText(p10.getName());
            int v2_2 = v0_10.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "ivMore");
            x.c.r(v2_2);
            int v2_3 = v0_10.cbGroupSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "cbGroupSelect");
            x.c.e(v2_3);
            v0_10.layoutGroup.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.f(p10, this, p9));
            v0_10.layoutGroup.setOnLongClickListener(0);
            androidx.appcompat.widget.AppCompatButton v8_3 = v0_10.tvGroupDesc;
            com.yunke.home.view.MaterialState v9_4 = p10.getCount();
            com.yunke.home.view.MaterialState v10_3 = new StringBuilder();
            v10_3.append("共");
            v10_3.append(v9_4);
            v10_3.append("项");
            v8_3.setText(v10_3.toString());
            return;
        }
    }

    public final String I(int p4)
    {
        String v3_0 = (p4 / 3600);
        String v4_1 = (p4 % 3600);
        Integer v0_1 = (v4_1 / 60);
        String v4_6 = (v4_1 % 60);
        if (v3_0 > null) {
            String v3_3 = String.format(java.util.Locale.ROOT, "%02d小时%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_0), Integer.valueOf(v0_1), Integer.valueOf(v4_6)}), 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "format(...)");
            return v3_3;
        } else {
            String v3_5 = String.format(java.util.Locale.ROOT, "%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_1), Integer.valueOf(v4_6)}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "format(...)");
            return v3_5;
        }
    }

    public com.yunke.home.databinding.ItemAudioCloudChooseBinding J(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemAudioCloudChooseBinding v0_1 = com.yunke.home.databinding.ItemAudioCloudChooseBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final void K(String p3, int p4)
    {
        Boolean v3_3 = ((com.yunke.home.model.vo.TreeGroupVO) this.getItem(p4));
        if (v3_3 != null) {
            v3_3.setSelected((v3_3.isSelected() ^ 1));
            j4.p v0_2 = this.h;
            if (v0_2 != null) {
                v0_2.invoke(Integer.valueOf(p4), Boolean.valueOf(v3_3.isSelected()));
            }
            this.notifyItemChanged(p4);
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.B(p1, ((com.yunke.home.model.vo.TreeGroupVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.J(p1, p2);
    }
}

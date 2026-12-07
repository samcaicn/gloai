package com.yunke.home.ui.voicebank.add.remote;
public final class RemoteAudioAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;

    public RemoteAudioAdapter()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public RemoteAudioAdapter(j4.l p3, j4.l p4, j4.l p5)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        return;
    }

    public synthetic RemoteAudioAdapter(j4.l p2, j4.l p3, j4.l p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static final void A(com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter.A(p0, p1, p2);
        return;
    }

    public static final void y(com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void z(com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.d;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public com.yunke.home.databinding.ItemAudioRemoteBinding B(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemAudioRemoteBinding v0_1 = com.yunke.home.databinding.ItemAudioRemoteBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.x(p1, ((com.yunke.home.model.vo.ChooseAudioLibraryVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.B(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.vo.ChooseAudioLibraryVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        com.yunke.home.databinding.ItemAudioRemoteBinding v0_3 = ((com.yunke.home.databinding.ItemAudioRemoteBinding) p7.a());
        v0_3.tvName.setText(p8.getVideo().getName());
        v0_3.tvDuration.setText(a3.k.a((p8.getVideo().getDuration() / ((long) 1000))));
        v0_3.downloadProgress.setProgress(p8.getDownloadProgress());
        v0_3.getRoot().setOnClickListener(new com.yunke.home.ui.voicebank.add.remote.a(this, p7));
        v0_3.ivVideoCover.setOnClickListener(new com.yunke.home.ui.voicebank.add.remote.b(this, p7));
        v0_3.btnDownload.setOnClickListener(new com.yunke.home.ui.voicebank.add.remote.c(this, p7));
        androidx.appcompat.widget.AppCompatButton v6_4 = com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter$a.a[p8.getMaterialItem().getState().ordinal()];
        int v2_12 = 1;
        if (v6_4 == 1) {
            androidx.appcompat.widget.AppCompatButton v6_5 = v0_3.downloadProgress;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "downloadProgress");
            x.c.e(v6_5);
            androidx.appcompat.widget.AppCompatButton v6_6 = v0_3.ivDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "ivDownload");
            x.c.r(v6_6);
        } else {
            if (v6_4 == 2) {
                androidx.appcompat.widget.AppCompatButton v6_7 = v0_3.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "downloadProgress");
                x.c.e(v6_7);
                androidx.appcompat.widget.AppCompatButton v6_8 = v0_3.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_8, "ivDownload");
                x.c.e(v6_8);
            } else {
                androidx.appcompat.widget.AppCompatButton v6_9 = v0_3.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "downloadProgress");
                x.c.r(v6_9);
                v0_3.downloadProgress.setProgress(p8.getDownloadProgress());
                androidx.appcompat.widget.AppCompatButton v6_11 = v0_3.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_11, "ivDownload");
                x.c.e(v6_11);
            }
        }
        androidx.appcompat.widget.AppCompatButton v6_12 = v0_3.btnDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_12, "btnDownload");
        if (p8.getMaterialItem().getState() != com.yunke.home.view.MaterialState.INIT) {
            v2_12 = 0;
        }
        x.c.s(v6_12, v2_12);
        return;
    }
}

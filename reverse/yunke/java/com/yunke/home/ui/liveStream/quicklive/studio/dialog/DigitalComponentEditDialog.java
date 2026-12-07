package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class DigitalComponentEditDialog extends com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog {
    public final j4.l A;
    public final j4.a B;
    public final j4.a C;
    public com.yunke.home.databinding.DialogEditComponentDigitalBinding D;
    public boolean E;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter F;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter G;
    public androidx.recyclerview.widget.ItemTouchHelper H;
    public androidx.recyclerview.widget.ItemTouchHelper I;
    public final com.yunke.api.studio.model.DigitalPersonComponent y;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine z;

    public DigitalComponentEditDialog(android.content.Context p2, com.yunke.api.studio.model.DigitalPersonComponent p3, com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p4, j4.l p5, j4.a p6, j4.a p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoComponent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videoComponentEngine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onFullScreenToggle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onAddVideo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "onComponentUpdated");
        super(p2, p4);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        super.B = p6;
        super.C = p7;
        super.F = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter(0);
        super.G = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter(1);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.j0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.m0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.q0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.n0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.l0(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.i0(p0, p1);
        return;
    }

    public static synthetic void T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.k0(p0, p1);
        return;
    }

    public static synthetic void U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.o0(p0);
        return;
    }

    public static synthetic void V(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.p0(p0, p1);
        return;
    }

    public static final synthetic java.util.List W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        return p0.d0();
    }

    public static final synthetic com.yunke.home.databinding.DialogEditComponentDigitalBinding X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        return p0.D;
    }

    public static final synthetic j4.a Y(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        return p0.C;
    }

    public static final synthetic androidx.recyclerview.widget.ItemTouchHelper Z(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        return p0.I;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter a0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        return p0.G;
    }

    public static final synthetic com.yunke.api.studio.model.DigitalPersonComponent b0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        return p0.y;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine c0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0)
    {
        return p0.z;
    }

    private final void g0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_0 = this.D;
        com.yunke.api.live.model.VideoInfo v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_6 = v0_0.rvPlayList;
        v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_6.getContext()));
        v0_6.setAdapter(this.F);
        String v3_4 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistItemTouchHelperCallback(this.F));
        this.H = v3_4;
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_3 = this.D;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_4.attachToRecyclerView(v1_0.rvPlayList);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_5 = this.F;
        String v2_2 = this.y.getId();
        String v3_6 = this.y.getRoomName();
        if (v3_6 == null) {
            v3_6 = "-";
        }
        v0_5.b(kotlin.collections.n.e(new com.yunke.api.live.model.VideoInfo(v2_2, v3_6, 0, this.y.getUrl(), 86400000, 0, 0, 100, 0)));
        return;
    }

    private final void h0()
    {
        android.widget.TextView v0_0 = this.D;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.z v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvGreenMatting.setSelected(this.y.isGreenMattingEnabled());
        if (!this.s0()) {
            android.widget.TextView v0_11 = this.D;
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_11 = 0;
            }
            v0_11.tvPauseVideoGreenMatting.setSelected(this.y.isPauseVideoGreenMattingEnabled());
        }
        android.widget.TextView v0_13 = this.D;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvTitle.setText(this.y.getName());
        android.widget.TextView v0_15 = this.D;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.s(this));
        android.widget.TextView v0_17 = this.D;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.tvGreenMatting.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.t(this));
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y v3_14 = this.D;
        if (v3_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_14 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y v3_15 = v3_14.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a.c(v3_15, this.y, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initViews$3(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initViews$4(this));
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y v3_16 = this.D;
        if (v3_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_16 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y v3_17 = v3_16.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0.a.b(v3_17, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initViews$5(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initViews$6(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initViews$7(this));
        if (!this.s0()) {
            android.widget.TextView v0_23 = this.D;
            if (v0_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_23 = 0;
            }
            v0_23.tvPauseVideoGreenMatting.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.u(this));
        }
        android.widget.TextView v0_25 = this.D;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.tvRotationLeft.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.v(this));
        android.widget.TextView v0_1 = this.D;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvFullScreen.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.w(this));
        android.widget.TextView v0_3 = this.D;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvDelete.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.x(this));
        android.widget.TextView v0_5 = this.D;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvAddVideo.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.y(this));
        if (!this.s0()) {
            android.widget.TextView v0_9 = this.D;
            if (v0_9 != null) {
                v1_0 = v0_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.tvAddPauseVideo.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.z(this));
        }
        this.r0();
        return;
    }

    public static final void i0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void j0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_3 = (p3.y.isGreenMattingEnabled() ^ 1);
        p3.z.k0(v4_3);
        p3.y.setGreenMattingEnabled(v4_3);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper v0_0 = p3.D;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvGreenMatting.setSelected(v4_3);
        androidx.constraintlayout.widget.ConstraintLayout v3_1 = p3.D;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = v1_0.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a.i(v3_2, v4_3);
        return;
    }

    public static final void k0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_3 = (p1.y.isPauseVideoGreenMattingEnabled() ^ 1);
        p1.z.m0(v2_3);
        p1.y.setPauseVideoGreenMattingEnabled(v2_3);
        android.widget.TextView v1_1 = p1.D;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.tvPauseVideoGreenMatting.setSelected(v2_3);
        return;
    }

    public static final void l0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.z.j0();
        p0.C.invoke();
        return;
    }

    public static final void m0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.u0();
        return;
    }

    public static final void n0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        y1.a$a v0_1 = new y1.a$a(p8.getContext());
        String v9_4 = p8.y.getName();
        String v1_0 = new StringBuilder();
        v1_0.append("确定要删除 \"");
        v1_0.append(v9_4);
        v1_0.append("\" 吗？");
        v0_1.b("删除图层", v1_0.toString(), "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.a0(p8), 0, 0).J();
        return;
    }

    public static final void o0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z.Q();
        return;
    }

    public static final void p0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.z.q0();
        p0.p();
        return;
    }

    public static final void q0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.B.invoke();
        p0.p();
        return;
    }

    private final void r0()
    {
        android.widget.SeekBar v0_3 = this.y.getVolume();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$a v1_4 = this.D;
        com.yunke.home.databinding.DialogEditComponentDigitalBinding v2 = 0;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        v1_4.seekBarVolume.setProgress(v0_3);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$a v1_0 = this.D;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v1_0.tvVolumeValue.setText(String.valueOf(v0_3));
        android.widget.SeekBar v0_2 = this.D;
        if (v0_2 != null) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.seekBarVolume.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$a(this));
        return;
    }

    private final void u0()
    {
        this.E = (this.E ^ 1);
        timber.log.Timber$a v0_4 = this.D;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        Object[] v1_0;
        if (!this.E) {
            v1_0 = "全屏";
        } else {
            v1_0 = "取消全屏";
        }
        v0_4.tvFullScreen.setText(v1_0);
        this.A.invoke(Boolean.valueOf(this.E));
        String v3_1 = this.E;
        Object[] v1_4 = new StringBuilder();
        v1_4.append("视频组件全屏状态切换: isFullScreen=");
        v1_4.append(v3_1);
        Object[] v1_6 = new Object[0];
        timber.log.Timber.a.a(v1_4.toString(), v1_6);
        return;
    }

    public void D()
    {
        super.D();
        boolean v0_2 = com.yunke.home.databinding.DialogEditComponentDigitalBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "bind(...)");
        this.D = v0_2;
        this.h0();
        this.g0();
        if (!this.s0()) {
            this.f0();
            return;
        } else {
            this.e0();
            return;
        }
    }

    public final java.util.List d0()
    {
        java.util.ArrayList v0_1 = this.y.getPauseVideoList();
        if (!kotlin.jvm.internal.TypeIntrinsics.isMutableList(v0_1)) {
            v0_1 = 0;
        }
        if (v0_1 == null) {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            this.y.setPauseVideoList(v0_3);
            return v0_3;
        } else {
            return v0_1;
        }
    }

    public final void e0()
    {
        android.widget.TextView v0_0 = this.D;
        com.yunke.home.databinding.DialogEditComponentDigitalBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvPauseVideoListTitle.setVisibility(8);
        android.widget.TextView v0_1 = this.D;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvAddPauseVideo.setVisibility(8);
        android.widget.TextView v0_3 = this.D;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvPauseVideoGreenMatting.setVisibility(8);
        androidx.recyclerview.widget.RecyclerView v4_1 = this.D;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.rvPauseVideoList.setVisibility(8);
        return;
    }

    public final void f0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_0 = this.D;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initPauseVideoList$4 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_9 = v0_0.rvPauseVideoList;
        v0_9.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_9.getContext()));
        v0_9.setAdapter(this.G);
        androidx.recyclerview.widget.ItemTouchHelper v3_4 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistItemTouchHelperCallback(this.G));
        this.I = v3_4;
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_3 = this.D;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_4.attachToRecyclerView(v1_0.rvPauseVideoList);
        this.G.b(kotlin.collections.CollectionsKt___CollectionsKt.F0(this.d0()));
        this.G.I(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initPauseVideoList$2(this));
        this.G.H(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initPauseVideoList$3(this));
        this.G.G(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog$initPauseVideoList$4(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_component_digital;
    }

    public final boolean s0()
    {
        return com.yunke.api.home.a.a.a();
    }

    public final void t0()
    {
        this.G.b(kotlin.collections.CollectionsKt___CollectionsKt.F0(this.d0()));
        return;
    }

    public final void v0(int p1)
    {
        this.F.E(p1);
        return;
    }
}

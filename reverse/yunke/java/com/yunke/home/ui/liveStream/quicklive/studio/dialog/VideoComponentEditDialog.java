package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class VideoComponentEditDialog extends com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog {
    public final j4.l A;
    public final j4.a B;
    public final j4.a C;
    public com.yunke.home.databinding.DialogEditComponentVideoBinding D;
    public boolean E;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter F;
    public androidx.recyclerview.widget.ItemTouchHelper G;
    public final com.yunke.api.studio.model.VideoComponent y;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine z;

    public VideoComponentEditDialog(android.content.Context p2, com.yunke.api.studio.model.VideoComponent p3, com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p4, j4.l p5, j4.a p6, j4.a p7)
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
        super.F = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter(0, 1, 0);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.l0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, int p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.u0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.p0(p0);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.k0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.n0(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.i0(p0, p1);
        return;
    }

    public static synthetic void T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.j0(p0, p1);
        return;
    }

    public static synthetic void U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.o0(p0, p1);
        return;
    }

    public static synthetic void V(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.h0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.q0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.m0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.databinding.DialogEditComponentVideoBinding Y(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0)
    {
        return p0.D;
    }

    public static final synthetic androidx.recyclerview.widget.ItemTouchHelper Z(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0)
    {
        return p0.G;
    }

    public static final synthetic j4.a a0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0)
    {
        return p0.C;
    }

    public static final synthetic com.yunke.api.studio.model.VideoComponent b0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0)
    {
        return p0.y;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine c0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0)
    {
        return p0.z;
    }

    public static final synthetic void d0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, com.yunke.api.live.model.VideoInfo p1, int p2)
    {
        p0.t0(p1, p2);
        return;
    }

    private final void f0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_0 = this.D;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initPlaylist$5 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_10 = v0_0.rvPlayList;
        v0_10.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_10.getContext()));
        v0_10.setAdapter(this.F);
        androidx.recyclerview.widget.ItemTouchHelper v3_4 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistItemTouchHelperCallback(this.F));
        this.G = v3_4;
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter v0_3 = this.D;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_4.attachToRecyclerView(v1_0.rvPlayList);
        this.F.F(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initPlaylist$2(this));
        this.F.G(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initPlaylist$3(this));
        this.F.I(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initPlaylist$4(this));
        this.F.H(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initPlaylist$5(this));
        this.F.b(this.y.getVideoList());
        return;
    }

    private final void g0()
    {
        this.x0(this.y.isLandscapeOrientation());
        android.widget.TextView v0_21 = this.D;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.p1 v1_0 = 0;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.tvGreenMatting.setSelected(this.y.isGreenMattingEnabled());
        android.widget.TextView v0_12 = this.D;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.rbPlayRandom.setChecked(this.y.getShuffleModeEnabled());
        android.widget.TextView v0_17 = this.D;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.rbPlaySequence.setChecked((this.y.getShuffleModeEnabled() ^ 1));
        android.widget.TextView v0_19 = this.D;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.rbPlayRandom.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.h1(this));
        android.widget.TextView v0_22 = this.D;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.rbPlaySequence.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.i1(this));
        android.widget.TextView v0_24 = this.D;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.tvTitle.setText(this.y.getName());
        android.widget.TextView v0_26 = this.D;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.j1(this));
        android.widget.TextView v0_28 = this.D;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.tvOrientation.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.k1(this));
        android.widget.TextView v0_30 = this.D;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.tvGreenMatting.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.l1(this));
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.o1 v3_29 = this.D;
        if (v3_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_29 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.o1 v3_30 = v3_29.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_30, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a.c(v3_30, this.y, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initViews$6(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initViews$7(this));
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.o1 v3_0 = this.D;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.o1 v3_1 = v3_0.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0.a.b(v3_1, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initViews$8(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initViews$9(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$initViews$10(this));
        android.widget.TextView v0_2 = this.D;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvRotationLeft.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.m1(this));
        this.E = this.y.isFullScreen();
        android.widget.TextView v0_6 = this.D;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.o1 v3_7;
        if (!this.E) {
            v3_7 = "全屏";
        } else {
            v3_7 = "取消全屏";
        }
        v0_6.tvFullScreen.setText(v3_7);
        android.widget.TextView v0_8 = this.D;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.tvFullScreen.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.n1(this));
        android.widget.TextView v0_10 = this.D;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tvDelete.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.o1(this));
        android.widget.TextView v0_13 = this.D;
        if (v0_13 != null) {
            v1_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvAddVideo.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.p1(this));
        this.r0();
        return;
    }

    public static final void h0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z.s0(1);
        android.widget.RadioButton v1_2 = p1.D;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.rbPlaySequence.setChecked(0);
        return;
    }

    public static final void i0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z.s0(0);
        android.widget.RadioButton v1_2 = p1.D;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.rbPlayRandom.setChecked(0);
        return;
    }

    public static final void j0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void k0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.x0(p1.z.x0());
        p1.E = p1.y.isFullScreen();
        android.widget.TextView v2_1 = p1.D;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        String v0_1;
        if (!p1.E) {
            v0_1 = "全屏";
        } else {
            v0_1 = "取消全屏";
        }
        v2_1.tvFullScreen.setText(v0_1);
        p1.C.invoke();
        return;
    }

    public static final void l0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_3 = (p3.y.isGreenMattingEnabled() ^ 1);
        p3.z.q0(v4_3);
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

    public static final void m0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.z.n0();
        p0.C.invoke();
        return;
    }

    public static final void n0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.v0();
        return;
    }

    public static final void o0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        y1.a$a v0_1 = new y1.a$a(p8.getContext());
        String v9_4 = p8.y.getName();
        String v1_0 = new StringBuilder();
        v1_0.append("确定要删除 \"");
        v1_0.append(v9_4);
        v1_0.append("\" 吗？");
        v0_1.b("删除图层", v1_0.toString(), "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.g1(p8), 0, 0).J();
        return;
    }

    public static final void p0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z.U();
        return;
    }

    public static final void q0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.B.invoke();
        return;
    }

    private final void r0()
    {
        android.widget.SeekBar v0_3 = this.y.getVolume();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$a v1_2 = this.D;
        com.yunke.home.databinding.DialogEditComponentVideoBinding v2 = 0;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        android.widget.SeekBar v0_2 = ((int) (v0_3 * ((float) 100)));
        v1_2.seekBarVolume.setProgress(v0_2);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$a v1_0 = this.D;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$a v1_1 = v1_0.tvVolumeValue;
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append(v0_2);
        v4_3.append("%");
        v1_1.setText(v4_3.toString());
        android.widget.SeekBar v0_6 = this.D;
        if (v0_6 != null) {
            v2 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.seekBarVolume.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog$a(this));
        return;
    }

    public static final void u0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.z.X();
        p4.F.D(p5);
        p4.z.j0(p5);
        if (p5 != v0_2) {
            if (p5 < v0_2) {
                p4.F.E((v0_2 - 1));
            }
        } else {
            p4.e0(p5, p4.y.getVideoList().size());
        }
        p4.C.invoke();
        String v4_3 = p4.y.getVideoList().size();
        int v2_2 = new StringBuilder();
        v2_2.append("Video deleted: position=");
        v2_2.append(p5);
        v2_2.append(", currentPlayingIndex=");
        v2_2.append(v0_2);
        v2_2.append(", remaining=");
        v2_2.append(v4_3);
        Object[] v5_4 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v5_4);
        return;
    }

    private final void v0()
    {
        timber.log.Timber$a v0_1 = (this.E ^ 1);
        this.E = v0_1;
        this.A.invoke(Boolean.valueOf(v0_1));
        this.E = this.y.isFullScreen();
        timber.log.Timber$a v0_2 = this.D;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        Object[] v1_1;
        if (!this.E) {
            v1_1 = "全屏";
        } else {
            v1_1 = "取消全屏";
        }
        v0_2.tvFullScreen.setText(v1_1);
        this.x0(this.y.isLandscapeOrientation());
        this.C.invoke();
        Object[] v1_2 = this.E;
        String v4_2 = this.y.isLandscapeOrientation();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("视频组件全屏状态切换: isFullScreen=");
        v2_1.append(v1_2);
        v2_1.append(", isLandscape=");
        v2_1.append(v4_2);
        Object[] v1_6 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v1_6);
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogEditComponentVideoBinding v0_1 = com.yunke.home.databinding.DialogEditComponentVideoBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.D = v0_1;
        this.g0();
        this.f0();
        return;
    }

    public final void e0(int p3, int p4)
    {
        if (p4 != null) {
            if (p3 >= p4) {
                p3 = 0;
            }
            this.z.o0(p3);
            Object[] v4_4 = new StringBuilder();
            v4_4.append("Switched to next video: index=");
            v4_4.append(p3);
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.a(v4_4.toString(), v4_1);
            return;
        } else {
            Object[] v4_2 = new Object[0];
            timber.log.Timber.a.r("No videos remaining after deletion", v4_2);
            return;
        }
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_component_video;
    }

    public final void s0()
    {
        this.F.b(this.y.getVideoList());
        return;
    }

    public final void t0(com.yunke.api.live.model.VideoInfo p9, int p10)
    {
        if (this.y.getVideoList().size() > 1) {
            y1.a$a v0_1 = new y1.a$a(this.getContext());
            String v9_1 = p9.getName();
            String v1_1 = new StringBuilder();
            v1_1.append("确定要删除 \"");
            v1_1.append(v9_1);
            v1_1.append("\" 吗？");
            v0_1.b("删除视频", v1_1.toString(), "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.f1(this, p10), 0, 0).J();
            return;
        } else {
            com.lxj.xpopup.impl.ConfirmPopupView v8_2 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v8_2, "至少需要保留一个视频");
            return;
        }
    }

    public final void w0(int p1)
    {
        this.F.E(p1);
        return;
    }

    public final void x0(boolean p4)
    {
        android.widget.TextView v0_0 = this.D;
        com.yunke.home.databinding.DialogEditComponentVideoBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvOrientation.setSelected(p4);
        android.widget.TextView v3_2 = this.D;
        if (v3_2 != null) {
            v1 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v4_1;
        if (p4 == null) {
            v4_1 = "横屏";
        } else {
            v4_1 = "竖屏";
        }
        v1.tvOrientation.setText(v4_1);
        return;
    }
}

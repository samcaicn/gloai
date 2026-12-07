package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class ImageComponentEditDialog extends com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog {
    public final j4.a A;
    public final j4.a B;
    public com.yunke.home.databinding.DialogEditComponentImageBinding C;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter D;
    public androidx.recyclerview.widget.ItemTouchHelper E;
    public final com.yunke.api.studio.model.ImageComponent y;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine z;

    public ImageComponentEditDialog(android.content.Context p2, com.yunke.api.studio.model.ImageComponent p3, com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p4, j4.a p5, j4.a p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imageComponent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageComponentEngine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onAddImage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onComponentUpdated");
        super(p2, p4);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        super.B = p6;
        super.D = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter((p3.isGif() ^ 1));
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.k0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.h0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.l0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.g0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.i0(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.m0(p0);
        return;
    }

    public static synthetic void T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.j0(p0, p1, p2);
        return;
    }

    public static synthetic void U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.f0(p0, p1);
        return;
    }

    public static synthetic void V(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, int p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.p0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.databinding.DialogEditComponentImageBinding W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0)
    {
        return p0.C;
    }

    public static final synthetic com.yunke.api.studio.model.ImageComponent X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0)
    {
        return p0.y;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine Y(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0)
    {
        return p0.z;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter Z(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0)
    {
        return p0.D;
    }

    public static final synthetic androidx.recyclerview.widget.ItemTouchHelper a0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0)
    {
        return p0.E;
    }

    public static final synthetic j4.a b0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0)
    {
        return p0.B;
    }

    public static final synthetic void c0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, String p1, int p2)
    {
        p0.o0(p1, p2);
        return;
    }

    private final void e0()
    {
        android.widget.TextView v0_0 = this.C;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.r0 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText(this.y.getName());
        android.widget.TextView v0_4 = this.C;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.l0(this));
        android.widget.TextView v0_20 = this.C;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.tvRotationLeft.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.m0(this));
        android.widget.TextView v0_25 = this.C;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.tvGreenMatting.setSelected(this.y.isGreenMattingEnabled());
        android.widget.TextView v0_27 = this.C;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.tvGreenMatting.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.n0(this));
        android.widget.TextView v0_29 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_40 = this.C;
        if (v3_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_40 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_41 = v3_40.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_41, "getRoot(...)");
        v0_29.c(v3_41, this.y, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$initViews$4(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$initViews$5(this));
        this.q0();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_42 = this.C;
        if (v3_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_42 = 0;
        }
        v3_42.tvFullScreen.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.o0(this));
        if (!this.y.isGif()) {
            android.widget.TextView v0_31 = this.C;
            if (v0_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_31 = 0;
            }
            android.widget.TextView v0_32 = v0_31.tvSwitchIntervalTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_32, "tvSwitchIntervalTitle");
            x.c.r(v0_32);
            android.widget.TextView v0_33 = this.C;
            if (v0_33 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_33 = 0;
            }
            android.widget.TextView v0_34 = v0_33.tvImageListTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_34, "tvImageListTitle");
            x.c.r(v0_34);
            android.widget.TextView v0_35 = this.C;
            if (v0_35 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_35 = 0;
            }
            android.widget.TextView v0_36 = v0_35.tvAddImage;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_36, "tvAddImage");
            x.c.r(v0_36);
            android.widget.TextView v0_1 = this.C;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            android.widget.TextView v0_2 = v0_1.layoutSwitchInterval;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "layoutSwitchInterval");
            x.c.r(v0_2);
            android.widget.TextView v0_3 = this.C;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            android.widget.TextView v0_5 = v0_3.layoutAutoSwitch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "layoutAutoSwitch");
            x.c.r(v0_5);
            android.widget.TextView v0_6 = this.C;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            android.widget.TextView v0_7 = v0_6.tvGreenMatting;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "tvGreenMatting");
            x.c.r(v0_7);
            android.widget.TextView v0_9 = ((int) (this.y.getSwitchInterval() / 1000));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_2 = this.C;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_2 = 0;
            }
            v3_2.seekBarSwitchInterval.setMax(10);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_4 = this.C;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_4 = 0;
            }
            v3_4.seekBarSwitchInterval.setMin(1);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_6 = this.C;
            if (v3_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_6 = 0;
            }
            v3_6.seekBarSwitchInterval.setProgress(kotlin.ranges.a.l(v0_9, 1, 10));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_8 = this.C;
            if (v3_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_8 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_9 = v3_8.tvSwitchIntervalValue;
            StringBuilder v4_3 = new StringBuilder();
            v4_3.append(v0_9);
            v4_3.append("s");
            v3_9.setText(v4_3.toString());
            android.widget.TextView v0_13 = this.C;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.seekBarSwitchInterval.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$a(this));
            android.widget.TextView v0_15 = this.C;
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            v0_15.switchAutoSwitch.setChecked(this.y.isAutoSwitch());
            android.widget.TextView v0_17 = this.C;
            if (v0_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_17 = 0;
            }
            v0_17.switchAutoSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.p0(this));
            android.widget.TextView v0_19 = this.C;
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_19 = 0;
            }
            v0_19.tvAddImage.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0(this));
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_20 = this.C;
            if (v3_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_20 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_21 = v3_20.tvSwitchIntervalTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_21, "tvSwitchIntervalTitle");
            x.c.e(v3_21);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_22 = this.C;
            if (v3_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_22 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_23 = v3_22.tvImageListTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "tvImageListTitle");
            x.c.e(v3_23);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_24 = this.C;
            if (v3_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_24 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_25 = v3_24.tvAddImage;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_25, "tvAddImage");
            x.c.e(v3_25);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_26 = this.C;
            if (v3_26 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_26 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_27 = v3_26.layoutSwitchInterval;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_27, "layoutSwitchInterval");
            x.c.e(v3_27);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_28 = this.C;
            if (v3_28 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_28 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_29 = v3_28.layoutAutoSwitch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_29, "layoutAutoSwitch");
            x.c.e(v3_29);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_30 = this.C;
            if (v3_30 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_30 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_31 = v3_30.tvGreenMatting;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_31, "tvGreenMatting");
            x.c.e(v3_31);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_32 = this.C;
            if (v3_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_32 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.q0 v3_34 = v3_32.getRoot();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_34, "getRoot(...)");
            v0_29.i(v3_34, 0);
        }
        android.widget.TextView v0_23 = this.C;
        if (v0_23 != null) {
            v1_0 = v0_23;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvDelete.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.r0(this));
        return;
    }

    public static final void f0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void g0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.z.K();
        p0.B.invoke();
        return;
    }

    public static final void h0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        String v5_4 = (p4.y.isGreenMattingEnabled() ^ 1);
        p4.y.setGreenMattingEnabled(v5_4);
        Object[] v0_0 = p4.C;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvGreenMatting.setSelected(v5_4);
        p4.z.M(v5_4);
        com.yunke.home.databinding.DialogEditComponentImageBinding v3 = p4.C;
        if (v3 != null) {
            v1_0 = v3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v1_1 = v1_0.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a.i(v1_1, v5_4);
        p4.B.invoke();
        Object[] v0_5 = new StringBuilder();
        v0_5.append("Green matting toggled: ");
        v0_5.append(v5_4);
        Object[] v0_7 = new Object[0];
        timber.log.Timber.a.a(v0_5.toString(), v0_7);
        return;
    }

    public static final void i0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.z.S();
        p2.q0();
        p2.B.invoke();
        String v2_1 = p2.y.isFullScreen();
        Object[] v0_1 = new StringBuilder();
        v0_1.append("Full screen toggled: ");
        v0_1.append(v2_1);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v0_3);
        return;
    }

    public static final void j0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        p1.y.setAutoSwitch(p3);
        p1.z.T();
        p1.B.invoke();
        String v2_2 = new StringBuilder();
        v2_2.append("自动切换状态: ");
        v2_2.append(p3);
        Object[] v3_2 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v3_2);
        return;
    }

    public static final void k0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.A.invoke();
        return;
    }

    public static final void l0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        y1.a$a v0_1 = new y1.a$a(p8.getContext());
        String v9_4 = p8.y.getName();
        String v1_0 = new StringBuilder();
        v1_0.append("确定要删除 \"");
        v1_0.append(v9_4);
        v1_0.append("\" 吗？");
        v0_1.b("删除图层", v1_0.toString(), "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.t0(p8), 0, 0).J();
        return;
    }

    public static final void m0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z.A();
        p1.p();
        return;
    }

    public static final void p0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p4 < p3.y.getAllImagePaths().size()) {
            if ((p3.y.getImagePathList().size() <= 1) || (p4 >= p3.y.getImagePathList().size())) {
                if (p3.y.getImagePathList().isEmpty()) {
                    p3.y.getImagePathList().clear();
                }
            } else {
                p3.y.getImagePathList().remove(p4);
            }
        }
        p3.z.T();
        p3.n0();
        p3.B.invoke();
        String v3_3 = p3.y.getAllImagePaths().size();
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("Image deleted: position=");
        v1_2.append(p4);
        v1_2.append(", remaining=");
        v1_2.append(v3_3);
        Object[] v4_3 = new Object[0];
        timber.log.Timber.a.a(v1_2.toString(), v4_3);
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogEditComponentImageBinding v0_1 = com.yunke.home.databinding.DialogEditComponentImageBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.C = v0_1;
        this.e0();
        this.d0();
        return;
    }

    public final void d0()
    {
        int v0_0 = this.C;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$initImageList$5 v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_11 = v0_0.rvImageList;
        v0_11.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_11.getContext()));
        v0_11.setAdapter(this.D);
        androidx.recyclerview.widget.ItemTouchHelper v3_4 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistItemTouchHelperCallback(this.D));
        this.E = v3_4;
        int v0_3 = this.C;
        if (v0_3 != 0) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_4.attachToRecyclerView(v1_0.rvImageList);
        this.D.E(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$initImageList$2(this));
        this.D.F(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$initImageList$3(this));
        this.D.H(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$initImageList$4(this));
        this.D.G(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog$initImageList$5(this));
        this.n0();
        this.D.D(this.z.F());
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_component_image;
    }

    public final void n0()
    {
        java.util.Iterator v0_2 = this.y.getAllImagePaths();
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter v4_1 = this.D;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.p.t(v0_2, 10));
        java.util.Iterator v0_1 = v0_2.iterator();
        while (v0_1.hasNext()) {
            v1_1.add(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0(((String) v0_1.next())));
        }
        v4_1.b(v1_1);
        return;
    }

    public final void o0(String p9, int p10)
    {
        if (this.y.getAllImagePaths().size() > 1) {
            new y1.a$a(this.getContext()).b("删除图片", "确定要删除这张图片吗？", "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.s0(this, p10), 0, 0).J();
            return;
        } else {
            com.lxj.xpopup.impl.ConfirmPopupView v8_2 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v8_2, "至少需要保留一个图片");
            return;
        }
    }

    public final void q0()
    {
        android.widget.TextView v0_0 = this.C;
        com.yunke.home.databinding.DialogEditComponentImageBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvFullScreen.setSelected(this.y.isFullScreen());
        android.widget.TextView v0_1 = this.C;
        if (v0_1 != null) {
            v1 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v4_3;
        if (!this.y.isFullScreen()) {
            v4_3 = "全屏";
        } else {
            v4_3 = "取消全屏";
        }
        v1.tvFullScreen.setText(v4_3);
        return;
    }
}

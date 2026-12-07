package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class CameraComponentEditDialog extends com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog {
    public final j4.l A;
    public final j4.a B;
    public com.yunke.home.databinding.DialogEditComponentCameraBinding C;
    public boolean D;
    public final com.yunke.api.studio.model.CameraComponent y;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine z;

    public CameraComponentEditDialog(android.content.Context p2, com.yunke.api.studio.model.CameraComponent p3, com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine p4, j4.l p5, j4.a p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "cameraComponent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "cameraComponentEngine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onFullScreenToggle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onComponentUpdated");
        super(p2, p4);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        super.B = p6;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog.a0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog.Y(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog.W(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog.X(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog.b0(p0);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog.Z(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0)
    {
        return p0.z;
    }

    public static final synthetic j4.a U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0)
    {
        return p0.B;
    }

    private final void V()
    {
        android.widget.TextView v0_0 = this.C;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.q v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvGreenMatting.setSelected(this.y.isGreenMattingEnabled());
        android.widget.TextView v0_4 = this.C;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        android.widget.TextView v0_22;
        v0_4.tvTitle.setText(this.y.getName());
        if ((this.y.getWidth() < (((float) this.z.B()) * 1065185444)) || ((this.y.getHeight() < (((float) this.z.A()) * 1065185444)) || ((this.y.getX() > 1065353216) || (this.y.getY() > 1065353216)))) {
            v0_22 = 0;
        } else {
            v0_22 = 1;
        }
        this.D = v0_22;
        android.widget.TextView v0_23 = this.C;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.p v3_12;
        if (!this.D) {
            v3_12 = "全屏";
        } else {
            v3_12 = "取消全屏";
        }
        v0_23.tvFullScreen.setText(v3_12);
        android.widget.TextView v0_26 = this.C;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.m(this));
        android.widget.TextView v0_28 = this.C;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.tvGreenMatting.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.n(this));
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.p v3_18 = this.C;
        if (v3_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_18 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.p v3_19 = v3_18.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_19, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a.c(v3_19, this.y, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog$initViews$3(this), new com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog$initViews$4(this));
        android.widget.TextView v0_31 = this.C;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.tvRotationLeft.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.o(this));
        android.widget.TextView v0_2 = this.C;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvFullScreen.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.p(this));
        android.widget.TextView v0_5 = this.C;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvDelete.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.q(this));
        return;
    }

    public static final void W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        String v5_4 = (p4.y.isGreenMattingEnabled() ^ 1);
        p4.z.H(v5_4);
        p4.y.setGreenMattingEnabled(v5_4);
        Object[] v0_0 = p4.C;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvGreenMatting.setSelected(v5_4);
        com.yunke.home.databinding.DialogEditComponentCameraBinding v3 = p4.C;
        if (v3 != null) {
            v1_0 = v3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v1_1 = v1_0.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRoot(...)");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a.i(v1_1, v5_4);
        p4.B.invoke();
        Object[] v0_4 = new StringBuilder();
        v0_4.append("Green matting toggled: ");
        v0_4.append(v5_4);
        Object[] v0_6 = new Object[0];
        timber.log.Timber.a.a(v0_4.toString(), v0_6);
        return;
    }

    public static final void Y(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.z.G();
        p0.B.invoke();
        return;
    }

    public static final void Z(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.c0();
        return;
    }

    public static final void a0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        y1.a$a v0_1 = new y1.a$a(p8.getContext());
        String v9_4 = p8.y.getName();
        String v1_0 = new StringBuilder();
        v1_0.append("确定要删除 \"");
        v1_0.append(v9_4);
        v1_0.append("\" 吗？");
        v0_1.b("删除图层", v1_0.toString(), "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.r(p8), 0, 0).J();
        return;
    }

    public static final void b0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.CameraComponentEditDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.z.w();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogEditComponentCameraBinding v0_1 = com.yunke.home.databinding.DialogEditComponentCameraBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.C = v0_1;
        this.V();
        return;
    }

    public final void c0()
    {
        this.D = (this.D ^ 1);
        timber.log.Timber$a v0_4 = this.C;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        Object[] v1_0;
        if (!this.D) {
            v1_0 = "全屏";
        } else {
            v1_0 = "取消全屏";
        }
        v0_4.tvFullScreen.setText(v1_0);
        this.A.invoke(Boolean.valueOf(this.D));
        String v3_1 = this.D;
        Object[] v1_4 = new StringBuilder();
        v1_4.append("相机组件全屏状态切换: isFullScreen=");
        v1_4.append(v3_1);
        Object[] v1_6 = new Object[0];
        timber.log.Timber.a.a(v1_4.toString(), v1_6);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_component_camera;
    }
}

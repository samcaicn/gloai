package com.yunke.home.ui.dialog;
public final class UpgradeDialog extends com.lxj.xpopup.core.CenterPopupView {
    public com.yunke.home.databinding.DialogUpgradeBinding A;
    public String B;
    public final com.yunke.home.model.response.VersionInfo y;
    public com.yunke.home.ui.dialog.UpgradeDialog$a z;

    public UpgradeDialog(android.content.Context p2, com.yunke.home.model.response.VersionInfo p3, com.yunke.home.ui.dialog.UpgradeDialog$a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "versionInfo");
        super(p2);
        super.y = p3;
        super.z = p4;
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.UpgradeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.UpgradeDialog.Q(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.UpgradeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.UpgradeDialog.R(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.UpgradeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        String v1_1 = p0.B;
        if (v1_1 == null) {
            com.yunke.home.ui.dialog.UpgradeDialog$a v0_1 = p0.z;
            if (v0_1 != null) {
                v0_1.a();
            }
        } else {
            com.yunke.home.ui.dialog.UpgradeDialog$a v0_2 = p0.z;
            if (v0_2 != null) {
                v0_2.b(v1_1);
                return;
            }
        }
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.UpgradeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.ui.dialog.UpgradeDialog$a v1_1 = p0.z;
        if (v1_1 != null) {
            v1_1.cancel();
        }
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        com.lihang.ShadowLayout v0_1 = com.yunke.home.databinding.DialogUpgradeBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.A = v0_1;
        com.yunke.home.ui.dialog.k1 v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        com.lihang.ShadowLayout v0_2 = v0_1.tvRemind;
        String v3_1 = this.y.getVersion();
        com.yunke.base.YKAppContext v4_1 = new StringBuilder();
        v4_1.append("发现新版本:");
        v4_1.append(v3_1);
        v0_2.setText(v4_1.toString());
        com.lihang.ShadowLayout v0_4 = this.A;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvMessage.setText(this.y.getDescription());
        com.lihang.ShadowLayout v0_6 = this.A;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvMessage.setMovementMethod(new android.text.method.ScrollingMovementMethod());
        com.lihang.ShadowLayout v0_8 = this.A;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        String v3_10;
        com.lihang.ShadowLayout v0_9 = v0_8.slCancel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "slCancel");
        if (this.y.getForceUpgrade() != 0) {
            v3_10 = 0;
        } else {
            v3_10 = 1;
        }
        x.c.s(v0_9, v3_10);
        com.lihang.ShadowLayout v0_11 = new java.io.File(com.yunke.home.model.AppDownloadManager.INSTANCE.buildSaveFilePath(com.yunke.base.YKAppContext.Companion.getContext(), this.y.getUrl()));
        if (!w.b.a(v0_11)) {
            com.lihang.ShadowLayout v0_12 = this.A;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            com.lihang.ShadowLayout v0_13 = v0_12.slOk;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "slOk");
            x.c.r(v0_13);
            com.lihang.ShadowLayout v0_14 = this.A;
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.tvUpgrade.setText("立即升级");
        } else {
            com.lihang.ShadowLayout v0_16 = v0_11.getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "getAbsolutePath(...)");
            this.U(v0_16);
        }
        com.lihang.ShadowLayout v0_17 = this.A;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.slOk.setOnClickListener(new com.yunke.home.ui.dialog.j1(this));
        com.lihang.ShadowLayout v0_19 = this.A;
        if (v0_19 != null) {
            v1_0 = v0_19;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slCancel.setOnClickListener(new com.yunke.home.ui.dialog.k1(this));
        return;
    }

    public final void S()
    {
        String v0_0 = this.A;
        com.yunke.home.databinding.DialogUpgradeBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_4 = v0_0.pbDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "pbDownload");
        x.c.e(v0_4);
        String v0_1 = this.A;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v0_2 = v0_1.tvDownloadProgress;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "tvDownloadProgress");
        x.c.e(v0_2);
        com.lihang.ShadowLayout v4_1 = this.A;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.lihang.ShadowLayout v4_2 = v1.slOk;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "slOk");
        x.c.r(v4_2);
        return;
    }

    public final void T()
    {
        String v0_0 = this.A;
        com.yunke.home.databinding.DialogUpgradeBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_4 = v0_0.pbDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "pbDownload");
        x.c.r(v0_4);
        String v0_1 = this.A;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v0_2 = v0_1.tvDownloadProgress;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "tvDownloadProgress");
        x.c.r(v0_2);
        com.lihang.ShadowLayout v4_1 = this.A;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.lihang.ShadowLayout v4_2 = v1.slOk;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "slOk");
        x.c.e(v4_2);
        return;
    }

    public final void U(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "apkFile");
        this.B = p4;
        String v4_5 = this.A;
        com.yunke.home.databinding.DialogUpgradeBinding v0_1 = 0;
        if (v4_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_5 = 0;
        }
        String v4_7 = v4_5.pbDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "pbDownload");
        x.c.e(v4_7);
        String v4_1 = this.A;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        String v4_2 = v4_1.tvDownloadProgress;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "tvDownloadProgress");
        x.c.e(v4_2);
        String v4_3 = this.A;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        String v4_4 = v4_3.slOk;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "slOk");
        x.c.r(v4_4);
        android.widget.TextView v3_1 = this.A;
        if (v3_1 != null) {
            v0_1 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_1.tvUpgrade.setText("立即安装");
        return;
    }

    public final void V(int p1)
    {
        android.widget.ProgressBar v0_1 = this.A;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.pbDownload.setProgress(p1);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_upgrade;
    }

    public final com.yunke.home.ui.dialog.UpgradeDialog$a getListener()
    {
        return this.z;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setListener(com.yunke.home.ui.dialog.UpgradeDialog$a p1)
    {
        this.z = p1;
        return;
    }
}

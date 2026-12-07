package com.yunke.home.ui.liveStream.quicklive;
public final class UseAudioSettingDialog extends com.lxj.xpopup.core.BottomPopupView {
    public android.widget.ImageView A;
    public android.widget.ImageView B;
    public boolean C;
    public com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog$a w;
    public int x;
    public android.widget.CheckedTextView y;
    public android.widget.CheckedTextView z;

    public UseAudioSettingDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog.R(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog.S(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog.U(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog.T(p0, p1);
        return;
    }

    public static final void R(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_2 = p3.y;
        String v1 = 0;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            v4_2 = 0;
        }
        if (!v4_2.isChecked()) {
            p3.x = 0;
            int v2_0 = p3.y;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
                v2_0 = 0;
            }
            v2_0.setChecked(1);
            int v2_1 = p3.z;
            if (v2_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
                v2_1 = 0;
            }
            v2_1.setChecked(0);
            int v2_3 = p3.A;
            if (v2_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivFront");
                v2_3 = 0;
            }
            v2_3.setSelected(1);
            String v3_1 = p3.B;
            if (v3_1 != null) {
                v1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivBackground");
            }
            v1.setSelected(0);
            return;
        } else {
            return;
        }
    }

    public static final void S(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v5_2 = p4.z;
        String v1 = 0;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            v5_2 = 0;
        }
        if (!v5_2.isChecked()) {
            p4.x = 1;
            int v2_0 = p4.y;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
                v2_0 = 0;
            }
            v2_0.setChecked(0);
            int v2_2 = p4.z;
            if (v2_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
                v2_2 = 0;
            }
            v2_2.setChecked(1);
            int v0_0 = p4.A;
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivFront");
                v0_0 = 0;
            }
            v0_0.setSelected(0);
            String v4_1 = p4.B;
            if (v4_1 != null) {
                v1 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivBackground");
            }
            v1.setSelected(1);
            return;
        } else {
            return;
        }
    }

    public static final void T(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog$a v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a(p1.x);
        }
        p1.p();
        return;
    }

    public static final void U(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        int v0_10 = this.findViewById(com.yunke.home.R$id.ctv_by_front);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "findViewById(...)");
        this.y = ((android.widget.CheckedTextView) v0_10);
        int v0_1 = this.findViewById(com.yunke.home.R$id.ctv_by_background);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "findViewById(...)");
        this.z = ((android.widget.CheckedTextView) v0_1);
        int v0_4 = this.findViewById(com.yunke.home.R$id.ivFront);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "findViewById(...)");
        this.A = ((android.widget.ImageView) v0_4);
        int v0_7 = this.findViewById(com.yunke.home.R$id.ivBackground);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "findViewById(...)");
        this.B = ((android.widget.ImageView) v0_7);
        int v0_9 = this.y;
        android.widget.CheckedTextView v2 = 0;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            v0_9 = 0;
        }
        v0_9.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.t0(this));
        int v0_11 = this.z;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            v0_11 = 0;
        }
        v0_11.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.u0(this));
        int v0_12 = this.z;
        if (v0_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            v0_12 = 0;
        }
        v0_12.setEnabled((this.C ^ 1));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.v0(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.w0(this));
        if (this.x != 0) {
            android.widget.CheckedTextView v5_1 = this.z;
            if (v5_1 != null) {
                v2 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            }
            v2.performClick();
            return;
        } else {
            android.widget.CheckedTextView v5_2 = this.y;
            if (v5_2 != null) {
                v2 = v5_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            }
            v2.performClick();
            return;
        }
    }

    public final void V(int p1, boolean p2)
    {
        this.C = p2;
        this.x = p1;
        if (p2) {
            this.x = 0;
        }
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog W(com.yunke.home.ui.liveStream.quicklive.UseAudioSettingDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_use_audio_setting;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}

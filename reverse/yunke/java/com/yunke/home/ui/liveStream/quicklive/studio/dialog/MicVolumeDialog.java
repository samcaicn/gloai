package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class MicVolumeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final j4.p w;
    public com.yunke.home.databinding.DialogEditMicVolumeBinding x;
    public int y;
    public int z;

    public MicVolumeDialog(android.content.Context p2, int p3, int p4, j4.p p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onMicSettingChanged");
        super(p2);
        super.w = p5;
        super.y = p3;
        super.z = p4;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog.T(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog.U(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.databinding.DialogEditMicVolumeBinding P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p0)
    {
        return p0.x;
    }

    public static final synthetic int Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p0)
    {
        return p0.z;
    }

    public static final synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p0, int p1)
    {
        p0.z = p1;
        return;
    }

    private final void S()
    {
        android.widget.SeekBar v0_0 = this.x;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog$a v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.v0(this));
        android.widget.SeekBar v0_1 = this.x;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.seekBarVolume.setProgress(this.z);
        android.widget.SeekBar v0_3 = this.x;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvVolumeValue.setText(String.valueOf(this.z));
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.w0 v3_3 = 1;
        if (this.y != 1) {
            v3_3 = 0;
        }
        this.V(v3_3);
        android.widget.SeekBar v0_6 = this.x;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvMicSwitch.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.w0(this));
        android.widget.SeekBar v0_8 = this.x;
        if (v0_8 != null) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.seekBarVolume.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog$a(this));
        return;
    }

    public static final void T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v0 = 1;
        if (p1.y == 1) {
            v0 = 0;
        }
        p1.y = v0;
        p1.V(v0);
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogEditMicVolumeBinding v0_1 = com.yunke.home.databinding.DialogEditMicVolumeBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.x = v0_1;
        this.S();
        return;
    }

    public void E()
    {
        this.w.invoke(Integer.valueOf(this.y), Integer.valueOf(this.z));
        super.E();
        return;
    }

    public final void V(boolean p7)
    {
        android.widget.SeekBar v0_0 = this.x;
        com.yunke.home.databinding.DialogEditMicVolumeBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v3_1;
        if (!p7) {
            v3_1 = "已关闭";
        } else {
            v3_1 = "已开启";
        }
        v0_0.tvMicSwitch.setText(v3_1);
        android.widget.SeekBar v0_1 = this.x;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvMicSwitch.setSelected(p7);
        android.widget.SeekBar v0_3 = this.x;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        int v4_0;
        int v3_0 = 1065353216;
        if (!p7) {
            v4_0 = 1060320051;
        } else {
            v4_0 = 1065353216;
        }
        v0_3.tvMicSwitch.setAlpha(v4_0);
        android.widget.SeekBar v0_5 = this.x;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v5;
        if (!p7) {
            v5 = 1056964608;
        } else {
            v5 = 1065353216;
        }
        v0_5.layoutVolume.setAlpha(v5);
        android.widget.SeekBar v0_7 = this.x;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.seekBarVolume.setEnabled(p7);
        android.widget.TextView v6_1 = this.x;
        if (v6_1 != null) {
            v1 = v6_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (!p7) {
            v3_0 = 1056964608;
        }
        v1.tvVolumeValue.setAlpha(v3_0);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_mic_volume;
    }
}

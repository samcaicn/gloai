package com.yunke.home.ui.dialog;
public final class SoundRecordingDialog extends com.lxj.xpopup.impl.FullScreenPopupView {
    public int B;
    public com.yunke.home.databinding.DialogSoundRecordingBinding C;
    public Runnable D;
    public com.yunke.home.view.VoiceButton E;

    public SoundRecordingDialog(android.content.Context p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.B = p3;
        return;
    }

    public static final synthetic String O(com.yunke.home.ui.dialog.SoundRecordingDialog p0, int p1)
    {
        return p0.T(p1);
    }

    public static final synthetic com.yunke.home.databinding.DialogSoundRecordingBinding P(com.yunke.home.ui.dialog.SoundRecordingDialog p0)
    {
        return p0.C;
    }

    public static final synthetic android.os.Handler Q(com.yunke.home.ui.dialog.SoundRecordingDialog p0)
    {
        return p0.k;
    }

    public static final synthetic int R(com.yunke.home.ui.dialog.SoundRecordingDialog p0)
    {
        return p0.B;
    }

    public static final synthetic void S(com.yunke.home.ui.dialog.SoundRecordingDialog p0, int p1)
    {
        p0.B = p1;
        return;
    }

    public void D()
    {
        long v1_2;
        super.D();
        com.yunke.home.ui.dialog.SoundRecordingDialog$a v0_2 = com.yunke.home.databinding.DialogSoundRecordingBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "bind(...)");
        this.C = v0_2;
        com.yunke.home.ui.dialog.SoundRecordingDialog$a v0_0 = new com.zlw.main.recorderlib.recorder.RecordConfig(com.zlw.main.recorderlib.recorder.RecordConfig$RecordFormat.MP3, 16, 2, 48000);
        long v1_1 = this.getContext().getExternalFilesDir("material");
        String v2_2 = 0;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getPath();
        }
        long v3_1 = java.io.File.separator;
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append(v1_2);
        v4_2.append(v3_1);
        v4_2.append("audio");
        v4_2.append(v3_1);
        v0_0.setRecordDir(v4_2.toString());
        long v1_5 = this.C;
        if (v1_5 != 0) {
            v2_2 = v1_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.E = v2_2.vb;
        String v2_3 = v0_0.getRecordDir();
        long v3_3 = com.blankj.utilcode.util.h.b(v0_0.getRecordDir());
        StringBuilder v4_4 = new StringBuilder();
        v4_4.append("onCreate recordDir");
        v4_4.append(v2_3);
        v4_4.append("= ");
        v4_4.append(v3_3);
        long v3_5 = new Object[0];
        timber.log.Timber.a.a(v4_4.toString(), v3_5);
        long v1_10 = com.zlw.main.recorderlib.recorder.RecordHelper.t();
        String v2_6 = v0_0.getRecordDir();
        long v3_6 = com.blankj.utilcode.util.y.a();
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append(v2_6);
        v5_2.append(v3_6);
        v5_2.append(".mp3");
        v1_10.K(v5_2.toString(), v0_0);
        com.yunke.home.ui.dialog.SoundRecordingDialog$a v0_4 = new com.yunke.home.ui.dialog.SoundRecordingDialog$a(this);
        this.D = v0_4;
        this.k.postDelayed(v0_4, 1000);
        return;
    }

    public void E()
    {
        super.E();
        Object[] v0_0 = this.C;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vb.n();
        Object[] v0_5 = this.D;
        if (v0_5 != null) {
            this.k.removeCallbacks(v0_5);
        }
        com.zlw.main.recorderlib.recorder.RecordHelper.t().L();
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.a("onDismiss", v0_2);
        return;
    }

    public final String T(int p2)
    {
        String v1_3 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(((p2 % 3600) / 60)), Integer.valueOf((p2 % 60))}), 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "format(...)");
        return v1_3;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_sound_recording;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}

package com.yunke.home.ui.dialog;
public final class SoundRecordingDialog$a implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.dialog.SoundRecordingDialog a;

    public SoundRecordingDialog$a(com.yunke.home.ui.dialog.SoundRecordingDialog p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_0 = this.a;
        com.yunke.home.ui.dialog.SoundRecordingDialog.S(v0_0, (com.yunke.home.ui.dialog.SoundRecordingDialog.R(v0_0) - 1));
        android.os.Handler v0_1 = com.yunke.home.ui.dialog.SoundRecordingDialog.P(this.a);
        long v1_2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.os.Handler v0_2 = v0_1.tvDuration;
        com.yunke.home.databinding.DialogSoundRecordingBinding v3_0 = this.a;
        com.yunke.home.databinding.DialogSoundRecordingBinding v3_1 = com.yunke.home.ui.dialog.SoundRecordingDialog.O(v3_0, com.yunke.home.ui.dialog.SoundRecordingDialog.R(v3_0));
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("正在录音 ");
        v4_2.append(v3_1);
        v0_2.setText(v4_2.toString());
        com.yunke.home.databinding.DialogSoundRecordingBinding v3_4 = com.yunke.home.ui.dialog.SoundRecordingDialog.P(this.a);
        if (v3_4 != null) {
            v1_2 = v3_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_2.vb.j((com.zlw.main.recorderlib.recorder.RecordHelper.t().l * 2));
        com.yunke.home.ui.dialog.SoundRecordingDialog.Q(this.a).postDelayed(this, 1000);
        return;
    }
}

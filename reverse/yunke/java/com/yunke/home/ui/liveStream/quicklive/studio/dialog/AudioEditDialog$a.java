package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class AudioEditDialog$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog a;
    public final synthetic com.yunke.api.studio.model.AudioComponent b;

    public AudioEditDialog$a(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p1, com.yunke.api.studio.model.AudioComponent p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p1, int p2, boolean p3)
    {
        if (p3 != null) {
            float v1_4 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.T(this.a);
            if (v1_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            v1_4.tvVolumeValue.setText(String.valueOf(p2));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.X(this.a, p2);
            float v1_3 = (((float) p2) / 1120403456);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.S(this.a).x(v1_3);
            com.yunke.api.studio.model.AudioComponent v0_1 = this.b;
            if (v0_1 != null) {
                v0_1.setVolume(v1_3);
            }
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p3)
    {
        timber.log.Timber$a v3_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.S(this.a).m();
        int vtmp3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.U(this.a);
        if (v3_3 != null) {
            v3_3.setVolume((((float) vtmp3) / 1120403456));
        }
        String v2_2 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.U(this.a);
        Object[] v0_2 = new StringBuilder();
        v0_2.append("音量拖动结束，最终值: ");
        v0_2.append(v2_2);
        v0_2.append("%, 已保存到组件");
        Object[] v0_4 = new Object[0];
        timber.log.Timber.a.a(v0_2.toString(), v0_4);
        return;
    }
}

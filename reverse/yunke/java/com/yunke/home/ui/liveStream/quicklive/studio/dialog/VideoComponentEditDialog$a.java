package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class VideoComponentEditDialog$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog a;

    public VideoComponentEditDialog$a(com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p2, int p3, boolean p4)
    {
        if (p4 != null) {
            float v2_1 = (((float) p3) / 1120403456);
            android.widget.TextView v4_1 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.Y(this.a);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            android.widget.TextView v4_2 = v4_1.tvVolumeValue;
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append(p3);
            v0_1.append("%");
            v4_2.setText(v0_1.toString());
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.b0(this.a).setVolume(v2_1);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.c0(this.a).u0(v2_1);
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.VideoComponentEditDialog.a0(this.a).invoke();
        return;
    }
}

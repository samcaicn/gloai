package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class MicVolumeDialog$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog a;

    public MicVolumeDialog$a(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p2, int p3, boolean p4)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog.R(this.a, kotlin.ranges.a.l(p3, 0, 100));
        android.widget.TextView v2_2 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog.P(this.a);
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v2_2.tvVolumeValue.setText(String.valueOf(com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog.Q(this.a)));
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }
}

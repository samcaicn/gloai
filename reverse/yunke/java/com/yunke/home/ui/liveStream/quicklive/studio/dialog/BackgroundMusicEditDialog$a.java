package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class BackgroundMusicEditDialog$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog a;

    public BackgroundMusicEditDialog$a(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p1, int p2, boolean p3)
    {
        if (p3 != null) {
            float v1_4 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.T(this.a);
            if (v1_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            v1_4.tvVolumeValue.setText(String.valueOf(p2));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.W(this.a, p2);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.S(this.a).y((((float) p2) / 1120403456));
        }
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

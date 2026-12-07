package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class DigitalComponentEditDialog$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog a;

    public DigitalComponentEditDialog$a(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p2, int p3, boolean p4)
    {
        if (p4) {
            com.yunke.api.studio.model.DigitalPersonComponent v2_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.X(this.a);
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            v2_3.tvVolumeValue.setText(String.valueOf(p3));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.b0(this.a).setVolume(p3);
        }
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.c0(this.a).n0(p3, p4);
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.Y(this.a).invoke();
        return;
    }
}

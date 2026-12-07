package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class ImageComponentEditDialog$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog a;

    public ImageComponentEditDialog$a(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p3, int p4, boolean p5)
    {
        if (p5 != null) {
            long v3_3 = kotlin.ranges.a.d(p4, 1);
            android.widget.TextView v4_1 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.W(this.a);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            android.widget.TextView v4_2 = v4_1.tvSwitchIntervalValue;
            String v5_2 = new StringBuilder();
            v5_2.append(v3_3);
            v5_2.append("s");
            v4_2.setText(v5_2.toString());
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.X(this.a).setSwitchInterval((((long) v3_3) * 1000));
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.Y(this.a).T();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.b0(this.a).invoke();
        return;
    }
}

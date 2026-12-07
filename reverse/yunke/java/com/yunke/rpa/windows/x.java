package com.yunke.rpa.windows;
public final class x implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.live.databinding.FloatWindowBinding a;

    public x(com.yunke.live.databinding.FloatWindowBinding p1)
    {
        this.a = p1;
        return;
    }

    public final void onProgressChanged(android.widget.SeekBar p2, int p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "seekBar");
        if (p4 != null) {
            this.a.tvVolume.setText(String.valueOf(p3));
            if (this.a.tvMic.isChecked()) {
                com.yunke.live.YKLiveService.Companion.getInstance().changePickUp(1, (((float) kotlin.ranges.a.l(p2.getProgress(), 0, 100)) / 1120403456));
            }
        }
        return;
    }

    public final void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "seekBar");
        return;
    }

    public final void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "seekBar");
        return;
    }
}

package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class GreenMattingParamsHelper$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic j4.l a;
    public final synthetic j4.a b;

    public GreenMattingParamsHelper$a(j4.l p1, j4.a p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p1, int p2, boolean p3)
    {
        if (p3) {
            this.a.invoke(Integer.valueOf(p2));
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        j4.a v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return;
    }
}

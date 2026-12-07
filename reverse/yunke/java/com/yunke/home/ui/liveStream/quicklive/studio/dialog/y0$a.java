package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class y0$a implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic android.widget.TextView a;
    public final synthetic j4.l b;
    public final synthetic j4.a c;

    public y0$a(android.widget.TextView p1, j4.l p2, j4.a p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p2, int p3, boolean p4)
    {
        if (p4 != null) {
            Integer v2_0 = this.a;
            String v4_2 = new StringBuilder();
            v4_2.append(p3);
            v4_2.append("ms");
            v2_0.setText(v4_2.toString());
            this.b.invoke(Integer.valueOf(p3));
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        j4.a v0_1 = this.c;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return;
    }
}

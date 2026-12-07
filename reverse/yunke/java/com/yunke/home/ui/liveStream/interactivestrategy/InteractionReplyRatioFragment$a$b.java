package com.yunke.home.ui.liveStream.interactivestrategy;
public final class InteractionReplyRatioFragment$a$b implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a a;
    public final synthetic com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment b;

    public InteractionReplyRatioFragment$a$b(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p1, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p3, int p4, boolean p5)
    {
        int v0_1 = kotlin.ranges.a.l(p4, 1, 99);
        if ((p5) && ((p4 != v0_1) && (p3 != null))) {
            p3.setProgress(v0_1);
        }
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a.e(this.a, v0_1);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a.f(this.a, v0_1, this.b);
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

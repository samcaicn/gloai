package com.yunke.home.ui;
public final class LiveCountDownWindow$setupViews$2$a extends android.os.CountDownTimer {
    public final synthetic com.yunke.home.databinding.LiveCountDownWindowBinding a;
    public final synthetic j4.l b;
    public final synthetic com.yunke.api.live.model.LiveInfo c;

    public LiveCountDownWindow$setupViews$2$a(com.yunke.home.databinding.LiveCountDownWindowBinding p3, j4.l p4, com.yunke.api.live.model.LiveInfo p5)
    {
        this.a = p3;
        this.b = p4;
        this.c = p5;
        super(5000, 1000);
        return;
    }

    public void onFinish()
    {
        this.b.invoke(this.c);
        com.yunke.home.ui.a.a.b();
        return;
    }

    public void onTick(long p3)
    {
        android.widget.TextView v2_2 = this.a.tvTime;
        String v3_4 = ((p3 / ((long) 1000)) + 1);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append(v3_4);
        v0_4.append("s");
        v2_2.setText(v0_4.toString());
        return;
    }
}

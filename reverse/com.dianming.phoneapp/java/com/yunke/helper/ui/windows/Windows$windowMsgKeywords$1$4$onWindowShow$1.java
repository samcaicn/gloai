package com.yunke.helper.ui.windows;
public final class Windows$windowMsgKeywords$1$4$onWindowShow$1 extends android.os.CountDownTimer {
    final synthetic com.hjq.window.n a;

    Windows$windowMsgKeywords$1$4$onWindowShow$1(com.hjq.window.n p5)
    {
        this.a = p5;
        super(3000, 1000);
        return;
    }

    public void onFinish()
    {
        com.hjq.window.n v0 = this.a;
        if (v0 != null) {
            v0.j();
        }
        return;
    }

    public void onTick(long p4)
    {
        com.hjq.window.n v0 = this.a;
        if (v0 != null) {
            com.hjq.window.n v4_3 = (p4 / ((long) 1000));
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append(v4_3);
            v1_3.append("S");
            com.hjq.window.n v4_2 = v0.H0(2131365583, v1_3.toString());
            if (v4_2 != null) {
                v4_2.g1();
            }
        }
        return;
    }
}

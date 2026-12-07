package com.yunke.helper.ui.windows;
public final class Windows$windowSuccess$1$3$onWindowShow$1 extends android.os.CountDownTimer {
    final synthetic android.widget.TextView a;
    final synthetic String b;
    final synthetic com.hjq.window.n c;

    Windows$windowSuccess$1$3$onWindowShow$1(android.widget.TextView p3, String p4, com.hjq.window.n p5)
    {
        this.a = p3;
        this.b = p4;
        this.c = p5;
        super(4000, 1000);
        return;
    }

    public void onFinish()
    {
        try {
            String v0_0 = this.c;
        } catch (String v0_2) {
            String v1_1 = com.yunke.helper.ui.windows.Windows.a.t();
            String v0_3 = v0_2.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("windowSuccess countdown cancel error: ");
            v2_1.append(v0_3);
            com.yunke.util.j.c(v1_1, v2_1.toString());
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            v0_0.j();
            return;
        }
    }

    public void onTick(long p3)
    {
        String v3_5 = kotlin.ranges.RangesKt.coerceAtLeast(((int) (p3 / 1000)), 1);
        android.widget.TextView v4_1 = this.a;
        String v0_2 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_2);
        v1_1.append("(");
        v1_1.append(v3_5);
        v1_1.append(")");
        v4_1.setText(v1_1.toString());
        return;
    }
}

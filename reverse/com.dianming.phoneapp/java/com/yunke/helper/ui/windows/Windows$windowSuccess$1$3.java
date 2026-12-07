package com.yunke.helper.ui.windows;
public final class Windows$windowSuccess$1$3 implements com.hjq.window.n$d {
    private android.os.CountDownTimer a;

    Windows$windowSuccess$1$3()
    {
        return;
    }

    public void b(com.hjq.window.n p1)
    {
        super.b(p1);
        int v1_1 = this.a;
        if (v1_1 != 0) {
            v1_1.cancel();
        }
        this.a = 0;
        return;
    }

    public void d(com.hjq.window.n p5)
    {
        String v1_3;
        super.d(p5);
        android.widget.TextView v0_5 = com.yunke.helper.ui.windows.Windows.a.t();
        if (p5 == null) {
            v1_3 = 0;
        } else {
            v1_3 = 1;
        }
        com.yunke.helper.ui.windows.Windows$windowSuccess$1$3$onWindowShow$1 v2_3 = new StringBuilder();
        v2_3.append("windowTaskExecuteSuspend onWindowShow ");
        v2_3.append(v1_3);
        com.yunke.util.j.a(v0_5, v2_3.toString());
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.cancel();
        }
        android.widget.TextView v0_2 = 0;
        this.a = 0;
        if (p5 != null) {
            v0_2 = ((android.widget.TextView) p5.n(2131365951));
        }
        if (v0_2 != null) {
            String v1_2;
            String v1_1 = v0_2.getText();
            if (v1_1 == null) {
                v1_2 = "知道啦";
            } else {
                v1_2 = v1_1.toString();
                if (v1_2 == null) {
                }
            }
            this.a = new com.yunke.helper.ui.windows.Windows$windowSuccess$1$3$onWindowShow$1(v0_2, v1_2, p5).start();
            return;
        } else {
            return;
        }
    }

    public void e(com.hjq.window.n p1)
    {
        super.e(p1);
        int v1_1 = this.a;
        if (v1_1 != 0) {
            v1_1.cancel();
        }
        this.a = 0;
        return;
    }
}

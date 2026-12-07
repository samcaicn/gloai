package com.yunke.helper.ui;
 class WindowToast$4 extends android.os.CountDownTimer {
    final synthetic com.yunke.helper.ui.WindowToast a;

    WindowToast$4(com.yunke.helper.ui.WindowToast p1, long p2, long p4)
    {
        this.a = p1;
        super(p2, p4);
        return;
    }

    public void onFinish()
    {
        try {
            if ((com.yunke.helper.ui.WindowToast.d(this.a) == null) || (com.yunke.helper.ui.WindowToast.c(this.a) == null)) {
                if (com.yunke.helper.ui.WindowToast.d(this.a) != null) {
                    if (com.yunke.helper.ui.WindowToast.d(this.a).getVisibility() == 0) {
                        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_toast");
                    } else {
                    }
                }
            } else {
                com.yunke.helper.ui.WindowToast.d(this.a).setText(com.yunke.helper.ui.WindowToast.c(this.a));
            }
        } catch (Exception) {
        }
        return;
    }

    public void onTick(long p3)
    {
        if ((com.yunke.helper.ui.WindowToast.d(this.a) != null) && (com.yunke.helper.ui.WindowToast.d(this.a).getVisibility() == 0)) {
            String v3_2 = ((int) (p3 / 1000));
            if (v3_2 < 1) {
                v3_2 = 1;
            }
            android.widget.TextView v4_2 = com.yunke.helper.ui.WindowToast.d(this.a);
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append(com.yunke.helper.ui.WindowToast.c(this.a));
            v0_4.append("(");
            v0_4.append(v3_2);
            v0_4.append(")");
            v4_2.setText(v0_4.toString());
            return;
        } else {
            com.yunke.helper.ui.WindowToast.e(this.a);
            return;
        }
    }
}

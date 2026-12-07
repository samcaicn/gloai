package com.yunke.helper.dialog;
public final class AppVipToastDialog$startCountdown$1 extends android.os.CountDownTimer {
    final synthetic android.widget.TextView a;
    final synthetic com.yunke.helper.dialog.AppVipToastDialog b;

    AppVipToastDialog$startCountdown$1(android.widget.TextView p3, com.yunke.helper.dialog.AppVipToastDialog p4)
    {
        this.a = p3;
        this.b = p4;
        super(3000, 1000);
        return;
    }

    public void onFinish()
    {
        this.a.setEnabled(1);
        this.a.setText("已知晓");
        com.yunke.helper.dialog.AppVipToastDialog.X(this.b, 0);
        return;
    }

    public void onTick(long p4)
    {
        String v4_4 = ((p4 / ((long) 1000)) + 1);
        android.widget.TextView v0_3 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("已知晓 (");
        v1_1.append(v4_4);
        v1_1.append("s)");
        v0_3.setText(v1_1.toString());
        return;
    }
}

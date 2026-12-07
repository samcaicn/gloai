package com.yunke.login;
 class ChangeCompanyActivity$d extends android.os.CountDownTimer {
    final synthetic com.yunke.login.ChangeCompanyActivity a;

    ChangeCompanyActivity$d(com.yunke.login.ChangeCompanyActivity p1, long p2, long p4)
    {
        this.a = p1;
        super(p2, p4);
        return;
    }

    public void onFinish()
    {
        com.yunke.common.utils.g.a();
        this.a.h.g();
        this.a.k.setText("重新获取验证码!");
        return;
    }

    public void onTick(long p5)
    {
        android.widget.TextView v0_1 = this.a.k;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append((p5 / 1000));
        v1_1.append("s 重新获取");
        v0_1.setText(v1_1.toString());
        String v5_2 = this.a;
        if (v5_2.B == null) {
            v5_2.B = com.yunke.common.utils.g.d(v5_2.z);
            String v5_4 = this.a.B;
            if ((v5_4 != null) && (v5_4.length() == 6)) {
                String v5_6 = this.a;
                v5_6.h.setList(v5_6.B);
            }
        }
        return;
    }
}

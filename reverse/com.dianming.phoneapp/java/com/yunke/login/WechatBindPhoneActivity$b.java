package com.yunke.login;
 class WechatBindPhoneActivity$b extends android.os.CountDownTimer {
    final synthetic com.yunke.login.WechatBindPhoneActivity a;

    WechatBindPhoneActivity$b(com.yunke.login.WechatBindPhoneActivity p1, long p2, long p4)
    {
        this.a = p1;
        super(p2, p4);
        return;
    }

    public void onFinish()
    {
        com.yunke.login.WechatBindPhoneActivity.J(this.a).tvGetCode.setText("重新发送");
        com.yunke.login.WechatBindPhoneActivity.J(this.a).tvGetCode.setEnabled(1);
        com.yunke.login.WechatBindPhoneActivity.J(this.a).tvGetCode.setTextColor(android.graphics.Color.parseColor("#207DFF"));
        return;
    }

    public void onTick(long p5)
    {
        int v0_3 = com.yunke.login.WechatBindPhoneActivity.J(this.a).tvGetCode;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("重新发送(");
        v1_1.append((p5 / 1000));
        v1_1.append(")");
        v0_3.setText(v1_1.toString());
        com.yunke.login.WechatBindPhoneActivity.J(this.a).tvGetCode.setEnabled(0);
        com.yunke.login.WechatBindPhoneActivity.J(this.a).tvGetCode.setTextColor(this.a.getResources().getColor(com.yunke.login.R$color.text_999));
        return;
    }
}

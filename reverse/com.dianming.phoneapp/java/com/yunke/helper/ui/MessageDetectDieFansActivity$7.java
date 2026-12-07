package com.yunke.helper.ui;
 class MessageDetectDieFansActivity$7 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.MessageDetectDieFansActivity a;

    MessageDetectDieFansActivity$7(com.yunke.helper.ui.MessageDetectDieFansActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.MessageDetectDieFansActivity.Q(this.a).setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.MessageDetectDieFansActivity.V(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.MessageDetectDieFansActivity.Q(this.a).setText(String.format("从第%s个微信好友开始检测", new Object[] {Integer.valueOf(com.yunke.helper.ui.MessageDetectDieFansActivity.N(this.a))})));
        com.yunke.helper.ui.MessageDetectDieFansActivity v3_5 = this.a;
        com.yunke.helper.ui.MessageDetectDieFansActivity.W(v3_5, com.yunke.helper.ui.MessageDetectDieFansActivity.Q(v3_5));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.MessageDetectDieFansActivity.N(this.a) <= 1) {
            com.yunke.helper.ui.MessageDetectDieFansActivity.Q(this.a).setSelected(0);
            com.yunke.helper.ui.MessageDetectDieFansActivity.V(this.a, 1);
            com.yunke.helper.ui.MessageDetectDieFansActivity.Q(this.a).setText(String.format("从第%s个微信好友开始检测", new Object[] {Integer.valueOf(com.yunke.helper.ui.MessageDetectDieFansActivity.N(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.MessageDetectDieFansActivity.Q(this.a).setSelected(1);
            return;
        }
    }
}

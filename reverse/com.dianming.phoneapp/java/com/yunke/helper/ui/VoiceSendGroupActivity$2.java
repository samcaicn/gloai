package com.yunke.helper.ui;
 class VoiceSendGroupActivity$2 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.VoiceSendGroupActivity a;

    VoiceSendGroupActivity$2(com.yunke.helper.ui.VoiceSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.VoiceSendGroupActivity.W(this.a, p3);
        com.yunke.helper.ui.VoiceSendGroupActivity.K(this.a).setSelected(1);
        android.widget.TextView v0_4 = com.yunke.helper.ui.VoiceSendGroupActivity.K(this.a);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append("秒");
        v0_4.setText(v1_1.toString());
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.VoiceSendGroupActivity.W(this.a, "");
        com.yunke.helper.ui.VoiceSendGroupActivity.K(this.a).setSelected(0);
        com.yunke.helper.ui.VoiceSendGroupActivity.K(this.a).setText("无");
        return;
    }
}

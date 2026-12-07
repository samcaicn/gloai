package com.yunke.helper.ui;
 class MassSendFriendSettingActivity$9 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.MassSendFriendSettingActivity a;

    MassSendFriendSettingActivity$9(com.yunke.helper.ui.MassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v3_1 = Integer.parseInt(p3);
        String v1_4 = (10000 / com.yunke.helper.ui.MassSendFriendSettingActivity.N(this.a));
        if (v3_1 > v1_4) {
            android.widget.TextView v3_8 = new StringBuilder();
            v3_8.append("最大可设置");
            v3_8.append(v1_4);
            com.yunke.helper.util.f.a(v3_8.toString());
            v3_1 = v1_4;
        }
        com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).tvBatch.setText(String.valueOf(v3_1));
        com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).tvBatchText.setText(String.format("设置发送批数,目前共发送 %s 人", new Object[] {Integer.valueOf((Integer.parseInt(com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).tvBatch.getText().toString()) * com.yunke.helper.ui.MassSendFriendSettingActivity.N(this.a)))})));
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}

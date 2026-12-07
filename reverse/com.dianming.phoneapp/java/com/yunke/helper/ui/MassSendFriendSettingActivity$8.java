package com.yunke.helper.ui;
 class MassSendFriendSettingActivity$8 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.MassSendFriendSettingActivity a;

    MassSendFriendSettingActivity$8(com.yunke.helper.ui.MassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        String v3_1 = Integer.parseInt(p3);
        if (v3_1 > 500) {
            com.yunke.helper.util.f.a("最大可设置500");
            v3_1 = 500;
        }
        com.yunke.helper.ui.MassSendFriendSettingActivity.P(this.a, v3_1);
        com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).tvChangeText.setText(String.format("自动发送：系统会自动每次按%s人进行分批发送，发完一批自动执行下一批！", new Object[] {Integer.valueOf(com.yunke.helper.ui.MassSendFriendSettingActivity.N(this.a))})));
        String v3_9 = Integer.parseInt(com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).tvBatch.getText().toString());
        String v1_2 = (10000 / com.yunke.helper.ui.MassSendFriendSettingActivity.N(this.a));
        if (v3_9 > v1_2) {
            com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).tvBatch.setText(String.valueOf(v1_2));
            v3_9 = v1_2;
        }
        com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).tvBatchText.setText(String.format("设置发送批数,目前共发送 %s 人", new Object[] {Integer.valueOf((v3_9 * com.yunke.helper.ui.MassSendFriendSettingActivity.N(this.a)))})));
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}

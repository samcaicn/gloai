package com.yunke.helper.ui;
 class AutoVerifyFriendApplySettingActivity$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity b;

    AutoVerifyFriendApplySettingActivity$1(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(String p4)
    {
        try {
            int v4_2 = Math.min(Integer.parseInt(p4), this.a);
            ((android.widget.TextView) this.b.findViewById(2131365225)).setText(String.format("%s个", new Object[] {Integer.valueOf(v4_2)})));
            com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity.N(this.b, v4_2);
        } catch (Exception) {
        }
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}

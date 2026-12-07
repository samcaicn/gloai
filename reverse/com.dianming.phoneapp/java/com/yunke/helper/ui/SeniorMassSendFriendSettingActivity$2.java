package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$2 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity a;

    SeniorMassSendFriendSettingActivity$2(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        boolean v2_11 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).etVerify.getText().toString();
        if ((!android.text.TextUtils.isEmpty(v2_11)) && ((v2_11.contains("{备注}")) || (v2_11.contains("{特殊备注}")))) {
            return;
        } else {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNot.setSelected(0);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvLoveNot.setSelected(0);
            return;
        }
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}

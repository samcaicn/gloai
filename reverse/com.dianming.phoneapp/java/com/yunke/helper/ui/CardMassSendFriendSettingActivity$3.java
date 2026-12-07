package com.yunke.helper.ui;
 class CardMassSendFriendSettingActivity$3 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.CardMassSendFriendSettingActivity a;

    CardMassSendFriendSettingActivity$3(com.yunke.helper.ui.CardMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        boolean v2_8 = com.yunke.helper.ui.CardMassSendFriendSettingActivity.N(this.a).getText().toString();
        if ((!android.text.TextUtils.isEmpty(v2_8)) && ((v2_8.contains("{备注}")) || (v2_8.contains("{特殊备注}")))) {
            return;
        } else {
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.W(this.a).setSelected(0);
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.V(this.a).setSelected(0);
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

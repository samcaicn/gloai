package com.yunke.helper.ui.contacts;
 class GroupSettingNameActivity$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.contacts.GroupSettingNameActivity a;

    GroupSettingNameActivity$2(com.yunke.helper.ui.contacts.GroupSettingNameActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (com.yunke.helper.ui.contacts.GroupSettingNameActivity.L(this.a).isSelected()) {
            com.yunke.helper.ui.contacts.GroupSettingNameActivity v3_5 = new android.content.Intent();
            v3_5.putExtra("message", com.yunke.helper.ui.contacts.GroupSettingNameActivity.K(this.a).getText().toString());
            this.a.setResult(200, v3_5);
            this.a.finish();
        }
        return;
    }
}

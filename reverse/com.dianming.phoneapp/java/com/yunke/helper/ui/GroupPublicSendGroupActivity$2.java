package com.yunke.helper.ui;
 class GroupPublicSendGroupActivity$2 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.GroupPublicSendGroupActivity a;

    GroupPublicSendGroupActivity$2(com.yunke.helper.ui.GroupPublicSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).editText.setSelected(1);
        com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).editText.setText(p3);
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}

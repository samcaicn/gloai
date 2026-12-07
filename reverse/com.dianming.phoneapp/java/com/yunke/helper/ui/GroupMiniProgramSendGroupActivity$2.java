package com.yunke.helper.ui;
 class GroupMiniProgramSendGroupActivity$2 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.GroupMiniProgramSendGroupActivity a;

    GroupMiniProgramSendGroupActivity$2(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.helper.ui.GroupMiniProgramSendGroupActivity.M(this.a).editText.setSelected(1);
            com.yunke.helper.ui.GroupMiniProgramSendGroupActivity.M(this.a).editText.setText(String.valueOf(Integer.max(Integer.parseInt(p3), 2)));
        }
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}

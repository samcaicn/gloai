package com.yunke.helper.ui;
 class GroupMiniProgramActivity$2 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.GroupMiniProgramActivity a;

    GroupMiniProgramActivity$2(com.yunke.helper.ui.GroupMiniProgramActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.helper.ui.GroupMiniProgramActivity.M(this.a).setSelected(1);
            com.yunke.helper.ui.GroupMiniProgramActivity.M(this.a).setText(String.valueOf(Integer.max(Integer.parseInt(p3), 2)));
        }
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}

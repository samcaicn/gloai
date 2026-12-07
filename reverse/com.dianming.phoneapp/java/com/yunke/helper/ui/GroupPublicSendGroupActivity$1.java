package com.yunke.helper.ui;
 class GroupPublicSendGroupActivity$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.GroupPublicSendGroupActivity a;

    GroupPublicSendGroupActivity$1(com.yunke.helper.ui.GroupPublicSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        if (!"1".equals(p3)) {
            com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).textView26.setSelected(1);
        } else {
            com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).textView26.setSelected(0);
        }
        com.yunke.helper.ui.GroupPublicSendGroupActivity.P(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.GroupPublicSendGroupActivity.N(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.GroupPublicSendGroupActivity.N(this.a) <= 1) {
            com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).textView26.setSelected(0);
            com.yunke.helper.ui.GroupPublicSendGroupActivity.P(this.a, 1);
            com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.GroupPublicSendGroupActivity.N(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.GroupPublicSendGroupActivity.M(this.a).textView26.setSelected(1);
            return;
        }
    }
}

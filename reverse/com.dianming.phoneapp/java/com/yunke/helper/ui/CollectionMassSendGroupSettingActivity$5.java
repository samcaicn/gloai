package com.yunke.helper.ui;
 class CollectionMassSendGroupSettingActivity$5 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.CollectionMassSendGroupSettingActivity a;

    CollectionMassSendGroupSettingActivity$5(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView26.setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.P(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.N(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.N(this.a) <= 1) {
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView26.setSelected(0);
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.P(this.a, 1);
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.N(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView26.setSelected(1);
            return;
        }
    }
}

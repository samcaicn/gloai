package com.yunke.helper.ui;
 class MassSendGroupSettingActivity$PublishTopicAdapter$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter a;

    MassSendGroupSettingActivity$PublishTopicAdapter$2(com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p5)
    {
        if (com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter.b(this.a) != 0) {
            if (this.a.d.size() < 99) {
                com.hjq.permissions.g0.a0(this.a.f).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter$2$2(this));
                return;
            }
        } else {
            if (this.a.c.size() < 99) {
                com.hjq.permissions.g0.a0(this.a.f).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter$2$1(this));
                return;
            }
        }
        return;
    }
}

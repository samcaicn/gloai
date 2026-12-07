package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter a;

    SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p5)
    {
        if (com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter.c(this.a) != 0) {
            if (this.a.d.size() < 99) {
                com.hjq.permissions.g0.a0(this.a.f).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1$2(this));
                return;
            }
        } else {
            if (this.a.c.size() < 99) {
                com.hjq.permissions.g0.a0(this.a.f).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1$1(this));
                return;
            }
        }
        return;
    }
}

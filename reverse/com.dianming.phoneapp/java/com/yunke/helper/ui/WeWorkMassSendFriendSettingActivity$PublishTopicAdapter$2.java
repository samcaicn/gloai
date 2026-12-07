package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter a;

    WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p5)
    {
        if (com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter.b(this.a) != 0) {
            if (this.a.d.size() < 6) {
                com.hjq.permissions.g0.a0(this.a.f).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$2(this));
                return;
            }
        } else {
            if (this.a.c.size() < 9) {
                com.hjq.permissions.g0.a0(this.a.f).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$1(this));
                return;
            }
        }
        return;
    }
}

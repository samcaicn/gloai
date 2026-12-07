package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$1 implements android.view.View$OnClickListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter b;

    WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$1(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter.b(this.b) != 0) {
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.Q(this.b.f).remove(this.a);
            this.b.d.remove(this.a);
        } else {
            this.b.c.remove(this.a);
            this.b.f.P.remove(this.a);
        }
        this.b.notifyDataSetChanged();
        return;
    }
}

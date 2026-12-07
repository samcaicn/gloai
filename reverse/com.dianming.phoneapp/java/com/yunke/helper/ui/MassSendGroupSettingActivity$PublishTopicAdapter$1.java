package com.yunke.helper.ui;
 class MassSendGroupSettingActivity$PublishTopicAdapter$1 implements android.view.View$OnClickListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter b;

    MassSendGroupSettingActivity$PublishTopicAdapter$1(com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter.b(this.b) != 0) {
            this.b.d.remove(this.a);
            com.yunke.helper.ui.MassSendGroupSettingActivity.S(this.b.f).remove(this.a);
        } else {
            this.b.c.remove(this.a);
            com.yunke.helper.ui.MassSendGroupSettingActivity.O(this.b.f).remove(this.a);
        }
        this.b.notifyDataSetChanged();
        this.b.c.size();
        return;
    }
}

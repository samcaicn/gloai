package com.yunke.helper.ui;
 class MassSendFriendSettingActivity$2 implements android.widget.CompoundButton$OnCheckedChangeListener {
    final synthetic com.yunke.helper.ui.MassSendFriendSettingActivity a;

    MassSendFriendSettingActivity$2(com.yunke.helper.ui.MassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onCheckedChanged(android.widget.CompoundButton p4, boolean p5)
    {
        int v2;
        com.yunke.helper.ui.databinding.ActivityMassSendFriendSettingBinding vtmp1 = com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a);
        int v0 = 8;
        if (!p5) {
            v2 = 8;
        } else {
            v2 = 0;
        }
        vtmp1.llBatch.setVisibility(v2);
        com.yunke.helper.ui.databinding.ActivityMassSendFriendSettingBinding vtmp2 = com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a);
        if (!p5) {
            v0 = 0;
        }
        vtmp2.llCount.setVisibility(v0);
        return;
    }
}

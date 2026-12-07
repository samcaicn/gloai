package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$15 implements com.yunke.service.FilesCopyCallBack {
    final synthetic String a;
    final synthetic String b;
    final synthetic java.util.List c;
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity d;

    SeniorMassSendFriendSettingActivity$15(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1, String p2, String p3, java.util.List p4)
    {
        this.d = p1;
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b()
    {
        int v2_14;
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity v1_0 = this.d;
        String v4 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.Z(v1_0);
        String v5 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.a0(this.d, this.a);
        int v6 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.b0(this.d);
        String v7 = this.a;
        int v8 = Integer.parseInt(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.d).editText.getText().toString());
        int v9 = 0;
        if (!"图片".equals(this.b)) {
            if (com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.R(this.d).size() <= 0) {
                v2_14 = 0;
            } else {
                v2_14 = 0;
                v9 = 1;
            }
        } else {
            if (com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.O(this.d).size() <= 0) {
            }
        }
        int v3_4;
        String v10_1 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.Y(this.d, this.a);
        boolean v11_2 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.d).switch5.isChecked();
        String v12_5 = this.b;
        if (!"图片".equals(v12_5)) {
            v3_4 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.R(this.d);
        } else {
            v3_4 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.O(this.d);
        }
        int v3_6 = v3_4.size();
        if ((com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.T(this.d) != 4) || (android.text.TextUtils.isEmpty(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.S(this.d)))) {
            int v15_1 = v2_14;
        } else {
            v15_1 = 1;
        }
        if (com.yunke.helper.task.m4.B4(v1_0, 0, 0, v4, v5, v6, v7, v8, v9, v10_1, v11_2, v12_5, v3_6, 1, v15_1, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.N(this.d), this.c)) {
            this.d.finish();
        }
        return;
    }
}

package com.yunke.helper.ui;
 class MassSendGroupSettingActivity$9 implements com.yunke.service.FilesCopyCallBack {
    final synthetic String a;
    final synthetic String b;
    final synthetic java.util.List c;
    final synthetic com.yunke.helper.ui.MassSendGroupSettingActivity d;

    MassSendGroupSettingActivity$9(com.yunke.helper.ui.MassSendGroupSettingActivity p1, String p2, String p3, java.util.List p4)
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
        String v2_9;
        int v0_0 = this.d;
        int v1_4 = com.yunke.helper.ui.MassSendGroupSettingActivity.M(v0_0).etVerify.getText().toString();
        if (!"0".equals(this.a)) {
            String v2_5;
            if (!"1".equals(this.a)) {
                v2_5 = com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.d).textView31;
            } else {
                v2_5 = com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.d).textView32;
            }
            v2_9 = v2_5.getText().toString();
        } else {
            v2_9 = "";
        }
        int v5_8;
        String v3_1 = this.a;
        int v4_5 = Integer.parseInt(com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.d).editText.getText().toString());
        if (!"图片".equals(this.b)) {
            if (com.yunke.helper.ui.MassSendGroupSettingActivity.S(this.d).size() <= 0) {
                v5_8 = 0;
            } else {
                v5_8 = 1;
            }
        } else {
            if (com.yunke.helper.ui.MassSendGroupSettingActivity.O(this.d).size() <= 0) {
            }
        }
        String v8_6;
        if ("从第1个微信群组开始群发".equals(com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.d).textView26.getText().toString())) {
            v8_6 = 0;
        } else {
            v8_6 = (com.yunke.helper.ui.MassSendGroupSettingActivity.P(this.d) - 1);
        }
        int v10_4;
        int v9_5 = com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.d).switch5.isChecked();
        int v6_1 = v8_6;
        String v8_9 = this.b;
        if (!"图片".equals(v8_9)) {
            v10_4 = com.yunke.helper.ui.MassSendGroupSettingActivity.S(this.d);
        } else {
            v10_4 = com.yunke.helper.ui.MassSendGroupSettingActivity.O(this.d);
        }
        int v10_6 = v10_4.size();
        if ((com.yunke.helper.ui.MassSendGroupSettingActivity.U(this.d) != 4) || (android.text.TextUtils.isEmpty(com.yunke.helper.ui.MassSendGroupSettingActivity.T(this.d)))) {
            int v11_5 = 0;
        } else {
            v11_5 = 1;
        }
        if (com.yunke.helper.task.m4.U3(v0_0, v1_4, v2_9, v3_1, v4_5, v5_8, v6_1, v9_5, v8_9, v10_6, 1, v11_5, this.c)) {
            if ((!com.yunke.common.utils.b0.n()) && (com.yunke.helper.ui.MassSendGroupSettingActivity.R(this.d) == 1)) {
                com.yunke.helper.task.data.b0.b(5, com.yunke.helper.ui.MassSendGroupSettingActivity.N(this.d));
            }
            this.d.finish();
        }
        return;
    }
}

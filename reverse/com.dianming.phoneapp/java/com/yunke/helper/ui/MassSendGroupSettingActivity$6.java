package com.yunke.helper.ui;
 class MassSendGroupSettingActivity$6 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic String a;
    final synthetic com.yunke.helper.ui.MassSendGroupSettingActivity b;

    MassSendGroupSettingActivity$6(com.yunke.helper.ui.MassSendGroupSettingActivity p1, String p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p12)
    {
        int v12_8;
        com.yunke.helper.ui.MassSendGroupSettingActivity v1 = this.b;
        java.util.LinkedHashMap v5 = com.yunke.helper.ui.MassSendGroupSettingActivity.Q(v1);
        if (!"0".equals(this.a)) {
            int v12_4;
            if (!"1".equals(this.a)) {
                v12_4 = com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.b).textView31;
            } else {
                v12_4 = com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.b).textView32;
            }
            v12_8 = v12_4.getText().toString();
        } else {
            v12_8 = "";
        }
        int v12_21;
        boolean v6 = v12_8;
        String v7 = this.a;
        int v8 = Integer.parseInt(com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.b).editText.getText().toString());
        if ("从第1个微信群组开始群发".equals(com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.b).textView26.getText().toString())) {
            v12_21 = 0;
        } else {
            v12_21 = (com.yunke.helper.ui.MassSendGroupSettingActivity.P(this.b) - 1);
        }
        new com.yunke.material.ui.a(v1, com.yunke.material.ui.a$a.b, 0, 0, v5, v6, v7, v8, v12_21, "");
        return;
    }
}

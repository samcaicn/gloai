package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$7 extends java.lang.Thread {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity a;

    WeWorkMassSendFriendSettingActivity$7(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        try {
            if (!new java.io.File(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.L(this.a)).exists()) {
                new java.io.File(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.L(this.a)).mkdirs();
            }
        } catch (java.io.IOException) {
            this.a.runOnUiThread(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$7$1(this));
            return;
        }
        java.util.Iterator v0_3 = new java.util.ArrayList();
        String v1_4 = this.a.Q.iterator();
        while (v1_4.hasNext()) {
            java.util.ArrayList v2_4 = ((String) v1_4.next());
            if (new java.io.File(v2_4).length() != 0) {
                v0_3.add(v2_4);
            } else {
                String v3_5 = new StringBuilder();
                v3_5.append(v2_4);
                v3_5.append(".jpg");
                String v3_6 = v3_5.toString();
                k3.b.j(v2_4, v3_6);
                v0_3.add(v3_6);
            }
        }
        this.a.Q.clear();
        this.a.Q.addAll(v0_3);
        java.util.Iterator v0_10 = top.zibin.luban.f.n(this.a).q(this.a.Q).w(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.L(this.a)).k().iterator();
        while (v0_10.hasNext()) {
            this.a.P.add(((java.io.File) v0_10.next()).getAbsolutePath());
        }
        this.a.runOnUiThread(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$7$1(this));
        return;
    }
}

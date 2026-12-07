package com.yunke.helper.ui;
 class RGXTestActivity$4 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.RGXTestActivity a;

    RGXTestActivity$4(com.yunke.helper.ui.RGXTestActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        try {
            com.yunke.helper.ui.RGXTestActivity.M(this.a, "开始清除补丁");
            com.yunke.helper.rgx.TinkerManager.getInstance().cleanPatch(this.a);
            android.widget.Toast.makeText(this.a, "补丁已清除，重启应用后生效", 0).show();
            com.yunke.helper.ui.RGXTestActivity.M(this.a, "补丁已清除，重启应用后生效");
            com.yunke.helper.ui.RGXTestActivity.P(this.a);
            return;
        } catch (String v3_2) {
            com.yunke.helper.ui.RGXTestActivity v0_4 = new StringBuilder();
            v0_4.append("清除补丁时发生异常: ");
            v0_4.append(v3_2.getMessage());
            String v3_4 = v0_4.toString();
            android.widget.Toast.makeText(this.a, v3_4, 1).show();
            com.yunke.helper.ui.RGXTestActivity.L(this.a, v3_4);
            return;
        }
    }
}

package com.yunke.helper.ui;
 class RGXTestActivity$3 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.RGXTestActivity a;

    RGXTestActivity$3(com.yunke.helper.ui.RGXTestActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p5)
    {
        if (com.yunke.helper.ui.RGXTestActivity.K(this.a)) {
            String v0_3 = com.yunke.helper.ui.RGXTestActivity.J(this.a).getText().toString().trim();
            if (!v0_3.isEmpty()) {
                if (new java.io.File(v0_3).exists()) {
                    com.yunke.helper.rgx.TinkerManager v5_1 = this.a;
                    com.yunke.helper.ui.RGXTestActivity v1_1 = new StringBuilder();
                    v1_1.append("开始加载补丁: ");
                    v1_1.append(v0_3);
                    com.yunke.helper.ui.RGXTestActivity.M(v5_1, v1_1.toString());
                    com.yunke.helper.rgx.TinkerManager.getInstance().loadPatch(this.a, v0_3);
                    return;
                } else {
                    String v2_5 = this.a;
                    String v3_1 = new StringBuilder();
                    v3_1.append("补丁文件不存在: ");
                    v3_1.append(v0_3);
                    android.widget.Toast.makeText(v2_5, v3_1.toString(), 0).show();
                    com.yunke.helper.ui.RGXTestActivity v1_6 = this.a;
                    String v2_7 = new StringBuilder();
                    v2_7.append("补丁文件不存在: ");
                    v2_7.append(v0_3);
                    com.yunke.helper.ui.RGXTestActivity.L(v1_6, v2_7.toString());
                    return;
                }
            } else {
                android.widget.Toast.makeText(this.a, "请输入补丁包路径", 0).show();
                com.yunke.helper.ui.RGXTestActivity.L(this.a, "补丁路径为空");
                return;
            }
        } else {
            com.yunke.helper.ui.RGXTestActivity.N(this.a);
            android.widget.Toast.makeText(this.a, "请先授予存储权限", 0).show();
            com.yunke.helper.ui.RGXTestActivity.L(this.a, "需要存储权限才能加载补丁");
            return;
        }
    }
}

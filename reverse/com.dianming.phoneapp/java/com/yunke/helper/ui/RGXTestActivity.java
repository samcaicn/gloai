package com.yunke.helper.ui;
public class RGXTestActivity extends androidx.appcompat.app.AppCompatActivity {
    private static final String i = "TinkerSplash";
    private static final int j = 1001;
    private android.widget.EditText a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.Button e;
    private android.widget.Button f;
    private android.widget.Button g;
    private StringBuilder h;

    public RGXTestActivity()
    {
        this.h = new StringBuilder();
        return;
    }

    static bridge synthetic android.widget.EditText J(com.yunke.helper.ui.RGXTestActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic boolean K(com.yunke.helper.ui.RGXTestActivity p0)
    {
        return p0.R();
    }

    static bridge synthetic void L(com.yunke.helper.ui.RGXTestActivity p0, String p1)
    {
        p0.T(p1);
        return;
    }

    static bridge synthetic void M(com.yunke.helper.ui.RGXTestActivity p0, String p1)
    {
        p0.U(p1);
        return;
    }

    static bridge synthetic void N(com.yunke.helper.ui.RGXTestActivity p0)
    {
        p0.W();
        return;
    }

    static bridge synthetic void O(com.yunke.helper.ui.RGXTestActivity p0)
    {
        p0.X();
        return;
    }

    static bridge synthetic void P(com.yunke.helper.ui.RGXTestActivity p0)
    {
        p0.b0();
        return;
    }

    private void Q()
    {
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Tinker诊断信息:\n");
        String v2_2 = com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled();
        v1_1.append("- Tinker已安装: ");
        v1_1.append(v2_2);
        v1_1.append("\n");
        if (v2_2 != null) {
            String v2_0 = com.tencent.tinker.lib.tinker.Tinker.with(this);
            long v3_0 = v2_0.isTinkerLoaded();
            v1_1.append("- Tinker已加载补丁: ");
            v1_1.append(v3_0);
            v1_1.append("\n");
            long v3_2 = new java.io.File(this.getFilesDir(), "patch");
            java.io.File v4_3 = new java.io.File(v3_2, "patch.apk");
            v1_1.append("- 补丁目录存在: ");
            v1_1.append(v3_2.exists());
            v1_1.append("\n");
            v1_1.append("- 补丁文件存在: ");
            v1_1.append(v4_3.exists());
            v1_1.append("\n");
            if (v4_3.exists()) {
                v1_1.append("- 补丁文件大小: ");
                v1_1.append(v4_3.length());
                v1_1.append(" 字节\n");
            }
            if (v2_0.getTinkerLoadResultIfPresent() == null) {
                v1_1.append("- 补丁加载结果: 不存在\n");
            } else {
                v1_1.append("- 补丁加载结果: 存在\n");
            }
        }
        String v0_7 = this.d;
        if (v0_7 == null) {
            return;
        } else {
            if (v0_7.getText().toString().contains("Tinker诊断信息:")) {
                this.h = new StringBuilder();
                this.a0();
            }
            this.U(v1_1.toString());
            return;
        }
    }

    private boolean R()
    {
        if ((androidx.core.content.ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) || (androidx.core.content.ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private void S()
    {
        this.a = ((android.widget.EditText) this.findViewById(2131363096));
        this.b = ((android.widget.TextView) this.findViewById(2131365672));
        this.c = ((android.widget.TextView) this.findViewById(2131365051));
        this.d = ((android.widget.TextView) this.findViewById(2131365319));
        this.e = ((android.widget.Button) this.findViewById(2131361988));
        this.f = ((android.widget.Button) this.findViewById(2131361975));
        this.g = ((android.widget.Button) this.findViewById(2131361996));
        android.widget.Button v0_18 = this.d;
        if (v0_18 != null) {
            v0_18.setMovementMethod(new android.text.method.ScrollingMovementMethod());
        }
        android.widget.Button v0_21 = ((android.widget.Button) this.findViewById(2131361952));
        v0_21.setText("热更新加载成功111");
        v0_21.setOnClickListener(new com.yunke.helper.ui.RGXTestActivity$1(this));
        this.g.setText("重启应用111");
        this.g.setOnClickListener(new com.yunke.helper.ui.RGXTestActivity$2(this));
        return;
    }

    private void T(String p3)
    {
        StringBuilder v0 = this.h;
        v0.append("[ERROR] ");
        v0.append(p3);
        v0.append("\n");
        this.a0();
        return;
    }

    private void U(String p3)
    {
        StringBuilder v0 = this.h;
        v0.append("[INFO] ");
        v0.append(p3);
        v0.append("\n");
        this.a0();
        return;
    }

    private void V()
    {
        return;
    }

    private void W()
    {
        if (!this.R()) {
            androidx.core.app.ActivityCompat.requestPermissions(this, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}), 1001);
        }
        return;
    }

    private void X()
    {
        try {
            this.U("正在强制重启应用...");
            com.yunke.helper.rgx.TinkerManager.getInstance().forceRestartApp(this);
            android.widget.Toast.makeText(this, "正在重启应用以应用补丁...", 1).show();
            return;
        } catch (String v0_1) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("重启应用时出错: ");
            v1_1.append(v0_1.getMessage());
            this.T(v1_1.toString());
            return;
        }
    }

    private void Y()
    {
        try {
            String v0_1 = new StringBuilder();
            v0_1.append("应用信息：\n包名：");
            v0_1.append(this.getPackageName());
            v0_1.append("\n版本：");
            v0_1.append(this.getPackageManager().getPackageInfo(this.getPackageName(), 0).versionName);
            v0_1.append("\nAndroid版本：");
            v0_1.append(android.os.Build$VERSION.RELEASE);
            v0_1.append("\nSDK版本：");
            v0_1.append(android.os.Build$VERSION.SDK_INT);
            v0_1.append("\n设备型号：");
            v0_1.append(android.os.Build.MODEL);
            this.c.setText(v0_1.toString());
            return;
        } catch (String v0_3) {
            StringBuilder v1_11 = this.c;
            String v2_2 = new StringBuilder();
            v2_2.append("获取应用信息失败: ");
            v2_2.append(v0_3.getMessage());
            v1_11.setText(v2_2.toString());
            StringBuilder v1_13 = new StringBuilder();
            v1_13.append("获取应用信息失败: ");
            v1_13.append(v0_3.getMessage());
            this.T(v1_13.toString());
            return;
        }
    }

    private void Z()
    {
        this.e.setOnClickListener(new com.yunke.helper.ui.RGXTestActivity$3(this));
        this.f.setOnClickListener(new com.yunke.helper.ui.RGXTestActivity$4(this));
        return;
    }

    private void a0()
    {
        android.widget.TextView v0 = this.d;
        if (v0 != null) {
            String v1_2 = new StringBuilder();
            v1_2.append("错误日志:\n");
            v1_2.append(this.h.toString());
            v0.setText(v1_2.toString());
        }
        return;
    }

    private void b0()
    {
        try {
            String v0_3 = com.yunke.helper.rgx.TinkerManager.getInstance().getPatchInfo(this);
            StringBuilder v1_3 = this.b;
            String v2_5 = new StringBuilder();
            v2_5.append("补丁状态：");
            v2_5.append(v0_3);
            v1_3.setText(v2_5.toString());
            this.Q();
            return;
        } catch (String v0_2) {
            StringBuilder v1_0 = this.b;
            String v2_1 = new StringBuilder();
            v2_1.append("补丁状态：获取失败 - ");
            v2_1.append(v0_2.getMessage());
            v1_0.setText(v2_1.toString());
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("获取补丁状态失败: ");
            v1_2.append(v0_2.getMessage());
            this.T(v1_2.toString());
            return;
        }
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(this.setContentId());
        this.S();
        this.Z();
        this.b0();
        this.Y();
        this.W();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onRequestPermissionsResult(int p3, String[] p4, int[] p5)
    {
        super.onRequestPermissionsResult(p3, p4, p5);
        if (p3 == 1001) {
            int v0 = 0;
            while (v0 < p5.length) {
                if (p5[v0] == 0) {
                    v0++;
                } else {
                    android.widget.Toast.makeText(this, "需要存储权限才能加载补丁文件", 0).show();
                    this.T("存储权限被拒绝");
                    return;
                }
            }
            android.widget.Toast.makeText(this, "存储权限已授予", 0).show();
            this.U("存储权限已授予");
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.b0();
        return;
    }

    int setContentId()
    {
        return 2131558652;
    }
}

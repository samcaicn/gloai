package com.yunke.helper.ui.materialHome.frag;
public final class LReadingDownActivity extends com.yunke.helper.ui.base.BaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityLangReadDownBinding a;
    private boolean b;
    private final String c;
    private final String d;
    private final int e;

    static LReadingDownActivity()
    {
        return;
    }

    public LReadingDownActivity()
    {
        this.c = "com.dianming.phoneapp";
        this.d = "https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-video/%E7%81%B5%E8%BE%85%E6%95%99%E7%A8%8B%E8%A7%86%E9%A2%91.mp4";
        this.e = 1002;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.frag.LReadingDownActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.frag.LReadingDownActivity.P(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.frag.LReadingDownActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.frag.LReadingDownActivity.T(p0, p1);
        return;
    }

    private final void L(java.io.InputStream p4, java.io.File p5)
    {
        java.io.FileOutputStream v0_1 = new java.io.FileOutputStream(p5);
        Throwable v5_3 = new byte[1024];
        while(true) {
            int v1 = p4.read(v5_3);
            if (v1 <= 0) {
                break;
            }
            v0_1.write(v5_3, 0, v1);
        }
        v0_1.flush();
        kotlin.io.CloseableKt.closeFinally(v0_1, 0);
        return;
    }

    private final void M()
    {
        try {
            int v1_2 = this.getAssets().open("lingfu.apk");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "assets.open(\"lingfu.apk\")");
            java.io.File v2_0 = new java.io.File(this.getExternalFilesDir(0), "lingfu.apk");
            this.L(v1_2, v2_0);
            v1_2.close();
            this.Q(v2_0);
            return;
        } catch (Exception) {
            android.widget.Toast.makeText(this, "Failed to extract APK", 0).show();
            return;
        }
    }

    private static final void P(com.yunke.helper.ui.materialHome.frag.LReadingDownActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (!p3.b) {
            if (p3.getPackageManager().canRequestPackageInstalls()) {
                p3.M();
                return;
            } else {
                int v0_0 = p3.c;
                String v1_1 = new StringBuilder();
                v1_1.append("package:");
                v1_1.append(v0_0);
                p3.startActivityForResult(new android.content.Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", android.net.Uri.parse(v1_1.toString())), p3.e);
                void v3_2 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.W("请将该应用的安装其他应用权限开启", v3_2);
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.frag.LReadingDownActivity.V(p3, p3.c, 0, 2, 0);
            return;
        }
    }

    private final void Q(java.io.File p3)
    {
        android.content.Intent v0_0 = this.getPackageName();
        String v1_3 = new StringBuilder();
        v1_3.append(v0_0);
        v1_3.append(".fileProvider");
        int v3_1 = androidx.core.content.FileProvider.getUriForFile(this, v1_3.toString(), p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getUriForFile(this, \"$pa…e.fileProvider\", apkFile)");
        android.content.Intent v0_3 = new android.content.Intent("android.intent.action.VIEW");
        v0_3.setDataAndType(v3_1, "application/vnd.android.package-archive");
        v0_3.addFlags(1);
        this.startActivity(v0_3);
        return;
    }

    private final boolean R(String p3)
    {
        android.content.pm.PackageManager v0 = this.getPackageManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "packageManager");
        try {
            v0.getPackageInfo(p3, 1);
            return 1;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    private static final void T(com.yunke.helper.ui.materialHome.frag.LReadingDownActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent();
        v3_2.putExtra("url", p2.d);
        v3_2.setClass(p2, com.yunke.material.PlayVideoActivity);
        p2.startActivity(v3_2);
        return;
    }

    private final void U(String p7, String p8)
    {
        try {
            int v2_6 = new StringBuilder();
            v2_6.append(p7);
            v2_6.append(".");
            v2_6.append(p8);
            String v1_1 = new android.content.ComponentName(p7, v2_6.toString());
            StringBuilder v8_3 = new android.content.Intent().setComponent(v1_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "Intent().setComponent(componentName)");
            v8_3.addFlags(268435456);
            android.widget.Toast v7_2 = this.getPackageManager().getPackageInfo(p7, 1).activities;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "activities");
            int v3_1 = 0;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            android.widget.Toast.makeText(this, "应用未安装", 0).show();
            return;
        }
        while (v3_1 < v7_2.length) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2[v3_1].name, v1_1.getClassName())) {
                v3_1++;
            } else {
                this.startActivity(v8_3);
                return;
            }
        }
        android.widget.Toast.makeText(this, "指定的 Activity 不存在", 0).show();
        return;
    }

    static synthetic void V(com.yunke.helper.ui.materialHome.frag.LReadingDownActivity p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "MainActivity";
        }
        p0.U(p1, p2);
        return;
    }

    private final void initView()
    {
        com.lihang.ShadowLayout v0_0 = this.a;
        com.yunke.helper.ui.materialHome.frag.l v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.frag.LReadingDownActivity$initView$1(this));
        com.lihang.ShadowLayout v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slConsumePower.setOnClickListener(new com.yunke.helper.ui.materialHome.frag.l(this));
        return;
    }

    private final void refresh()
    {
        try {
            this.b = this.R(this.c);
            android.widget.ImageView v0_5 = this.a;
            int v1_0 = 0;
        } catch (Exception) {
            return;
        }
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        String v3_1;
        if (!this.b) {
            v3_1 = "安装";
        } else {
            v3_1 = "检查";
        }
        v0_5.open.setText(v3_1);
        android.widget.ImageView v0_2 = this.a;
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_2;
        if (!this.b) {
            v1_2 = 2131232114;
        } else {
            v1_2 = 2131232115;
        }
        v1_0.iv001.setImageResource(v1_2);
        return;
    }

    public final String N()
    {
        return this.c;
    }

    public final String O()
    {
        return this.d;
    }

    public final boolean S()
    {
        return this.b;
    }

    public final void W(boolean p1)
    {
        this.b = p1;
        return;
    }

    protected void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        com.yunke.util.LogUtils.a.c("------000onActivityResult");
        if ((p2 == this.e) && (p3 == -1)) {
            this.M();
        }
        return;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        android.widget.TextView v3_3 = this.getWindow();
        v3_3.clearFlags(67108864);
        v3_3.getDecorView().setSystemUiVisibility(9472);
        v3_3.addFlags(-2147483648);
        v3_3.setStatusBarColor(0);
        android.widget.TextView v3_2 = com.yunke.helper.ui.databinding.ActivityLangReadDownBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "inflate(LayoutInflater.from(this))");
        this.a = v3_2;
        com.yunke.helper.ui.materialHome.frag.k v0_2 = 0;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        this.setContentView(v3_2.getRoot());
        this.initView();
        android.widget.TextView v3_5 = this.a;
        if (v3_5 != null) {
            v0_2 = v3_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_2.tvJc.setOnClickListener(new com.yunke.helper.ui.materialHome.frag.k(this));
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.refresh();
        return;
    }
}

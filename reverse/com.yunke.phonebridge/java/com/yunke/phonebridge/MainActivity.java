package com.yunke.phonebridge;
public class MainActivity extends e.h {
    public static boolean J = False;
    public static final android.net.Uri K;
    public android.widget.ProgressBar E;
    public android.widget.ProgressBar F;
    public boolean G;
    public final X1.f H;
    public final X1.f I;

    static MainActivity()
    {
        com.yunke.phonebridge.MainActivity.K = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
        return;
    }

    public MainActivity()
    {
        this.G = 1;
        this.H = new X1.f(this, 0);
        this.I = new X1.f(this, 1);
        return;
    }

    public final void onActivityResult(int p3, int p4, android.content.Intent p5)
    {
        super.onActivityResult(p3, p4, p5);
        if ((p3 != 1002) || (p4 != -1)) {
            if (p3 == 1003) {
                if (!android.provider.Settings.canDrawOverlays(this)) {
                    q0.j.g("PhoneAudioMainActivity", "Overlay permission denied");
                } else {
                    this.startService(new android.content.Intent(this, com.yunke.phonebridge.service.FloatingWindowService));
                    return;
                }
            }
        } else {
            if (p5 != null) {
                b0.b v3_4 = p5.getData();
                if (v3_4 != null) {
                    android.content.Intent v4_3 = new StringBuilder("Selected file: ");
                    v4_3.append(v3_4.toString());
                    q0.j.m("PhoneAudioMainActivity", v4_3.toString());
                    android.content.Intent v4_6 = new android.content.Intent("com.yunke.phonebridge.PLAY_WAV");
                    v4_6.putExtra("fileUri", v3_4);
                    b0.b.a(com.yunke.phonebridge.PhoneBridgeApp.i).c(v4_6);
                    return;
                }
            }
        }
        return;
    }

    public final void onCreate(android.os.Bundle p18)
    {
        android.view.View v0_34;
        super.onCreate(p18);
        android.view.View v0_36 = androidx.activity.B.h;
        long v4_6 = new androidx.activity.C(0, 0, v0_36);
        android.widget.TextView v6_0 = new androidx.activity.C(androidx.activity.m.a, androidx.activity.m.b, v0_36);
        android.widget.TextView v7_4 = this.getWindow().getDecorView();
        z2.e.d("window.decorView", v7_4);
        android.widget.TextView v3_2 = v7_4.getResources();
        z2.e.d("view.resources", v3_2);
        int v8_5 = ((Boolean) v0_36.invoke(v3_2)).booleanValue();
        android.widget.TextView v3_5 = v7_4.getResources();
        z2.e.d("view.resources", v3_5);
        boolean v9_17 = ((Boolean) v0_36.invoke(v3_5)).booleanValue();
        if (android.os.Build$VERSION.SDK_INT < 29) {
            v0_34 = new androidx.activity.n();
        } else {
            v0_34 = new androidx.activity.o();
        }
        android.widget.TextView v3_7 = v0_34;
        String v5_5 = v6_0;
        android.widget.TextView v6_30 = this.getWindow();
        z2.e.d("window", v6_30);
        v3_7.a(v4_6, v5_5, v6_30, v7_4, v8_5, v9_17);
        this.setContentView(2131427356);
        K.G.u(this.findViewById(2131231001), new K.h(3));
        if (!com.yunke.phonebridge.MainActivity.J) {
            this.stopService(new android.content.Intent(this, com.yunke.phonebridge.PhoneAudioService));
            z0.b.m("PhoneAudioMainActivity").b().z(2, "停止原来的无权限服务,启动新服务");
            android.widget.TextView v3_16 = new android.content.Intent(this, com.yunke.phonebridge.PhoneAudioService);
            v3_16.setAction("android.intent.action.FOREGROUND_SERVICE_MICROPHONE");
            this.startForegroundService(v3_16);
            com.yunke.phonebridge.MainActivity.J = 1;
            z0.b.m("PhoneAudioMainActivity").b().z(2, "=========现在开始正常录音=========");
        }
        android.widget.TextView v3_20 = ((android.widget.TextView) this.findViewById(2131231001));
        v3_20.setText("PhoneBridge V2.2.4");
        this.E = ((android.widget.ProgressBar) this.findViewById(2131230979));
        this.F = ((android.widget.ProgressBar) this.findViewById(2131231098));
        b0.b.a(com.yunke.phonebridge.PhoneBridgeApp.i).b(this.H, new android.content.IntentFilter("com.yunke.phonebridge.SERVICE_STATUS"));
        b0.b.a(com.yunke.phonebridge.PhoneBridgeApp.i).b(this.I, new android.content.IntentFilter("com.yunke.phonebridge.VOLUME_UPDATE"));
        try {
            android.widget.TextView v7_3 = new java.io.File(android.os.Environment.getExternalStorageDirectory().getAbsolutePath(), ".yunke_log/enableAI");
        } catch (android.view.View v0_9) {
            q0.j.h("PhoneAudioMainActivity", "检查enableAI文件夹时出错", v0_9);
            q0.j.f("PhoneAudioMainActivity", "未找到enableAI文件夹，不启动悬浮窗服务");
            android.view.View v0_21 = ((android.widget.TextView) this.findViewById(2131231116));
            if (D2.d.a(com.yunke.phonebridge.PhoneBridgeApp.i, "android.permission.RECORD_AUDIO") == 0) {
                q0.j.m("PhoneAudioMainActivity", "RECORD_AUDIO permission");
                v0_21.setText("权限3:通过");
                v0_21.setTextColor(-16711936);
                this.u();
            } else {
                q0.j.g("PhoneAudioMainActivity", "No RECORD_AUDIO permission");
                v0_21.setText("权限3:不通过");
                v0_21.setTextColor(-65536);
                this.requestPermissions(new String[] {"android.permission.RECORD_AUDIO"}), 1001);
            }
            android.widget.TextView v6_29 = ((android.widget.TextView) this.findViewById(2131231114));
            if (D2.d.a(com.yunke.phonebridge.PhoneBridgeApp.i, "android.permission.CAPTURE_AUDIO_OUTPUT") == 0) {
                q0.j.m("PhoneAudioMainActivity", "CAPTURE_AUDIO_OUTPUT permission");
                v6_29.setText("权限1:通过");
                v6_29.setTextColor(-16711936);
            } else {
                q0.j.g("PhoneAudioMainActivity", "No CAPTURE_AUDIO_OUTPUT permission");
                v6_29.setText("权限1:不通过");
                v6_29.setTextColor(-65536);
            }
            android.widget.TextView v7_19 = ((android.widget.TextView) this.findViewById(2131231115));
            if (D2.d.a(com.yunke.phonebridge.PhoneBridgeApp.i, "android.permission.MODIFY_PHONE_STATE") == 0) {
                q0.j.m("PhoneAudioMainActivity", "MODIFY_PHONE_STATE permission");
                v7_19.setText("权限2:通过");
                v7_19.setTextColor(-16711936);
            } else {
                q0.j.g("PhoneAudioMainActivity", "No MODIFY_PHONE_STATE permission");
                v7_19.setText("权限2:不通过");
                v7_19.setTextColor(-65536);
            }
            if (com.yunke.phonebridge.PhoneAudioService.F.isEmpty()) {
                q0.j.g("PhoneAudioMainActivity", "服务未绑定");
                String v10_11 = ((android.widget.TextView) this.findViewById(2131231166));
                v10_11.setText("服务状态:未绑定");
                v10_11.setTextColor(-65536);
            } else {
                q0.j.m("PhoneAudioMainActivity", "服务已绑定");
                int v8_8 = ((android.widget.TextView) this.findViewById(2131231166));
                v8_8.setText("服务状态:已绑定");
                v8_8.setTextColor(-16711936);
            }
            String v10_14 = ((android.widget.TextView) this.findViewById(2131231119));
            com.yunke.phonebridge.hotupdate.PluginManager v12_1 = com.yunke.phonebridge.hotupdate.PluginManager.getInstance();
            StringBuilder v13_1 = new StringBuilder("Host版本: ");
            v13_1.append(v12_1.getHostVersionStr());
            v13_1.append(" (");
            v13_1.append(v12_1.getHostVersionCode());
            v13_1.append(")\n");
            if (v12_1.getPluginVersionCode() > 0) {
                v13_1.append("插件版本: ");
                v13_1.append(v12_1.getPluginVersionStr());
                v13_1.append(" (");
                v13_1.append(v12_1.getPluginVersionCode());
                v13_1.append(")\n");
            }
            boolean v9_9;
            v13_1.append("状态: ");
            v13_1.append(v12_1.getLoadMessage());
            v10_14.setText(v13_1.toString());
            if (!v12_1.isPluginLoaded()) {
                v9_9 = -22016;
            } else {
                v9_9 = -16711936;
            }
            v10_14.setTextColor(v9_9);
            ((android.widget.Button) this.findViewById(2131231118)).setOnClickListener(new X1.d());
            ((android.widget.Button) this.findViewById(2131231163)).setOnClickListener(new X1.e(0, this));
            this.G = this.getIntent().getBooleanExtra("needHide", 1);
            String v5_3 = new StringBuilder("needHide 参数值: ");
            v5_3.append(this.G);
            q0.j.f("PhoneAudioMainActivity", v5_3.toString());
            if (!this.G) {
                v3_20.setVisibility(0);
                v6_29.setVisibility(0);
                v7_19.setVisibility(0);
                v0_21.setVisibility(0);
                this.findViewById(2131231166).setVisibility(0);
                this.findViewById(2131231119).setVisibility(0);
                this.findViewById(2131230980).setVisibility(0);
                this.findViewById(2131231099).setVisibility(0);
            } else {
                v3_20.postDelayed(new A1.b(7, this), 100);
            }
            return;
        }
        if ((!v7_3.exists()) || (!v7_3.isDirectory())) {
            android.widget.TextView v6_9 = new StringBuilder("未找到enableAI文件夹，路径: ");
            v6_9.append(v7_3.getAbsolutePath());
            q0.j.f("PhoneAudioMainActivity", v6_9.toString());
            new Thread(new Q.b(4, this)).start();
        } else {
            android.view.View v0_12 = new StringBuilder("找到enableAI文件夹: ");
            v0_12.append(v7_3.getAbsolutePath());
            q0.j.f("PhoneAudioMainActivity", v0_12.toString());
            if (android.provider.Settings.canDrawOverlays(this)) {
                this.startService(new android.content.Intent(this, com.yunke.phonebridge.service.FloatingWindowService));
            } else {
                android.widget.TextView v6_16 = new StringBuilder("package:");
                v6_16.append(this.getPackageName());
                this.startActivityForResult(new android.content.Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", android.net.Uri.parse(v6_16.toString())), 1003);
            }
        }
    }

    public final void onDestroy()
    {
        super.onDestroy();
        b0.b.a(this).d(this.H);
        b0.b.a(this).d(this.I);
        return;
    }

    public final void onRequestPermissionsResult(int p1, String[] p2, int[] p3)
    {
        super.onRequestPermissionsResult(p1, p2, p3);
        if (p1 == 1001) {
            if ((p3.length <= 0) || (p3[0] != 0)) {
                q0.j.g("PhoneAudioMainActivity", "RECORD_AUDIO permission denied");
            } else {
                q0.j.g("PhoneAudioMainActivity", "RECORD_AUDIO permission granted");
                this.u();
                return;
            }
        }
        return;
    }

    public final void onResume()
    {
        super.onResume();
        if (com.yunke.phonebridge.PhoneAudioService.F.isEmpty()) {
            q0.j.g("PhoneAudioMainActivity", "服务未绑定");
            android.view.View v0_2 = ((android.widget.TextView) this.findViewById(2131231166));
            v0_2.setText("服务状态:未绑定");
            v0_2.setTextColor(-65536);
            return;
        } else {
            q0.j.m("PhoneAudioMainActivity", "服务已绑定");
            android.view.View v0_5 = ((android.widget.TextView) this.findViewById(2131231166));
            int v1_3 = new StringBuilder("服务状态:已绑定\n包名: ");
            v1_3.append(com.yunke.phonebridge.PhoneAudioService.H);
            v0_5.setText(v1_3.toString());
            v0_5.setTextColor(-16711936);
            if ((com.yunke.phonebridge.PhoneAudioService.G) && (!this.G)) {
                this.findViewById(2131231118).setVisibility(0);
                this.findViewById(2131231163).setVisibility(0);
                this.findViewById(2131230980).setVisibility(0);
            }
            return;
        }
    }

    public final void t()
    {
        if (android.provider.Settings.canDrawOverlays(this)) {
            q0.j.f("PhoneAudioMainActivity", "已有悬浮窗权限，启动悬浮窗服务");
            this.startService(new android.content.Intent(this, com.yunke.phonebridge.service.FloatingWindowService));
            return;
        } else {
            q0.j.f("PhoneAudioMainActivity", "请求悬浮窗权限");
            Class v1_1 = new StringBuilder("package:");
            v1_1.append(this.getPackageName());
            this.startActivityForResult(new android.content.Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", android.net.Uri.parse(v1_1.toString())), 1003);
            return;
        }
    }

    public final void u()
    {
        android.widget.TextView v0_2 = ((android.widget.TextView) this.findViewById(2131231116));
        if (D2.d.a(com.yunke.phonebridge.PhoneBridgeApp.i, "android.permission.RECORD_AUDIO") != 0) {
            v0_2.setText("权限3:不通过");
            v0_2.setTextColor(-65536);
            return;
        } else {
            v0_2.setText("权限3:通过");
            v0_2.setTextColor(-16711936);
            return;
        }
    }
}

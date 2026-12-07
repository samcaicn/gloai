package com.yunke.versioncontrol.activity;
public class SystemCheckUpdateActivity extends androidx.appcompat.app.AppCompatActivity {
    private static final String KERNEL_APK_TMP = "/data/local/tmp/ykmk-update.apk";
    private static final String YKMK_PACKAGE = "com.ykmk.manager";
    private static final String YKMK_PROVIDER_URI = "content://com.ykmk.manager.provider";
    private android.widget.TextView btnBcrAction;
    private android.widget.TextView btnEnterSafeMode;
    private android.widget.TextView btnKernelAction;
    private android.widget.TextView btnKernelInstall;
    private android.widget.TextView btnLatencyTest;
    private android.widget.TextView btnSafetyAction;
    private android.widget.TextView btnToggleKeepAlive;
    private android.widget.ProgressBar kernelProgressBar;
    private android.app.AlertDialog kernelProgressDialog;
    private int localAppVersionCode;
    private String localAppVersionName;
    private long localBcrCode;
    private int localCoreVersionCode;
    private String localCoreVersionString;
    private long localSafetyCode;
    private android.widget.ProgressBar progressBar;
    private android.app.AlertDialog progressDialog;
    private long serverBcrCode;
    private String serverBcrUrl;
    private String serverBcrVer;
    private long serverMagiskCode;
    private String serverMagiskNote;
    private String serverMagiskUrl;
    private String serverMagiskVer;
    private long serverSafetyCode;
    private String serverSafetyUrl;
    private String serverSafetyVer;
    private android.widget.TextView tvKernelAppVer;
    private android.widget.TextView tvKernelCoreVer;
    private android.widget.TextView tvKernelLatest;
    private android.widget.TextView tvKernelProgress;
    private android.widget.TextView tvKernelStatus;
    private android.widget.TextView tvModeStatus;
    private android.widget.TextView tvNetworkLatency;
    private android.widget.TextView tvProgress;
    private android.widget.TextView tvSystemBLatest;
    private android.widget.TextView tvSystemBVer;
    private android.widget.TextView tvSystemSLatest;
    private android.widget.TextView tvSystemSVer;

    public SystemCheckUpdateActivity()
    {
        this.serverSafetyCode = -1;
        this.serverBcrCode = -1;
        this.serverMagiskCode = -1;
        this.localAppVersionCode = -1;
        this.localCoreVersionCode = -1;
        this.localSafetyCode = -1;
        this.localBcrCode = -1;
        return;
    }

    public static synthetic void A(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.updateKeepAliveUi();
        return;
    }

    public static synthetic void B(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, java.io.File p1)
    {
        p0.lambda$confirmInstall$6(p1);
        return;
    }

    public static synthetic void C(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateKeepAliveUi$14(p1);
        return;
    }

    public static synthetic void D(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$enterSafeMode$20();
        return;
    }

    public static synthetic void E(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.lambda$doInstallCore$31(p1);
        return;
    }

    public static synthetic void F(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.widget.TextView p1, String p2, android.view.View p3, java.io.File p4)
    {
        p0.lambda$installModule$10(p1, p2, p3, p4);
        return;
    }

    public static synthetic void G(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$enableForceKeepAlive$16();
        return;
    }

    public static synthetic void H(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateKeepAliveUi$15(p1);
        return;
    }

    public static synthetic void I(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateModeUi$12(p1);
        return;
    }

    public static synthetic void J(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$startDownload$5(p1);
        return;
    }

    public static synthetic void K(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$startKernelUpgrade$28(p1);
        return;
    }

    public static synthetic void L(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateServerUiAndActions$2(p1);
        return;
    }

    public static synthetic void M(android.app.AlertDialog p0, android.view.View p1)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.lambda$installModule$7(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$enableForceKeepAlive$17();
        return;
    }

    public static synthetic void O(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$enterSafeMode$22();
        return;
    }

    public static synthetic void P(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.launchYkmkAndInstallCore();
        return;
    }

    public static synthetic void Q()
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.lambda$cleanupKernelApk$29();
        return;
    }

    public static synthetic android.widget.TextView access$000(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        return p0.tvNetworkLatency;
    }

    public static synthetic String access$1002(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.serverMagiskNote = p1;
        return p1;
    }

    public static synthetic long access$102(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, long p1)
    {
        p0.serverSafetyCode = p1;
        return p1;
    }

    public static synthetic void access$1100(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.updateServerUiAndActions();
        return;
    }

    public static synthetic void access$1200(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.updateKernelUi();
        return;
    }

    public static synthetic String access$1300(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, long p1)
    {
        return p0.formatSize(p1);
    }

    public static synthetic android.app.AlertDialog access$1400(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        return p0.progressDialog;
    }

    public static synthetic void access$1500(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, java.io.File p1)
    {
        p0.confirmInstall(p1);
        return;
    }

    public static synthetic android.widget.ProgressBar access$1600(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        return p0.progressBar;
    }

    public static synthetic android.widget.TextView access$1700(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        return p0.tvProgress;
    }

    public static synthetic void access$1800(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, java.io.File p1)
    {
        p0.doUpgradeManager(p1);
        return;
    }

    public static synthetic void access$1900(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.dismissKernelProgress();
        return;
    }

    public static synthetic android.widget.ProgressBar access$2000(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        return p0.kernelProgressBar;
    }

    public static synthetic String access$202(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.serverSafetyUrl = p1;
        return p1;
    }

    public static synthetic android.widget.TextView access$2100(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        return p0.tvKernelProgress;
    }

    public static synthetic String access$302(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.serverSafetyVer = p1;
        return p1;
    }

    public static synthetic long access$402(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, long p1)
    {
        p0.serverBcrCode = p1;
        return p1;
    }

    public static synthetic String access$502(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.serverBcrUrl = p1;
        return p1;
    }

    public static synthetic String access$602(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.serverBcrVer = p1;
        return p1;
    }

    public static synthetic long access$702(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, long p1)
    {
        p0.serverMagiskCode = p1;
        return p1;
    }

    public static synthetic String access$802(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.serverMagiskUrl = p1;
        return p1;
    }

    public static synthetic String access$902(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1)
    {
        p0.serverMagiskVer = p1;
        return p1;
    }

    private void cleanupKernelApk()
    {
        new Thread(new com.yunke.versioncontrol.activity.m(1)).start();
        return;
    }

    private void configDialogWidth(android.app.AlertDialog p4)
    {
        try {
            android.view.Window v4_1 = p4.getWindow();
        } catch (Exception) {
            return;
        }
        if (v4_1 == null) {
            return;
        } else {
            android.view.WindowManager$LayoutParams v0 = v4_1.getAttributes();
            v0.width = ((int) (((float) this.getResources().getDisplayMetrics().widthPixels) * 1062836634));
            v4_1.setAttributes(v0);
            return;
        }
    }

    private void confirmAndDownload(String p7, String p8, String p9, long p10)
    {
        void v0_3;
        if (!"safety".equals(p7)) {
            v0_3 = "BCR";
        } else {
            v0_3 = "Safety";
        }
        int v9_1;
        if (!android.text.TextUtils.isEmpty(p9)) {
            v9_1 = org.bouncycastle.asn1.cmc.a.d(" v", p9);
        } else {
            int v9_3 = new StringBuilder(" (");
            v9_3.append(p10);
            v9_3.append(")");
            v9_1 = v9_3.toString();
        }
        this.showConfirmDialog(this.getString(2131755087), this.getString(2131755089, new Object[] {B2.a.m(v0_3, v9_1)})), this.getString(2131755068), this.getString(2131755322), new androidx.emoji2.text.j(this, p7, p8, 3));
        return;
    }

    private void confirmInstall(java.io.File p8)
    {
        this.showConfirmDialog(this.getString(2131755109), this.getString(2131755086), this.getString(2131755068), this.getString(2131755324), new com.yunke.versioncontrol.activity.h(this, p8, 4));
        return;
    }

    private void confirmInstallCore()
    {
        this.showConfirmDialog(this.getString(2131755123), this.getString(2131755124), this.getString(2131755068), this.getString(2131755324), new com.yunke.versioncontrol.activity.i(this, 4));
        return;
    }

    private void confirmKernelUpdate()
    {
        int v0_1;
        if (!android.text.TextUtils.isEmpty(this.serverMagiskVer)) {
            int v0_9 = new StringBuilder();
            v0_9.append(this.serverMagiskVer);
            v0_9.append(" (");
            v0_9.append(this.serverMagiskCode);
            v0_9.append(")");
            v0_1 = v0_9.toString();
        } else {
            v0_1 = String.valueOf(this.serverMagiskCode);
        }
        this.showConfirmDialog(this.getString(2131755134), this.getString(2131755133, new Object[] {v0_1})), this.getString(2131755068), this.getString(2131755130), new com.yunke.versioncontrol.activity.i(this, 2));
        return;
    }

    public static synthetic void d(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.app.AlertDialog p1, android.view.View p2)
    {
        p0.lambda$installModule$8(p1, p2);
        return;
    }

    private void dismissKernelProgress()
    {
        android.app.AlertDialog v0_0 = this.kernelProgressDialog;
        if ((v0_0 != null) && (v0_0.isShowing())) {
            this.kernelProgressDialog.dismiss();
        }
        return;
    }

    private void doInstallCore()
    {
        android.widget.Toast.makeText(this, this.getString(2131755125), 0).show();
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.i(this, 12));
        return;
    }

    private void doUpgradeManager(java.io.File p8)
    {
        this.tvKernelProgress.setText(this.getString(2131755139));
        this.kernelProgressBar.setIndeterminate(1);
        com.yunke.versioncontrol.activity.i v0_2 = ((android.widget.TextView) this.kernelProgressDialog.findViewById(2131231302));
        if (v0_2 != null) {
            v0_2.setText(this.getString(2131755139));
        }
        com.yunke.versioncontrol.activity.i v0_5 = ((android.widget.TextView) this.kernelProgressDialog.findViewById(2131230837));
        if (v0_5 != null) {
            v0_5.setEnabled(0);
            v0_5.setTextColor(-3355444);
        }
        try {
            android.widget.Toast v8_2 = this.getContentResolver().call(android.net.Uri.parse("content://com.ykmk.manager.provider"), "upgrade", p8.getAbsolutePath(), 0);
        } catch (android.widget.Toast v8_9) {
            this.dismissKernelProgress();
            android.widget.Toast.makeText(this, this.getString(2131755136, new Object[] {v8_9.getMessage()})), 1).show();
            this.cleanupKernelApk();
            return;
        }
        if ((v8_2 != null) && (v8_2.getBoolean("accepted", 0))) {
            this.dismissKernelProgress();
            this.cleanupKernelApk();
            android.widget.Toast.makeText(this, this.getString(2131755137), 1).show();
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.versioncontrol.activity.i(this, 1), 10000);
            return;
        } else {
            android.widget.Toast v8_8;
            if (v8_2 == null) {
                v8_8 = "no response";
            } else {
                v8_8 = v8_2.getString("msg", "unknown error");
            }
            this.dismissKernelProgress();
            android.widget.Toast.makeText(this, this.getString(2131755136, new Object[] {v8_8})), 1).show();
            this.cleanupKernelApk();
            return;
        }
    }

    public static synthetic void e(android.app.AlertDialog p0, android.view.View p1)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.lambda$showConfirmDialog$33(p0, p1);
        return;
    }

    private void enableForceKeepAlive()
    {
        this.showConfirmDialog(this.getString(2131755093), this.getString(2131755092), this.getString(2131755068), this.getString(2131755103), new com.yunke.versioncontrol.activity.i(this, 10));
        return;
    }

    private void enterSafeMode()
    {
        android.widget.Toast.makeText(this, this.getString(2131755052), 0).show();
        new Thread(new com.yunke.versioncontrol.activity.i(this, 5)).start();
        return;
    }

    public static synthetic void f(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$doInstallCore$32();
        return;
    }

    private void fetchStableJson()
    {
        new I1.c("https://szs.chat/download/stable.json", 0, 0, 0, 0).a().a(new com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$2(this));
        return;
    }

    private String formatSize(long p3)
    {
        if (p3 > 0) {
            String v3_13 = (((float) p3) / 1149239296);
            if (v3_13 >= 1149239296) {
                String v3_14 = (v3_13 / 1149239296);
                if (v3_14 >= 1149239296) {
                    return String.format("%.2fGB", new Object[] {Float.valueOf((v3_14 / 1149239296))}));
                } else {
                    return String.format("%.2fMB", new Object[] {Float.valueOf(v3_14)}));
                }
            } else {
                return String.format("%.2fKB", new Object[] {Float.valueOf(v3_13)}));
            }
        } else {
            return "0B";
        }
    }

    public static synthetic void g(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.refreshKernelVersionDisplay();
        return;
    }

    private long getLocalCode(String p4)
    {
        String v4_1 = com.yunke.versioncontrol.utils.RootUtils.getSystemProperty(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            try {
                return Long.parseLong(v4_1.trim());
            } catch (Exception) {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public static synthetic void h(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, boolean p1)
    {
        p0.lambda$enterSafeMode$21(p1);
        return;
    }

    public static synthetic void i(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$launchYkmkAndInstallCore$30();
        return;
    }

    private void installModule(java.io.File p10)
    {
        android.view.View v7 = android.view.LayoutInflater.from(this).inflate(2131427383, 0);
        android.widget.TextView v6_0 = ((android.widget.TextView) v7.findViewById(2131231334));
        Thread v0_3 = ((android.widget.TextView) v7.findViewById(2131230828));
        android.widget.TextView v1_2 = ((android.widget.TextView) v7.findViewById(2131230838));
        android.app.AlertDialog v2_4 = new android.app.AlertDialog$Builder(this).setView(v7).setCancelable(0).create();
        v2_4.getWindow().setBackgroundDrawableResource(17170445);
        v2_4.show();
        try {
            androidx.work.impl.c v3_2 = v2_4.getWindow();
            com.yunke.versioncontrol.activity.SystemCheckUpdateActivity v4_1 = v3_2.getAttributes();
            v4_1.width = ((int) (((float) this.getResources().getDisplayMetrics().widthPixels) * 1063675494));
            v3_2.setAttributes(v4_1);
        } catch (Exception) {
        }
        v0_3.setOnClickListener(new com.yunke.versioncontrol.activity.j(v2_4, 0));
        v1_2.setOnClickListener(new com.yunke.versioncontrol.activity.k(this, v2_4));
        new Thread(new androidx.work.impl.c(this, p10, v6_0, v7, 1)).start();
        return;
    }

    private boolean isForceKeepAliveEnabled()
    {
        return (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(this.getApplicationContext(), "com.motorola.deviceguard") ^ 1);
    }

    public static synthetic void j(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$onCreate$0(p1);
        return;
    }

    public static synthetic void k(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateKernelUi$27(p1);
        return;
    }

    public static synthetic void l(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$restoreNormalKeepAlive$18();
        return;
    }

    private static synthetic void lambda$cleanupKernelApk$29()
    {
        com.yunke.versioncontrol.utils.RootUtils.execRootCommand("rm -f /data/local/tmp/ykmk-update.apk");
        return;
    }

    private synthetic void lambda$confirmAndDownload$4(String p1, String p2)
    {
        this.startDownload(p1, p2);
        return;
    }

    private synthetic void lambda$confirmInstall$6(java.io.File p1)
    {
        this.installModule(p1);
        return;
    }

    private synthetic void lambda$doInstallCore$31(String p3)
    {
        if (p3 == null) {
            android.widget.Toast.makeText(this, this.getString(2131755121), 1).show();
            return;
        } else {
            android.widget.Toast.makeText(this, this.getString(2131755136, new Object[] {p3})), 1).show();
            return;
        }
    }

    private synthetic void lambda$doInstallCore$32()
    {
        String v3 = 0;
        String v0_6 = this.getContentResolver().call(android.net.Uri.parse("content://com.ykmk.manager.provider"), "install", 0, 0);
        if (v0_6 != null) {
            if (v0_6.getBoolean("accepted", 0)) {
                this.runOnUiThread(new com.yunke.versioncontrol.activity.h(this, v3, 3));
                return;
            } else {
            }
        }
        String v0_1;
        if (v0_6 == null) {
            v0_1 = "no response";
        } else {
            v0_1 = v0_6.getString("msg", "unknown error");
        }
        v3 = v0_1;
        this.runOnUiThread(new com.yunke.versioncontrol.activity.h(this, v3, 3));
        return;
    }

    private synthetic void lambda$enableForceKeepAlive$16()
    {
        com.yunke.versioncontrol.utils.RootUtils.execRootCommand("pm uninstall -k --user 0 com.motorola.deviceguard");
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.versioncontrol.activity.i(this, 0));
        return;
    }

    private synthetic void lambda$enableForceKeepAlive$17()
    {
        android.widget.Toast.makeText(this, this.getString(2131755097), 0).show();
        new Thread(new com.yunke.versioncontrol.activity.i(this, 6)).start();
        return;
    }

    private synthetic void lambda$enterSafeMode$20()
    {
        this.rebootDevice();
        return;
    }

    private synthetic void lambda$enterSafeMode$21(boolean p7)
    {
        if (p7 == null) {
            android.widget.Toast.makeText(this.getApplicationContext(), this.getString(2131755318), 1).show();
            return;
        } else {
            android.widget.Toast.makeText(this.getApplicationContext(), this.getString(2131755312), 0).show();
            this.showConfirmDialog(this.getString(2131755303), this.getString(2131755304), this.getString(2131755068), this.getString(2131755302), new com.yunke.versioncontrol.activity.i(this, 11));
            return;
        }
    }

    private synthetic void lambda$enterSafeMode$22()
    {
        com.yunke.versioncontrol.utils.RootUtils.execRootCommand("resetprop -n -p persist.healthd.zy.disable 1");
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.enterprise.service.common.jitter_task.a(this, "1".equals(com.yunke.versioncontrol.utils.RootUtils.getSystemProperty("persist.healthd.zy.disable")), 2));
        return;
    }

    private synthetic void lambda$installModule$10(android.widget.TextView p2, String p3, android.view.View p4, java.io.File p5)
    {
        if (p3 == null) {
            p3 = this.getString(2131755206);
        }
        p2.setText(p3);
        ((android.widget.ScrollView) p4.findViewById(2131231334).getParent()).post(new com.yunke.versioncontrol.activity.b(p4, 7));
        try {
            p5.delete();
        } catch (Exception) {
        }
        return;
    }

    private synthetic void lambda$installModule$11(java.io.File p8, android.widget.TextView p9, android.view.View p10)
    {
        android.os.Handler v0_3 = new StringBuilder("healthd --install-module ");
        v0_3.append(p8.getAbsolutePath());
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new androidx.work.e(this, p9, com.yunke.versioncontrol.utils.RootUtils.execShellCmd(v0_3.toString()), p10, p8));
        return;
    }

    private static synthetic void lambda$installModule$7(android.app.AlertDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    private synthetic void lambda$installModule$8(android.app.AlertDialog p1, android.view.View p2)
    {
        p1.dismiss();
        this.rebootDevice();
        return;
    }

    private static synthetic void lambda$installModule$9(android.view.View p1)
    {
        ((android.widget.ScrollView) p1.findViewById(2131231334).getParent()).fullScroll(130);
        return;
    }

    private synthetic void lambda$launchYkmkAndInstallCore$30()
    {
        android.os.Handler v0_2 = this.getPackageManager().getLaunchIntentForPackage("com.ykmk.manager");
        if (v0_2 != null) {
            v0_2.addFlags(268435456);
            this.startActivity(v0_2);
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.versioncontrol.activity.i(this, 9), 2000);
        return;
    }

    private synthetic void lambda$onCreate$0(android.view.View p1)
    {
        this.finish();
        return;
    }

    private synthetic void lambda$onCreate$1(android.view.View p1)
    {
        this.testLatency();
        return;
    }

    private static synthetic void lambda$rebootDevice$23()
    {
        com.yunke.versioncontrol.utils.RootUtils.execRootCommand("reboot");
        return;
    }

    private synthetic void lambda$restoreNormalKeepAlive$18()
    {
        com.yunke.versioncontrol.utils.RootUtils.execRootCommand("cmd package install-existing com.motorola.deviceguard");
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.versioncontrol.activity.i(this, 0));
        return;
    }

    private synthetic void lambda$restoreNormalKeepAlive$19()
    {
        android.widget.Toast.makeText(this, this.getString(2131755097), 0).show();
        new Thread(new com.yunke.versioncontrol.activity.i(this, 3)).start();
        return;
    }

    private static synthetic void lambda$showConfirmDialog$33(android.app.AlertDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    private static synthetic void lambda$showConfirmDialog$34(android.app.AlertDialog p0, Runnable p1, android.view.View p2)
    {
        p0.dismiss();
        if (p1 != null) {
            p1.run();
        }
        return;
    }

    private synthetic void lambda$startDownload$5(android.view.View p1)
    {
        this.progressDialog.dismiss();
        return;
    }

    private synthetic void lambda$startKernelUpgrade$28(android.view.View p1)
    {
        this.kernelProgressDialog.dismiss();
        return;
    }

    private synthetic void lambda$updateKeepAliveUi$14(android.view.View p1)
    {
        this.restoreNormalKeepAlive();
        return;
    }

    private synthetic void lambda$updateKeepAliveUi$15(android.view.View p1)
    {
        this.enableForceKeepAlive();
        return;
    }

    private synthetic void lambda$updateKernelUi$24(android.view.View p1)
    {
        this.confirmKernelUpdate();
        return;
    }

    private synthetic void lambda$updateKernelUi$25(android.view.View p1)
    {
        this.confirmKernelUpdate();
        return;
    }

    private synthetic void lambda$updateKernelUi$26(android.view.View p1)
    {
        this.confirmKernelUpdate();
        return;
    }

    private synthetic void lambda$updateKernelUi$27(android.view.View p1)
    {
        this.confirmInstallCore();
        return;
    }

    private synthetic void lambda$updateModeUi$12(android.view.View p1)
    {
        this.rebootDevice();
        return;
    }

    private synthetic void lambda$updateModeUi$13(android.view.View p1)
    {
        this.enterSafeMode();
        return;
    }

    private synthetic void lambda$updateServerUiAndActions$2(android.view.View p7)
    {
        this.confirmAndDownload("safety", this.serverSafetyUrl, this.serverSafetyVer, this.serverSafetyCode);
        return;
    }

    private synthetic void lambda$updateServerUiAndActions$3(android.view.View p7)
    {
        this.confirmAndDownload("bcr", this.serverBcrUrl, this.serverBcrVer, this.serverBcrCode);
        return;
    }

    private void launchYkmkAndInstallCore()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.activity.i(this, 8));
        return;
    }

    public static synthetic void m(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.startKernelUpgrade();
        return;
    }

    public static synthetic void n(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateKernelUi$26(p1);
        return;
    }

    public static synthetic void o(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, String p1, String p2)
    {
        p0.lambda$confirmAndDownload$4(p1, p2);
        return;
    }

    public static synthetic void p(android.view.View p0)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.lambda$installModule$9(p0);
        return;
    }

    private long parseVersionName(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            try {
                return Long.parseLong(p4.trim());
            } catch (Exception) {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public static synthetic void q(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateServerUiAndActions$3(p1);
        return;
    }

    private void queryMagiskVersion()
    {
        try {
            android.widget.TextView v0_7 = this.getContentResolver().call(android.net.Uri.parse("content://com.ykmk.manager.provider"), "version", 0, 0);
        } catch (Exception) {
            this.showKernelNotInstalled();
            return;
        }
        if (v0_7 == null) {
            this.showKernelNotInstalled();
            return;
        } else {
            this.localAppVersionCode = v0_7.getInt("appVersionCode", -1);
            this.localAppVersionName = v0_7.getString("appVersionName");
            this.localCoreVersionCode = v0_7.getInt("coreVersionCode", -1);
            this.localCoreVersionString = v0_7.getString("coreVersionString");
            String v1_7 = "-";
            if (this.localAppVersionCode > 0) {
                int v2_3;
                if (!android.text.TextUtils.isEmpty(this.localAppVersionName)) {
                    v2_3 = this.localAppVersionName;
                } else {
                    v2_3 = "-";
                }
                this.tvKernelAppVer.setText(this.getString(2131755116, new Object[] {v2_3, Integer.valueOf(this.localAppVersionCode)})));
            }
            if (this.localCoreVersionCode <= 0) {
                return;
            } else {
                if (!android.text.TextUtils.isEmpty(this.localCoreVersionString)) {
                    v1_7 = this.localCoreVersionString;
                } else {
                }
                this.tvKernelCoreVer.setText(this.getString(2131755119, new Object[] {v1_7, Integer.valueOf(this.localCoreVersionCode)})));
                return;
            }
        }
    }

    public static synthetic void r(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateModeUi$13(p1);
        return;
    }

    private void rebootDevice()
    {
        new Thread(new com.yunke.versioncontrol.activity.m(0)).start();
        return;
    }

    private void refreshKernelVersionDisplay()
    {
        this.queryMagiskVersion();
        this.updateKernelUi();
        return;
    }

    private void restoreNormalKeepAlive()
    {
        this.showConfirmDialog(this.getString(2131755310), this.getString(2131755309), this.getString(2131755068), this.getString(2131755103), new com.yunke.versioncontrol.activity.i(this, 7));
        return;
    }

    public static synthetic void s(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.lambda$restoreNormalKeepAlive$19();
        return;
    }

    private void setActionBtnActive(android.widget.TextView p2, String p3)
    {
        p2.setText(p3);
        p2.setTextColor(this.getResources().getColor(2131034146));
        p2.setBackgroundResource(2131165282);
        p2.setClickable(1);
        return;
    }

    private void setActionBtnInactive(android.widget.TextView p2)
    {
        p2.setText(this.getString(2131755037));
        p2.setTextColor(-6710887);
        p2.setBackgroundResource(2131165283);
        p2.setOnClickListener(0);
        p2.setClickable(0);
        return;
    }

    private void showConfirmDialog(String p6, String p7, String p8, String p9, Runnable p10)
    {
        android.view.View v0_1 = android.view.LayoutInflater.from(this).inflate(2131427380, 0);
        android.widget.TextView v2_2 = ((android.widget.TextView) v0_1.findViewById(2131231300));
        android.widget.TextView v3_2 = ((android.widget.TextView) v0_1.findViewById(2131230830));
        android.widget.TextView v4_2 = ((android.widget.TextView) v0_1.findViewById(2131230831));
        ((android.widget.TextView) v0_1.findViewById(2131231301)).setText(p6);
        v2_2.setText(p7);
        v3_2.setText(p8);
        v4_2.setText(p9);
        android.app.AlertDialog v6_5 = new android.app.AlertDialog$Builder(this).setView(v0_1).setCancelable(1).create();
        v6_5.getWindow().setBackgroundDrawableResource(17170445);
        v6_5.show();
        this.configDialogWidth(v6_5);
        v3_2.setOnClickListener(new com.yunke.versioncontrol.activity.j(v6_5, 1));
        v4_2.setOnClickListener(new com.yunke.versioncontrol.activity.k(v6_5, p10));
        return;
    }

    private void showKernelNotInstalled()
    {
        this.localAppVersionCode = -1;
        this.localCoreVersionCode = -1;
        this.tvKernelAppVer.setText(this.getString(2131755128));
        this.tvKernelCoreVer.setVisibility(8);
        this.tvKernelLatest.setVisibility(8);
        this.tvKernelStatus.setVisibility(8);
        this.btnKernelAction.setVisibility(8);
        this.btnKernelInstall.setVisibility(8);
        return;
    }

    private void startDownload(String p8, String p9)
    {
        String v0_5 = android.view.LayoutInflater.from(this).inflate(2131427381, 0);
        this.progressBar = ((android.widget.ProgressBar) v0_5.findViewById(2131231110));
        this.tvProgress = ((android.widget.TextView) v0_5.findViewById(2131231324));
        this.progressBar.setProgress(0);
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3 v1_9 = new android.app.AlertDialog$Builder(this).setView(v0_5).setCancelable(0).create();
        this.progressDialog = v1_9;
        v1_9.getWindow().setBackgroundDrawableResource(17170445);
        this.progressDialog.show();
        this.configDialogWidth(this.progressDialog);
        ((android.widget.TextView) v0_5.findViewById(2131230837)).setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 5));
        String v0_4 = new java.io.File(this.getExternalFilesDir(0), "modules");
        if (!v0_4.exists()) {
            v0_4.mkdirs();
        }
        new I1.c(p9, 0, 0, 0, 0).a().a(new com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3(this, v0_4.getAbsolutePath(), B2.a.m(p8, "-tmp.zip")));
        return;
    }

    private void startKernelUpgrade()
    {
        String v0_3 = android.view.LayoutInflater.from(this).inflate(2131427381, 0);
        this.kernelProgressBar = ((android.widget.ProgressBar) v0_3.findViewById(2131231110));
        this.tvKernelProgress = ((android.widget.TextView) v0_3.findViewById(2131231324));
        this.kernelProgressBar.setProgress(0);
        this.tvKernelProgress.setText(this.getString(2131755122, new Object[] {Integer.valueOf(0)})));
        I1.h v1_10 = new android.app.AlertDialog$Builder(this).setView(v0_3).setCancelable(0).create();
        this.kernelProgressDialog = v1_10;
        v1_10.getWindow().setBackgroundDrawableResource(17170445);
        this.kernelProgressDialog.show();
        this.configDialogWidth(this.kernelProgressDialog);
        ((android.widget.TextView) v0_3.findViewById(2131230837)).setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 2));
        String v0_5 = new java.io.File(this.getExternalFilesDir(0), "modules");
        if (!v0_5.exists()) {
            v0_5.mkdirs();
        }
        new I1.c(this.serverMagiskUrl, 0, 0, 0, 0).a().a(new com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4(this, v0_5.getAbsolutePath(), "ykmk-update.apk"));
        return;
    }

    public static synthetic void t(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateKernelUi$25(p1);
        return;
    }

    private void testLatency()
    {
        int v0_0 = System.currentTimeMillis();
        String v2_2 = new StringBuilder();
        v2_2.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v2_2.append(com.yunke.versioncontrol.utils.Constants.GET_ALL_APP_URL_MANAL);
        com.yunke.versioncontrol.net.OkHttpHelper.postByOkhttpUtils(v2_2.toString(), com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(com.yunke.versioncontrol.utils.UIUtils.getContext()), 100, new com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1(this, v0_0));
        return;
    }

    public static synthetic void u()
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.lambda$rebootDevice$23();
        return;
    }

    private void updateKeepAliveUi()
    {
        if (!this.isForceKeepAliveEnabled()) {
            this.btnToggleKeepAlive.setText(this.getString(2131755091));
            this.btnToggleKeepAlive.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 9));
            return;
        } else {
            this.btnToggleKeepAlive.setText(this.getString(2131755308));
            this.btnToggleKeepAlive.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 8));
            return;
        }
    }

    private void updateKernelUi()
    {
        if (!android.text.TextUtils.isEmpty(this.serverMagiskVer)) {
            this.tvKernelLatest.setVisibility(0);
            this.tvKernelLatest.setText(this.getString(2131755127, new Object[] {this.serverMagiskVer, Integer.valueOf(((int) this.serverMagiskCode))})));
            if (this.localAppVersionCode > 0) {
                if (!android.text.TextUtils.isEmpty(this.serverMagiskUrl)) {
                    android.widget.TextView v0_8 = this.parseVersionName(this.serverMagiskVer) cmp this.parseVersionName(this.localAppVersionName);
                    if (v0_8 <= null) {
                        if (v0_8 != null) {
                            this.tvKernelStatus.setVisibility(0);
                            this.tvKernelStatus.setText(this.getString(2131755132));
                            this.tvKernelStatus.setTextColor(-16725933);
                            this.btnKernelAction.setVisibility(0);
                            this.btnKernelAction.setText(this.getString(2131755129));
                            this.btnKernelAction.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 12));
                        } else {
                            this.tvKernelStatus.setVisibility(0);
                            this.tvKernelStatus.setText(this.getString(2131755132));
                            this.tvKernelStatus.setTextColor(-16725933);
                            this.btnKernelAction.setVisibility(0);
                            this.btnKernelAction.setText(this.getString(2131755129));
                            this.btnKernelAction.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 11));
                        }
                    } else {
                        this.tvKernelStatus.setVisibility(8);
                        this.btnKernelAction.setVisibility(0);
                        this.btnKernelAction.setText(this.getString(2131755336));
                        this.btnKernelAction.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 10));
                    }
                }
                if (this.localAppVersionCode <= 0) {
                    this.btnKernelInstall.setVisibility(8);
                    return;
                } else {
                    this.btnKernelInstall.setVisibility(0);
                    this.btnKernelInstall.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 13));
                    return;
                }
            } else {
                this.btnKernelInstall.setVisibility(8);
                return;
            }
        } else {
            return;
        }
    }

    private void updateModeUi()
    {
        com.yunke.versioncontrol.activity.l v1_12;
        android.widget.TextView v0_6 = "0".equals(com.yunke.versioncontrol.utils.RootUtils.getSystemProperty("sys.healthd.zy.active"));
        if (v0_6 == null) {
            v1_12 = 2131755207;
        } else {
            v1_12 = 2131755311;
        }
        this.tvModeStatus.setText(this.getString(2131755081, new Object[] {this.getString(v1_12)})));
        if (v0_6 == null) {
            this.btnEnterSafeMode.setText(this.getString(2131755094));
            this.btnEnterSafeMode.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 7));
            return;
        } else {
            this.btnEnterSafeMode.setText(this.getString(2131755307));
            this.btnEnterSafeMode.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 6));
            return;
        }
    }

    private void updateServerUiAndActions()
    {
        if (this.serverSafetyCode <= 0) {
            this.tvSystemSLatest.setVisibility(8);
            this.setActionBtnInactive(this.btnSafetyAction);
        } else {
            android.widget.TextView v0_18;
            this.tvSystemSLatest.setVisibility(0);
            if (!android.text.TextUtils.isEmpty(this.serverSafetyVer)) {
                v0_18 = this.getString(2131755340, new Object[] {this.serverSafetyVer, Long.valueOf(this.serverSafetyCode)}));
            } else {
                android.widget.TextView v0_20 = new StringBuilder();
                v0_20.append(this.getString(2131755077));
                v0_20.append(this.serverSafetyCode);
                v0_18 = v0_20.toString();
            }
            this.tvSystemSLatest.setText(this.getString(2131755141, new Object[] {v0_18})));
            com.yunke.versioncontrol.activity.l v10_5 = this.localSafetyCode;
            android.widget.TextView v0_23 = v10_5 cmp 0;
            if (((v0_23 >= null) && (this.serverSafetyCode < v10_5)) || (android.text.TextUtils.isEmpty(this.serverSafetyUrl))) {
                this.setActionBtnInactive(this.btnSafetyAction);
            } else {
                android.widget.TextView v0_25;
                com.yunke.versioncontrol.activity.l v10_9 = this.btnSafetyAction;
                if (v0_23 >= null) {
                    v0_25 = this.getString(2131755336);
                } else {
                    v0_25 = this.getString(2131755108);
                }
                this.setActionBtnActive(v10_9, v0_25);
                this.btnSafetyAction.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 3));
            }
        }
        if (this.serverBcrCode <= 0) {
            this.tvSystemBLatest.setVisibility(8);
            this.setActionBtnInactive(this.btnBcrAction);
            return;
        } else {
            android.widget.TextView v0_35;
            this.tvSystemBLatest.setVisibility(0);
            if (!android.text.TextUtils.isEmpty(this.serverBcrVer)) {
                v0_35 = this.getString(2131755340, new Object[] {this.serverBcrVer, Long.valueOf(this.serverBcrCode)}));
            } else {
                android.widget.TextView v0_37 = new StringBuilder();
                v0_37.append(this.getString(2131755077));
                v0_37.append(this.serverBcrCode);
                v0_35 = v0_37.toString();
            }
            this.tvSystemBLatest.setText(this.getString(2131755141, new Object[] {v0_35})));
            android.widget.TextView v0_3 = this.localBcrCode;
            int v2_1 = v0_3 cmp 0;
            if (((v2_1 >= 0) && (this.serverBcrCode < v0_3)) || (android.text.TextUtils.isEmpty(this.serverBcrUrl))) {
                this.setActionBtnInactive(this.btnBcrAction);
                return;
            } else {
                com.yunke.versioncontrol.activity.l v1_0;
                android.widget.TextView v0_9 = this.btnBcrAction;
                if (v2_1 >= 0) {
                    v1_0 = this.getString(2131755336);
                } else {
                    v1_0 = this.getString(2131755108);
                }
                this.setActionBtnActive(v0_9, v1_0);
                this.btnBcrAction.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 4));
                return;
            }
        }
    }

    public static synthetic void v(android.app.AlertDialog p0, Runnable p1, android.view.View p2)
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.lambda$showConfirmDialog$34(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0)
    {
        p0.doInstallCore();
        return;
    }

    public static synthetic void x(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, java.io.File p1, android.widget.TextView p2, android.view.View p3)
    {
        p0.lambda$installModule$11(p1, p2, p3);
        return;
    }

    public static synthetic void y(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$updateKernelUi$24(p1);
        return;
    }

    public static synthetic void z(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p0, android.view.View p1)
    {
        p0.lambda$onCreate$1(p1);
        return;
    }

    public void onCreate(android.os.Bundle p6)
    {
        super.onCreate(p6);
        this.setContentView(2131427362);
        android.widget.TextView v6_38 = ((android.widget.ImageView) this.findViewById(2131230989));
        if (v6_38 != null) {
            v6_38.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 0));
        }
        this.tvSystemSVer = ((android.widget.TextView) this.findViewById(2131231333));
        this.tvSystemBVer = ((android.widget.TextView) this.findViewById(2131231331));
        this.tvSystemSLatest = ((android.widget.TextView) this.findViewById(2131231332));
        this.tvSystemBLatest = ((android.widget.TextView) this.findViewById(2131231330));
        this.tvNetworkLatency = ((android.widget.TextView) this.findViewById(2131231320));
        this.btnEnterSafeMode = ((android.widget.TextView) this.findViewById(2131230832));
        this.tvModeStatus = ((android.widget.TextView) this.findViewById(2131231318));
        this.btnToggleKeepAlive = ((android.widget.TextView) this.findViewById(2131230840));
        this.btnSafetyAction = ((android.widget.TextView) this.findViewById(2131230839));
        this.btnBcrAction = ((android.widget.TextView) this.findViewById(2131230826));
        this.btnLatencyTest = ((android.widget.TextView) this.findViewById(2131230836));
        this.tvKernelAppVer = ((android.widget.TextView) this.findViewById(2131231308));
        this.tvKernelCoreVer = ((android.widget.TextView) this.findViewById(2131231309));
        this.tvKernelLatest = ((android.widget.TextView) this.findViewById(2131231310));
        this.tvKernelStatus = ((android.widget.TextView) this.findViewById(2131231311));
        this.btnKernelAction = ((android.widget.TextView) this.findViewById(2131230834));
        this.btnKernelInstall = ((android.widget.TextView) this.findViewById(2131230835));
        this.queryMagiskVersion();
        com.yunke.versioncontrol.activity.l v0_1 = com.yunke.versioncontrol.utils.RootUtils.getSystemProperty("com.safety.version");
        String v2 = com.yunke.versioncontrol.utils.RootUtils.getSystemProperty("com.bcr.version");
        this.localSafetyCode = this.getLocalCode("com.safety.version");
        this.localBcrCode = this.getLocalCode("com.bcr.version");
        if (android.text.TextUtils.isEmpty(v0_1)) {
            v0_1 = "-";
        }
        if (android.text.TextUtils.isEmpty(v2)) {
            v2 = "-";
        }
        this.tvSystemSVer.setText(this.getString(2131755313, new Object[] {v0_1})));
        this.tvSystemBVer.setText(this.getString(2131755059, new Object[] {v2})));
        this.updateModeUi();
        this.updateKeepAliveUi();
        this.fetchStableJson();
        android.widget.TextView v6_7 = this.btnLatencyTest;
        if (v6_7 != null) {
            v6_7.setOnClickListener(new com.yunke.versioncontrol.activity.l(this, 1));
        }
        return;
    }
}

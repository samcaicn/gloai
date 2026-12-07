package com.yunke.lib_call.ble;
public final class OtaUpgradeActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    private static final String BT_FACTORY_OTA_URL = "https://yk-livem-cdn.yunkecn.com/version/20260714/outbot_bt_1.0.1_ota.bin";
    public static final b63 Companion = None;
    private static final String FACTORY_OTA_URL = "https://yk-apk.oss.yunkecn.com/AIOutBound/OTA/YunkeAudioGO-OTA-0.1.6.bin";
    private static final String OTA_CACHE_DIR = "ota";
    private static final String TAG = "OtaUpgradeActivity";
    private static final kotlin.text.Regex VERSION_REGEX = None;
    private static final long WAIT_AUTH_TIMEOUT_MS = 5000;
    private pq bleAudioBridge;
    private d63 currentFirmwareSource;
    private final java.text.SimpleDateFormat dateFormat;
    private String deviceCurrentVersion;
    private c63 downloadState;
    private com.yunke.lib_http.download.DownloadUtil$DownloadTask downloadTask;
    private d63 downloadingSource;
    private final kotlin.Lazy factoryFileName$delegate;
    private final kotlin.Lazy factoryVersion$delegate;
    private final u7 filePickerLauncher;
    private final android.text.SpannableStringBuilder logBuilder;
    private String onlineOtaUrl;
    private String onlineOtaVersion;
    private com.yunke.lib_call.ble.OtaUpgradeViewModel otaUpgradeViewModel;
    private android.app.AlertDialog successDialog;

    static OtaUpgradeActivity()
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.Companion = new b63();
        com.yunke.lib_call.ble.OtaUpgradeActivity.VERSION_REGEX = new kotlin.text.Regex("(\\d+\\.\\d+\\.\\d+)");
        return;
    }

    public OtaUpgradeActivity()
    {
        this.logBuilder = new android.text.SpannableStringBuilder();
        this.dateFormat = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault());
        this.factoryFileName$delegate = kotlin.LazyKt.lazy(new yo1(10));
        this.factoryVersion$delegate = kotlin.LazyKt.lazy(new ef2(this, 6));
        this.downloadState = com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a;
        u7 v0_11 = this.registerForActivityResult(new t7(0), new de(this, 18));
        v0_11.getClass();
        this.filePickerLauncher = v0_11;
        return;
    }

    public static synthetic void A(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$4(p0, p1);
        return;
    }

    public static synthetic String C(com.yunke.lib_call.ble.OtaUpgradeActivity p0)
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.factoryVersion_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit D(com.yunke.lib_call.ble.OtaUpgradeActivity p0, String p1)
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.observeFirmwareVersion$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit E(com.yunke.lib_call.ble.OtaUpgradeActivity p0, Throwable p1)
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.startFirmwareDownload$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit F(com.yunke.lib_call.ble.OtaUpgradeActivity p0, d63 p1, java.io.File p2)
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.startFirmwareDownload$lambda$1(p0, p1, p2);
    }

    public static final synthetic void access$appendLog(com.yunke.lib_call.ble.OtaUpgradeActivity p0, String p1)
    {
        p0.appendLog(p1);
        return;
    }

    public static final synthetic pq access$getBleAudioBridge$p(com.yunke.lib_call.ble.OtaUpgradeActivity p0)
    {
        return p0.bleAudioBridge;
    }

    public static final synthetic kotlin.text.Regex access$getVERSION_REGEX$cp()
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.VERSION_REGEX;
    }

    public static final synthetic void access$refreshLatestBadge(com.yunke.lib_call.ble.OtaUpgradeActivity p0)
    {
        p0.refreshLatestBadge();
        return;
    }

    public static final synthetic void access$setDeviceCurrentVersion$p(com.yunke.lib_call.ble.OtaUpgradeActivity p0, String p1)
    {
        p0.deviceCurrentVersion = p1;
        return;
    }

    public static final synthetic void access$updateOtaStateUI(com.yunke.lib_call.ble.OtaUpgradeActivity p0, aw p1)
    {
        p0.updateOtaStateUI(p1);
        return;
    }

    public static final synthetic com.yunke.module_call.databinding.ActivityOtaUpgradeBinding access$viewBinding(com.yunke.lib_call.ble.OtaUpgradeActivity p0)
    {
        return ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) p0.viewBinding());
    }

    private final void appendLog(String p5)
    {
        int v5_3;
        pe1 v0_9 = s12.k("[", this.dateFormat.format(new java.util.Date()), "] ", p5, "\n");
        if (!kotlin.text.StringsKt.q(p5, "❌")) {
            if (!kotlin.text.StringsKt.q(p5, "✅")) {
                if (!kotlin.text.StringsKt.q(p5, "⚠️")) {
                    if ((!kotlin.text.StringsKt.q(p5, "὎4")) && (!kotlin.text.StringsKt.q(p5, "὏1"))) {
                        v5_3 = android.graphics.Color.parseColor("#00E676");
                    } else {
                        v5_3 = android.graphics.Color.parseColor("#42A5F5");
                    }
                } else {
                    v5_3 = android.graphics.Color.parseColor("#FFA726");
                }
            } else {
                v5_3 = android.graphics.Color.parseColor("#66BB6A");
            }
        } else {
            v5_3 = android.graphics.Color.parseColor("#EF5350");
        }
        int v1_12 = this.logBuilder.length();
        this.logBuilder.append(v0_9);
        this.logBuilder.setSpan(new android.text.style.ForegroundColorSpan(v5_3), v1_12, this.logBuilder.length(), 33);
        if (this.logBuilder.length() > 10000) {
            int v5_12 = this.logBuilder;
            v5_12.delete(0, (v5_12.length() + -8000));
        }
        int v5_14 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v5_14 != 0) {
            int v5_15 = v5_14.tvLogs;
            if (v5_15 != 0) {
                v5_15.setText(this.logBuilder);
            }
        }
        int v5_17 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v5_17 != 0) {
            int v5_18 = v5_17.scrollLogs;
            if (v5_18 != 0) {
                v5_18.post(new pe1(this, 20));
            }
        }
        return;
    }

    private static final void appendLog$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p1)
    {
        android.widget.ScrollView v1_2 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) p1.viewBinding());
        if (v1_2 != null) {
            android.widget.ScrollView v1_3 = v1_2.scrollLogs;
            if (v1_3 != null) {
                v1_3.fullScroll(130);
            }
        }
        return;
    }

    private final void applyDownloadedFirmware(java.io.File p7, d63 p8)
    {
        String v0_1 = new java.io.FileInputStream(p7);
        StringBuilder v1_0 = this.bleAudioBridge;
        d63 v2_0 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v1_0 = 0;
        }
        String v4 = p7.getName();
        v4.getClass();
        int v7_1 = p7.getName();
        v7_1.getClass();
        if (!v1_0.d(v0_1, v4, b63.a(com.yunke.lib_call.ble.OtaUpgradeActivity.Companion, v7_1))) {
            android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.invalid_firmware_file), 0).show();
            if (p8 != d63.a) {
                if (p8 != d63.c) {
                    return;
                } else {
                }
            }
            this.downloadingSource = p8;
            String v8_2 = this.getString(com.yunke.lib_common.R$string.invalid_firmware_file);
            v8_2.getClass();
            this.downloadState = new com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed(v8_2);
            this.renderDownloadState();
            return;
        } else {
            int v7_11 = this.bleAudioBridge;
            if (v7_11 != 0) {
                v2_0 = v7_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            }
            int v7_15 = ((aw) v2_0.b.b.getValue());
            if ((v7_15 instanceof uv)) {
                this.currentFirmwareSource = p8;
                this.updateFirmwareUI(((uv) v7_15).a, ((uv) v7_15).b, p8);
                return;
            }
        }
        return;
    }

    private final void cancelDownload()
    {
        String v0_0 = this.downloadTask;
        if (v0_0 != null) {
            v0_0.cancel();
        }
        this.downloadTask = 0;
        this.downloadState = com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a;
        this.downloadingSource = 0;
        this.renderDownloadState();
        this.appendLog(ee.h("⚠️ ", this.getString(com.yunke.lib_common.R$string.ota_source_online_canceled)));
        return;
    }

    private final void confirmAndStartUpgrade()
    {
        int v0_0 = this.deviceCurrentVersion;
        int v1_0 = this.bleAudioBridge;
        pq v3 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v1_0 = 0;
        }
        int v1_2;
        int v1_1 = v1_0.b.b.getValue();
        if (!(v1_1 instanceof uv)) {
            v1_2 = 0;
        } else {
            v1_2 = ((uv) v1_1);
        }
        int v1_4;
        if (v1_2 == 0) {
            v1_4 = 0;
        } else {
            int v1_3 = v1_2.a;
            if (v1_3 == 0) {
            } else {
                v1_4 = b63.a(com.yunke.lib_call.ble.OtaUpgradeActivity.Companion, v1_3);
            }
        }
        if ((v0_0 == 0) || ((v1_4 == 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, v1_4)))) {
            android.app.AlertDialog$Builder v5_1 = this.bleAudioBridge;
            if (v5_1 != null) {
                v3 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            }
            v3.h();
            return;
        } else {
            new android.app.AlertDialog$Builder(this).setMessage(this.getString(com.yunke.lib_common.R$string.ota_already_latest_confirm_fmt, new Object[] {v0_0}))).setPositiveButton(com.yunke.lib_common.R$string.ota_dialog_confirm, new z53(this, 1)).setNegativeButton(com.yunke.lib_common.R$string.ota_dialog_cancel, 0).show();
            return;
        }
    }

    private static final void confirmAndStartUpgrade$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.content.DialogInterface p1, int p2)
    {
        int v0_1 = p0.bleAudioBridge;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_1 = 0;
        }
        v0_1.h();
        return;
    }

    private final void deleteCachedFirmwareFiles()
    {
        int v0_7 = kotlin.collections.CollectionsKt.listOfNotNull(new String[] {this.getOnlineFileName(), this.getFactoryFileName()})).iterator();
        int v1_0 = 0;
        while (v0_7.hasNext()) {
            String v2_2 = ((String) v0_7.next());
            String v3_1 = new java.io.File(this.otaCacheDir(), v2_2);
            if (v3_1.exists()) {
                String v4_2 = v3_1.length();
                if (!v3_1.delete()) {
                    this.appendLog(ee.h("⚠️ 缓存文件删除失败：", v2_2));
                } else {
                    this.appendLog(s12.k("Ὕ1️ 已删除本地缓存：", v2_2, "（", this.formatSize(v4_2), "）"));
                    v1_0 = 1;
                }
            }
        }
        if ((v1_0 != 0) && (!(this.downloadState instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading))) {
            this.downloadState = com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a;
            this.downloadingSource = 0;
            this.renderDownloadState();
        }
        return;
    }

    private static final String factoryFileName_delegate$lambda$0()
    {
        return com.yunke.lib_http.download.DownloadUtil.INSTANCE.extractPureFileName("https://yk-apk.oss.yunkecn.com/AIOutBound/OTA/YunkeAudioGO-OTA-0.1.6.bin");
    }

    private static final String factoryVersion_delegate$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p1)
    {
        return b63.a(com.yunke.lib_call.ble.OtaUpgradeActivity.Companion, p1.getFactoryFileName());
    }

    private static final void filePickerLauncher$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.net.Uri p1)
    {
        if (p1 != null) {
            p0.handleFirmwareSelected(p1);
        }
        return;
    }

    private final String formatSize(long p3)
    {
        if (p3 < 1048576) {
            return String.format("%.1f KB", java.util.Arrays.copyOf(new Object[] {Float.valueOf((((float) p3) / 1149239296))}), 1));
        } else {
            return String.format("%.1f MB", java.util.Arrays.copyOf(new Object[] {Float.valueOf(((((float) p3) / 1149239296) / 1149239296))}), 1));
        }
    }

    private final String getFactoryFileName()
    {
        return ((String) this.factoryFileName$delegate.getValue());
    }

    private final String getFactoryVersion()
    {
        return ((String) this.factoryVersion$delegate.getValue());
    }

    private final String getOnlineFileName()
    {
        String v2_1 = this.onlineOtaUrl;
        if (v2_1 != null) {
            String v2_2 = com.yunke.lib_http.download.DownloadUtil.INSTANCE.extractPureFileName(v2_1);
            if ((v2_2 != null) && (!kotlin.text.StringsKt.isBlank(v2_2))) {
                return v2_2;
            }
        }
        return 0;
    }

    private final String getOnlineVersion()
    {
        int v0_1;
        int v0_0 = this.getOnlineFileName();
        int v1 = 0;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = b63.a(com.yunke.lib_call.ble.OtaUpgradeActivity.Companion, v0_0);
        }
        if (v0_1 != 0) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "0.0.0")) {
                v1 = v0_1;
            }
            if (v1 != 0) {
                return v1;
            }
        }
        return this.onlineOtaVersion;
    }

    public static synthetic void h(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$6(p0, p1);
        return;
    }

    private final void handleFirmwareSelected(android.net.Uri p7)
    {
        String v2_0 = this.resolveDisplayName(p7);
        if (v2_0 == null) {
            v2_0 = p7.getLastPathSegment();
            if (v2_0 == null) {
                v2_0 = "firmware.bin";
            }
        }
        int v3_0 = v2_0.toLowerCase(java.util.Locale.ROOT);
        v3_0.getClass();
        if (kotlin.text.StringsKt.u(v3_0, ".bin")) {
            int v7_3 = this.getContentResolver().openInputStream(p7);
            if (v7_3 != 0) {
                d63 v0_3 = b63.a(com.yunke.lib_call.ble.OtaUpgradeActivity.Companion, v2_0);
                int v3_2 = this.bleAudioBridge;
                android.widget.Toast v5 = 0;
                if (v3_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    v3_2 = 0;
                }
                if (!v3_2.d(v7_3, v2_0, v0_3)) {
                    android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.invalid_firmware_file), 0).show();
                } else {
                    int v7_8 = this.bleAudioBridge;
                    if (v7_8 != 0) {
                        v5 = v7_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    }
                    int v7_12 = ((aw) v5.b.b.getValue());
                    if ((v7_12 instanceof uv)) {
                        d63 v0_5 = d63.b;
                        this.currentFirmwareSource = v0_5;
                        this.updateFirmwareUI(((uv) v7_12).a, ((uv) v7_12).b, v0_5);
                        return;
                    }
                }
            }
            return;
        } else {
            android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.select_bin_firmware_file), 0).show();
            int v7_19 = new StringBuilder("❌ 文件格式错误：只支持 .bin 格式（当前：");
            v7_19.append(v2_0);
            v7_19.append("）");
            this.appendLog(v7_19.toString());
            return;
        }
    }

    private final String humanReadableError(Throwable p3)
    {
        String v0 = p3.getMessage();
        if (v0 == null) {
            v0 = "";
        }
        if (!kotlin.text.StringsKt.o(v0, "Canceled")) {
            if ((!kotlin.text.StringsKt.o(v0, "ENOSPC")) && (!kotlin.text.StringsKt.o(v0, "No space"))) {
                if ((!(p3 instanceof java.io.IOException)) || ((!kotlin.text.StringsKt.isBlank(v0)) && ((!kotlin.text.StringsKt.q(v0, "Unable to resolve host")) && (!kotlin.text.StringsKt.o(v0, "timeout"))))) {
                    if (!kotlin.text.StringsKt.isBlank(v0)) {
                        return v0;
                    } else {
                        return p3.getClass().getSimpleName();
                    }
                } else {
                    String v2_4 = this.getString(com.yunke.lib_common.R$string.ota_source_online_no_network);
                    v2_4.getClass();
                    return v2_4;
                }
            } else {
                String v2_5 = this.getString(com.yunke.lib_common.R$string.ota_source_online_storage_full);
                v2_5.getClass();
                return v2_5;
            }
        } else {
            String v2_6 = this.getString(com.yunke.lib_common.R$string.ota_source_online_canceled);
            v2_6.getClass();
            return v2_6;
        }
    }

    public static synthetic void i(com.yunke.lib_call.ble.OtaUpgradeActivity p0)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.appendLog$lambda$0(p0);
        return;
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p2, String p3)
    {
        p3.getClass();
        p2.runOnUiThread(new fb0(17, p2, p3));
        return kotlin.Unit.INSTANCE;
    }

    private static final void initData$lambda$0$0(com.yunke.lib_call.ble.OtaUpgradeActivity p0, String p1)
    {
        p0.appendLog(p1);
        return;
    }

    private final boolean isDownloading()
    {
        return (this.downloadState instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading);
    }

    private final boolean isOtaInProgress()
    {
        int v1_1 = this.bleAudioBridge;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v1_1 = 0;
        }
        int v1_9 = ((aw) v1_1.b.b.getValue());
        if ((!(v1_9 instanceof xv)) && ((!(v1_9 instanceof wv)) && (!(v1_9 instanceof zv)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic kotlin.Unit j(com.yunke.lib_call.ble.OtaUpgradeActivity p0, String p1)
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.initData$lambda$0(p0, p1);
    }

    public static synthetic void k(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.net.Uri p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.filePickerLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic void l(com.yunke.lib_call.ble.OtaUpgradeActivity p0, Throwable p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.startFirmwareDownload$lambda$2$0(p0, p1);
        return;
    }

    public static synthetic void m(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.lib_call.ble.OtaUpgradeActivity p0, com.yunke.module_api.bean.WHBAppVersionBean p1)
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.observeFirmwareVersion$lambda$0(p0, p1);
    }

    public static synthetic void o(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$1(p0, p1);
        return;
    }

    private final void observeFirmwareVersion()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.otaUpgradeViewModel;
        x53 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("otaUpgradeViewModel");
            v0_0 = 0;
        }
        v0_0.a.observe(this, new l32(13, new x53(this, 0)));
        androidx.lifecycle.MutableLiveData v0_1 = this.otaUpgradeViewModel;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("otaUpgradeViewModel");
        }
        v1_0.b.observe(this, new l32(13, new x53(this, 2)));
        return;
    }

    private static final kotlin.Unit observeFirmwareVersion$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p4, com.yunke.module_api.bean.WHBAppVersionBean p5)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle v0_0 = p5.getUrl();
        if (v0_0 != null) {
            if (kotlin.text.StringsKt.isBlank(v0_0)) {
                v0_0 = 0;
            }
            if (v0_0 != null) {
                p4.onlineOtaUrl = v0_0;
                p4.onlineOtaVersion = p5.getVersionName();
                String v5_2 = p4.getOnlineVersion();
                if (v5_2 == null) {
                    v5_2 = "0.0.0";
                }
                com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle v0_2 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) p4.viewBinding());
                if (v0_2 != null) {
                    com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle v0_3 = v0_2.tvSourceOnlineSubtitle;
                    if (v0_3 != null) {
                        v0_3.setText(p4.getString(com.yunke.lib_common.R$string.ota_source_online_subtitle_fmt, new Object[] {v5_2})));
                    }
                }
                if ((p4.downloadingSource == d63.a) && ((p4.downloadState instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed))) {
                    p4.downloadState = com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a;
                    p4.downloadingSource = 0;
                    p4 = p4.renderDownloadState();
                }
                p4.refreshLatestBadge().appendLog("✅ 已获取在线固件版本：v".concat(v5_2));
                return kotlin.Unit.INSTANCE;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit observeFirmwareVersion$lambda$1(com.yunke.lib_call.ble.OtaUpgradeActivity p1, String p2)
    {
        if (p2 == null) {
            p2 = "获取固件版本失败";
        }
        String v0_2 = p1.onlineOtaUrl;
        if ((v0_2 == null) || (kotlin.text.StringsKt.isBlank(v0_2))) {
            p1.downloadingSource = d63.a;
            p1.downloadState = new com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed(p2);
            p1 = p1.renderDownloadState();
        }
        p1.appendLog("❌ ".concat(p2));
        return kotlin.Unit.INSTANCE;
    }

    private final void observeOtaState()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new f63(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new h63(this, 0), 3, 0);
        return;
    }

    private static final void onBackPressed$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.content.DialogInterface p1, int p2)
    {
        p0.cancelDownload();
        super.onBackPressed();
        return;
    }

    private final java.io.File otaCacheDir()
    {
        boolean v0_0 = this.getExternalCacheDir();
        if (!v0_0) {
            v0_0 = this.getCacheDir();
        }
        java.io.File v2_1 = new java.io.File;
        v2_1(v0_0, "ota");
        if (!v2_1.exists()) {
            v2_1.mkdirs();
        }
        return v2_1;
    }

    public static synthetic void p(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.confirmAndStartUpgrade$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic void q(com.yunke.lib_call.ble.OtaUpgradeActivity p0, com.yunke.module_call.databinding.ActivityOtaUpgradeBinding p1, android.view.View p2)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$7(p0, p1, p2);
        return;
    }

    public static synthetic void r(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$5(p0, p1);
        return;
    }

    private final void refreshLatestBadge()
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v0_1 != null) {
            int v5_2;
            android.widget.TextView v1_1 = this.deviceCurrentVersion;
            int v2 = 0;
            if ((v1_1 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, this.getOnlineVersion()))) {
                v5_2 = 0;
            } else {
                v5_2 = 1;
            }
            int v4;
            if (v5_2 == 0) {
                v4 = 8;
            } else {
                v4 = 0;
            }
            v0_1.tvBadgeLatest.setVisibility(v4);
            if (v5_2 != 0) {
                v2 = 8;
            }
            v0_1.tvBadgeRecommended.setVisibility(v2);
            return;
        } else {
            return;
        }
    }

    private final void renderDownloadState()
    {
        this.renderOnlineCard();
        this.renderFactoryRow();
        return;
    }

    private final void renderFactoryRow()
    {
        android.widget.Button v0_1 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v0_1 != null) {
            int v1_10;
            if (this.downloadingSource != d63.c) {
                v1_10 = com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a;
            } else {
                v1_10 = this.downloadState;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_10, com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a)) {
                if (!(v1_10 instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading)) {
                    if (!(v1_10 instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed)) {
                        wq1.q();
                        return;
                    } else {
                        v0_1.btnSourceFactoryAction.setEnabled(1);
                        v0_1.btnSourceFactoryAction.setText(this.getString(com.yunke.lib_common.R$string.ota_source_online_action_retry));
                        return;
                    }
                } else {
                    v0_1.btnSourceFactoryAction.setEnabled(0);
                    v0_1.btnSourceFactoryAction.setText(this.getString(com.yunke.lib_common.R$string.ota_source_factory_downloading_fmt, new Object[] {Integer.valueOf(((com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading) v1_10).a)})));
                    return;
                }
            } else {
                v0_1.btnSourceFactoryAction.setEnabled(1);
                v0_1.btnSourceFactoryAction.setText(this.getString(com.yunke.lib_common.R$string.ota_source_factory_action));
                return;
            }
        } else {
            return;
        }
    }

    private final void renderOnlineCard()
    {
        String v0_1 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v0_1 != null) {
            Object[] v1_9;
            if (this.downloadingSource != d63.a) {
                v1_9 = com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a;
            } else {
                v1_9 = this.downloadState;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_9, com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a)) {
                if (!(v1_9 instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading)) {
                    if (!(v1_9 instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed)) {
                        wq1.q();
                        return;
                    } else {
                        v0_1.btnSourceOnlineAction.setVisibility(0);
                        v0_1.btnSourceOnlineAction.setText(this.getString(com.yunke.lib_common.R$string.ota_source_online_action_retry));
                        v0_1.layoutSourceOnlineProgress.setVisibility(8);
                        v0_1.tvSourceOnlineError.setVisibility(0);
                        v0_1.tvSourceOnlineError.setText(((com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed) v1_9).a);
                        return;
                    }
                } else {
                    Object[] v1_5;
                    v0_1.btnSourceOnlineAction.setVisibility(8);
                    v0_1.layoutSourceOnlineProgress.setVisibility(0);
                    v0_1.tvSourceOnlineError.setVisibility(8);
                    Object[] v1_2 = ((com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading) v1_9);
                    android.widget.Button v2_8 = v1_2.a;
                    android.widget.TextView v3_1 = v1_2.c;
                    if (v3_1 <= 0) {
                        v1_5 = this.getString(com.yunke.lib_common.R$string.ota_unknown_size);
                        v1_5.getClass();
                    } else {
                        v1_5 = this.formatSize(v3_1);
                    }
                    v0_1.tvSourceOnlineProgressText.setText(this.getString(com.yunke.lib_common.R$string.ota_source_online_downloading_fmt, new Object[] {Integer.valueOf(v2_8), v1_5})));
                    v0_1.progressSourceOnline.setProgress(v2_8);
                    return;
                }
            } else {
                v0_1.btnSourceOnlineAction.setVisibility(0);
                v0_1.btnSourceOnlineAction.setText(this.getString(com.yunke.lib_common.R$string.ota_source_online_action_download));
                v0_1.layoutSourceOnlineProgress.setVisibility(8);
                v0_1.tvSourceOnlineError.setVisibility(8);
                return;
            }
        } else {
            return;
        }
    }

    private final String resolveDisplayName(android.net.Uri p9)
    {
        try {
            String v9_1 = this.getContentResolver().query(p9, new String[] {"_display_name"}), 0, 0, 0);
        } catch (Throwable v0_5) {
            String v9_2 = v0_5;
            String v8_1 = this.getTAG();
            v8_1.getClass();
            ec4.n("解析文件名失败: ", v9_2.getMessage(), v8_1);
            return 0;
        }
        if (v9_1 == null) {
            return 0;
        } else {
            try {
                Throwable v0_4;
                if (!v9_1.moveToFirst()) {
                    v0_4 = 0;
                } else {
                    Throwable v0_1 = v9_1.getColumnIndex("_display_name");
                    if (v0_1 < null) {
                    } else {
                        v0_4 = v9_1.getString(v0_1);
                    }
                }
            } catch (Throwable v0_2) {
                Throwable v2_1 = v0_2;
                try {
                    throw v2_1;
                } catch (Throwable v0_3) {
                    kotlin.io.CloseableKt.closeFinally(v9_1, v2_1);
                    throw v0_3;
                }
            }
            kotlin.io.CloseableKt.closeFinally(v9_1, 0);
            return v0_4;
        }
    }

    public static synthetic void s(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.onBackPressed$lambda$0(p0, p1, p2);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        String v1_0 = p0.bleAudioBridge;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v1_0 = 0;
        }
        v1_0.a();
        p0.appendLog("ὐd 正在查询设备信息...");
        return;
    }

    private static final void setListener$lambda$1(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        p0.startFirmwareDownload(d63.a);
        return;
    }

    private static final void setListener$lambda$2(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        p0.cancelDownload();
        return;
    }

    private static final void setListener$lambda$3(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        p0.startFirmwareDownload(d63.c);
        return;
    }

    private static final void setListener$lambda$4(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        p0.filePickerLauncher.a("application/octet-stream");
        return;
    }

    private static final void setListener$lambda$5(com.yunke.lib_call.ble.OtaUpgradeActivity p3, android.view.View p4)
    {
        int v4_0 = p3.bleAudioBridge;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v4_0 = 0;
        }
        int v4_4 = v4_0.b;
        v4_4.e = 0;
        v4_4.f = 0;
        v4_4.g = "0.0.0";
        v4_4.a.setValue(vv.a);
        p3.currentFirmwareSource = 0;
        p3.updateFirmwareUI(0, 0, 0).deleteCachedFirmwareFiles();
        return;
    }

    private static final void setListener$lambda$6(com.yunke.lib_call.ble.OtaUpgradeActivity p3, android.view.View p4)
    {
        boolean v4_0 = p3.bleAudioBridge;
        String v0_0 = 0;
        if (!v4_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v4_0 = 0;
        }
        boolean v4_1 = ((aw) v4_0.b.b.getValue());
        if (!(v4_1 instanceof uv)) {
            if ((!(v4_1 instanceof xv)) && ((!(v4_1 instanceof wv)) && (!(v4_1 instanceof zv)))) {
                if ((!(v4_1 instanceof yv)) && ((!(v4_1 instanceof tv)) && (!(v4_1 instanceof sv)))) {
                    return;
                } else {
                    String v3_1 = p3.bleAudioBridge;
                    if (v3_1 != null) {
                        v0_0 = v3_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    }
                    v0_0.c();
                    return;
                }
            } else {
                String v3_2 = p3.bleAudioBridge;
                if (v3_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    v3_2 = 0;
                }
                boolean v4_3 = v3_2.b;
                v4_3.a();
                v4_3.s = 1;
                boolean v2_6 = v4_3.r;
                if (v2_6) {
                    v2_6.interrupt();
                }
                v4_3.r = 0;
                if (v4_3.d()) {
                    String v0_2 = new byte[1];
                    v0_2[0] = -93;
                    v4_3.h("OTA_ABORT", v0_2);
                }
                v4_3.e("⚠️ OTA 已中止");
                v4_3.a.setValue(sv.a);
                v4_3.i = 0;
                v4_3.o = 0;
                v3_2.f.setValue(Boolean.FALSE);
                android.util.Log.i("BleAudioBridge", "abortOta: 退出 OTA 模式");
                return;
            }
        } else {
            p3.confirmAndStartUpgrade();
            return;
        }
    }

    private static final void setListener$lambda$7(com.yunke.lib_call.ble.OtaUpgradeActivity p0, com.yunke.module_call.databinding.ActivityOtaUpgradeBinding p1, android.view.View p2)
    {
        p0.logBuilder.clear();
        p1.tvLogs.setText("");
        return;
    }

    private final void setSourceCardsEnabled(boolean p5)
    {
        android.widget.Button v4_2 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v4_2 != null) {
            int v3_0;
            v4_2.cardSourceOnline.setEnabled(p5);
            v4_2.cardSourceOnline.setClickable(p5);
            int v1 = 1056964608;
            if (!p5) {
                v3_0 = 1056964608;
            } else {
                v3_0 = 1065353216;
            }
            int v3_1;
            v4_2.cardSourceOnline.setAlpha(v3_0);
            v4_2.btnSourceOnlineAction.setEnabled(p5);
            v4_2.cardSourceLocal.setEnabled(p5);
            v4_2.cardSourceLocal.setClickable(p5);
            if (!p5) {
                v3_1 = 1056964608;
            } else {
                v3_1 = 1065353216;
            }
            v4_2.cardSourceLocal.setAlpha(v3_1);
            v4_2.btnSelectFirmware.setEnabled(p5);
            v4_2.layoutSourceFactory.setEnabled(p5);
            v4_2.layoutSourceFactory.setClickable(p5);
            if (p5) {
                v1 = 1065353216;
            }
            v4_2.layoutSourceFactory.setAlpha(v1);
            v4_2.btnSourceFactoryAction.setEnabled(p5);
            return;
        } else {
            return;
        }
    }

    private final void showSuccessDialogAndFinish()
    {
        android.app.AlertDialog v0_0 = this.successDialog;
        if (((v0_0 == null) || (v0_0.isShowing() != 1)) && ((!this.isFinishing()) && (!this.isDestroyed()))) {
            this.successDialog = new android.app.AlertDialog$Builder(this).setTitle(com.yunke.lib_common.R$string.ota_success_dialog_title).setMessage(com.yunke.lib_common.R$string.ota_success_dialog_message).setCancelable(0).setPositiveButton(com.yunke.lib_common.R$string.ota_dialog_confirm, new z53(this, 2)).show();
        }
        return;
    }

    private static final void showSuccessDialogAndFinish$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.content.DialogInterface p1, int p2)
    {
        int v1_0 = p0.bleAudioBridge;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v1_0 = 0;
        }
        v1_0.c();
        p0.finish();
        return;
    }

    private final void startFirmwareDownload(d63 p13)
    {
        if ((!this.isOtaInProgress()) && (!this.isDownloading())) {
            int v0_4 = this.bleAudioBridge;
            if (v0_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v0_4 = 0;
            }
            if ((v0_4.b.b.getValue() instanceof uv)) {
                int v0_11 = this.bleAudioBridge;
                if (v0_11 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    v0_11 = 0;
                }
                int v0_12 = v0_11.b;
                v0_12.e = 0;
                v0_12.f = 0;
                v0_12.g = "0.0.0";
                v0_12.a.setValue(vv.a);
                this.currentFirmwareSource = 0;
                this.updateFirmwareUI(0, 0, 0);
            }
            int v0_17;
            if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isOutbotBtMode()) {
                v0_17 = "https://yk-apk.oss.yunkecn.com/AIOutBound/OTA/YunkeAudioGO-OTA-0.1.6.bin";
            } else {
                v0_17 = "https://yk-livem-cdn.yunkecn.com/version/20260714/outbot_bt_1.0.1_ota.bin";
            }
            String v1_3 = d63.c;
            if (p13 != v1_3) {
                v0_17 = this.onlineOtaUrl;
            }
            if ((v0_17 != 0) && (!kotlin.text.StringsKt.isBlank(v0_17))) {
                String v1_4;
                if (p13 != v1_3) {
                    v1_4 = this.getOnlineFileName();
                } else {
                    v1_4 = this.getFactoryFileName();
                }
                if ((v1_4 != null) && (!kotlin.text.StringsKt.isBlank(v1_4))) {
                    java.io.File v5_2 = new java.io.File(this.otaCacheDir(), v1_4);
                    if (v5_2.exists()) {
                        String v2_3 = v5_2.length();
                        if (v5_2.delete()) {
                            this.appendLog(s12.k("ᾟ9 已清理本地旧缓存：", v5_2.getName(), "（", this.formatSize(v2_3), "）"));
                        }
                    }
                    String v2_9;
                    if (!kotlin.text.StringsKt.p(v0_17, 63)) {
                        v2_9 = "?";
                    } else {
                        v2_9 = "&";
                    }
                    com.yunke.lib_http.download.DownloadUtil v3_5 = System.currentTimeMillis();
                    qh v6_7 = new StringBuilder();
                    v6_7.append(v0_17);
                    v6_7.append(v2_9);
                    v6_7.append("_t=");
                    v6_7.append(v3_5);
                    String v4_3 = v6_7.toString();
                    this.downloadingSource = p13;
                    this.downloadState = new com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading(0, 0, -1);
                    this.renderDownloadState();
                    this.appendLog("ἱ0 开始下载：".concat(v1_4));
                    this.downloadTask = com.yunke.lib_http.download.DownloadUtil.INSTANCE.startWithProgress(v4_3, v5_2, new qh(this, 18), new u(17, this, p13), new x53(this, 3));
                    return;
                } else {
                    this.downloadingSource = p13;
                    this.downloadState = new com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed("固件下载地址无效");
                    this.renderDownloadState();
                    this.appendLog("❌ 固件下载地址无效：".concat(v0_17));
                    return;
                }
            } else {
                this.downloadingSource = d63.a;
                this.downloadState = new com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed("正在获取在线固件地址，请稍后重试");
                this.renderDownloadState();
                this.appendLog("⏳ 正在获取在线固件地址...");
                int v12_1 = this.otaUpgradeViewModel;
                if (v12_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("otaUpgradeViewModel");
                    v12_1 = 0;
                }
                if (!v12_1.c) {
                    v12_1.c = 1;
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v12_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new k63(v12_1, 0), 2, 0);
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit startFirmwareDownload$lambda$0(com.yunke.lib_call.ble.OtaUpgradeActivity p8, long p9, long p11)
    {
        int v0_2;
        if (p11 <= 0) {
            v0_2 = 0;
        } else {
            v0_2 = ((int) ((100 * p9) / p11));
        }
        p8.runOnUiThread(new y53(p8, v0_2, p9, p11));
        return kotlin.Unit.INSTANCE;
    }

    private static final void startFirmwareDownload$lambda$0$0(com.yunke.lib_call.ble.OtaUpgradeActivity p6, int p7, long p8, long p10)
    {
        p6.downloadState = new com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading(p7, p8, p10);
        p6.renderDownloadState();
        return;
    }

    private static final kotlin.Unit startFirmwareDownload$lambda$1(com.yunke.lib_call.ble.OtaUpgradeActivity p2, d63 p3, java.io.File p4)
    {
        p4.getClass();
        p2.runOnUiThread(new br(p2, p4, p3, 10));
        return kotlin.Unit.INSTANCE;
    }

    private static final void startFirmwareDownload$lambda$1$0(com.yunke.lib_call.ble.OtaUpgradeActivity p5, java.io.File p6, d63 p7)
    {
        void v5_1 = p5.appendLog(s12.k("✅ 下载完成：", p6.getName(), "（", p5.formatSize(p6.length()), "）"));
        v5_1.downloadState = com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Idle.a;
        v5_1.downloadingSource = 0;
        v5_1.renderDownloadState().applyDownloadedFirmware(p6, p7);
        return;
    }

    private static final kotlin.Unit startFirmwareDownload$lambda$2(com.yunke.lib_call.ble.OtaUpgradeActivity p2, Throwable p3)
    {
        p3.getClass();
        p2.runOnUiThread(new fb0(16, p2, p3));
        return kotlin.Unit.INSTANCE;
    }

    private static final void startFirmwareDownload$lambda$2$0(com.yunke.lib_call.ble.OtaUpgradeActivity p1, Throwable p2)
    {
        String v2_1 = p1.humanReadableError(p2);
        p1.downloadState = new com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed(v2_1);
        void v1_1 = p1.renderDownloadState();
        v1_1.appendLog(ee.h("❌ ", v1_1.getString(com.yunke.lib_common.R$string.ota_source_online_download_failed_fmt, new Object[] {v2_1}))));
        return;
    }

    public static synthetic void t(com.yunke.lib_call.ble.OtaUpgradeActivity p0, int p1, long p2, long p4)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.startFirmwareDownload$lambda$0$0(p0, p1, p2, p4);
        return;
    }

    private final void triggerInitialVersionQuery()
    {
        String v0_0 = this.bleAudioBridge;
        pq v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_0 = 0;
        }
        if (!v0_0.a.M) {
            this.appendLog("⏳ 等待设备鉴权完成后再查询设备信息...");
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new j63(this, 0), 3, 0);
            return;
        } else {
            pq v9_1 = this.bleAudioBridge;
            if (v9_1 != null) {
                v2 = v9_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            }
            v2.a();
            return;
        }
    }

    public static synthetic String u()
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.factoryFileName_delegate$lambda$0();
    }

    private final void updateFirmwareUI(String p5, int p6, d63 p7)
    {
        com.yunke.module_call.databinding.ActivityOtaUpgradeBinding v0_1 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v0_1 != null) {
            if ((p5 == 0) || (p6 <= 0)) {
                v0_1.layoutFirmwareSources.setVisibility(0);
                v0_1.layoutFirmwareInfo.setVisibility(8);
                return;
            } else {
                v0_1.layoutFirmwareSources.setVisibility(8);
                v0_1.layoutFirmwareInfo.setVisibility(0);
                v0_1.tvFirmwareName.setText(p5);
                v0_1.tvFirmwareSize.setText(String.format("大小: %.1f KB · v%s", java.util.Arrays.copyOf(new Object[] {Float.valueOf((((float) p6) / 1149239296)), b63.a(com.yunke.lib_call.ble.OtaUpgradeActivity.Companion, p5)}), 2)));
                if (p7 == 0) {
                    p7 = this.currentFirmwareSource;
                    if (p7 == 0) {
                        p7 = d63.b;
                    }
                }
                int v5_5 = p7.ordinal();
                if (v5_5 == 0) {
                    v0_1.tvFirmwareSourceBadge.setVisibility(0);
                    v0_1.tvFirmwareSourceBadge.setText(this.getString(com.yunke.lib_common.R$string.ota_source_badge_online));
                    v0_1.tvFirmwareSourceBadge.setBackgroundResource(com.yunke.module_call.R$drawable.shape_badge_source_online);
                    return;
                } else {
                    if (v5_5 == 1) {
                        v0_1.tvFirmwareSourceBadge.setVisibility(0);
                        v0_1.tvFirmwareSourceBadge.setText(this.getString(com.yunke.lib_common.R$string.ota_source_badge_local));
                        v0_1.tvFirmwareSourceBadge.setBackgroundResource(com.yunke.module_call.R$drawable.shape_badge_source_local);
                        return;
                    } else {
                        if (v5_5 != 2) {
                            wq1.q();
                            return;
                        } else {
                            v0_1.tvFirmwareSourceBadge.setVisibility(0);
                            v0_1.tvFirmwareSourceBadge.setText(this.getString(com.yunke.lib_common.R$string.ota_source_badge_factory));
                            v0_1.tvFirmwareSourceBadge.setBackgroundResource(com.yunke.module_call.R$drawable.shape_badge_source_local);
                            return;
                        }
                    }
                }
            }
        } else {
            return;
        }
    }

    private final void updateOtaStateUI(aw p11)
    {
        int v0_3 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v0_3 != 0) {
            if (!(p11 instanceof vv)) {
                if (!(p11 instanceof uv)) {
                    if (!(p11 instanceof xv)) {
                        if (!(p11 instanceof wv)) {
                            if (!(p11 instanceof zv)) {
                                if (!(p11 instanceof yv)) {
                                    if (!(p11 instanceof tv)) {
                                        if (!(p11 instanceof sv)) {
                                            wq1.q();
                                            return;
                                        } else {
                                            v0_3.tvStatus.setText("已中止");
                                            v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#FF9800"));
                                            v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#FF9800"));
                                            v0_3.tvSpeed.setText("");
                                            v0_3.tvProgressDetail.setText("升级已中止");
                                            v0_3.btnStart.setEnabled(1);
                                            v0_3.btnStart.setText("重新开始");
                                            v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_reset);
                                            this.setSourceCardsEnabled(1);
                                            return;
                                        }
                                    } else {
                                        v0_3.tvStatus.setText("升级失败");
                                        v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#F44336"));
                                        v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#F44336"));
                                        v0_3.tvSpeed.setText("");
                                        v0_3.tvProgressDetail.setText(((tv) p11).a);
                                        v0_3.tvProgressPercent.setTextColor(android.graphics.Color.parseColor("#F44336"));
                                        v0_3.btnStart.setEnabled(1);
                                        v0_3.btnStart.setText("重新开始");
                                        v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_reset);
                                        this.setSourceCardsEnabled(1);
                                        return;
                                    }
                                } else {
                                    v0_3.tvStatus.setText("升级成功！");
                                    v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#4CAF50"));
                                    v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#4CAF50"));
                                    v0_3.tvSpeed.setText("");
                                    v0_3.progressBar.setProgress(100);
                                    v0_3.tvProgressDetail.setText("设备将自动重启");
                                    v0_3.tvProgressPercent.setText("100%");
                                    v0_3.tvProgressPercent.setTextColor(android.graphics.Color.parseColor("#4CAF50"));
                                    v0_3.btnStart.setEnabled(0);
                                    v0_3.btnStart.setText(this.getString(com.yunke.lib_common.R$string.ota_success_dialog_title));
                                    v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_reset);
                                    this.setSourceCardsEnabled(0);
                                    this.showSuccessDialogAndFinish();
                                    return;
                                }
                            } else {
                                v0_3.tvStatus.setText("正在验证...");
                                v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#2196F3"));
                                v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#2196F3"));
                                v0_3.tvSpeed.setText("");
                                v0_3.progressBar.setProgress(100);
                                v0_3.tvProgressDetail.setText("正在验证固件...");
                                v0_3.tvProgressPercent.setText("100%");
                                v0_3.tvProgressPercent.setTextColor(android.graphics.Color.parseColor("#2196F3"));
                                v0_3.btnStart.setEnabled(1);
                                v0_3.btnStart.setText("中止升级");
                                v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_abort);
                                this.setSourceCardsEnabled(0);
                                return;
                            }
                        } else {
                            v0_3.tvStatus.setText("正在传输...");
                            v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#FF9800"));
                            v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#FF9800"));
                            String v2_3 = ((wv) p11).a;
                            v0_3.tvSpeed.setText(String.format("%.1f KB/s", java.util.Arrays.copyOf(new Object[] {Float.valueOf(((wv) p11).d)}), 1)));
                            v0_3.progressBar.setProgress(v2_3);
                            String v1_16 = v0_3.tvProgressDetail;
                            String v3_6 = ((wv) p11).b;
                            android.widget.Button v11_21 = ((wv) p11).c;
                            int v6_3 = new StringBuilder();
                            v6_3.append(v3_6);
                            v6_3.append(" / ");
                            v6_3.append(v11_21);
                            v6_3.append(" 包");
                            v1_16.setText(v6_3.toString());
                            android.widget.Button v11_24 = v0_3.tvProgressPercent;
                            String v1_19 = new StringBuilder();
                            v1_19.append(v2_3);
                            v1_19.append("%");
                            v11_24.setText(v1_19.toString());
                            v0_3.tvProgressPercent.setTextColor(android.graphics.Color.parseColor("#FF9800"));
                            v0_3.btnStart.setEnabled(1);
                            v0_3.btnStart.setText("中止升级");
                            v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_abort);
                            this.setSourceCardsEnabled(0);
                            return;
                        }
                    } else {
                        v0_3.tvStatus.setText("正在启动...");
                        v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#FF9800"));
                        v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#FF9800"));
                        v0_3.tvSpeed.setText("");
                        v0_3.progressBar.setProgress(0);
                        v0_3.tvProgressDetail.setText("正在启动...");
                        v0_3.tvProgressPercent.setText("0%");
                        v0_3.btnStart.setEnabled(1);
                        v0_3.btnStart.setText("中止升级");
                        v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_abort);
                        this.setSourceCardsEnabled(0);
                        return;
                    }
                } else {
                    v0_3.tvStatus.setText("准备就绪");
                    v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#2196F3"));
                    v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#2196F3"));
                    v0_3.tvSpeed.setText("");
                    v0_3.progressBar.setProgress(0);
                    v0_3.tvProgressDetail.setText("点击开始升级");
                    v0_3.tvProgressPercent.setText("0%");
                    v0_3.btnStart.setEnabled(1);
                    v0_3.btnStart.setText("开始升级");
                    v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_start);
                    this.setSourceCardsEnabled(1);
                    return;
                }
            } else {
                v0_3.tvStatus.setText("等待开始");
                v0_3.tvStatus.setTextColor(android.graphics.Color.parseColor("#757575"));
                v0_3.ivStatusIcon.setColorFilter(android.graphics.Color.parseColor("#757575"));
                v0_3.tvSpeed.setText("");
                v0_3.progressBar.setProgress(0);
                v0_3.tvProgressDetail.setText("选择固件文件开始升级");
                v0_3.tvProgressPercent.setText("0%");
                v0_3.btnStart.setEnabled(0);
                v0_3.btnStart.setText("请先选择固件");
                v0_3.btnStart.setBackgroundResource(com.yunke.module_call.R$drawable.shape_button_ota_start);
                this.setSourceCardsEnabled(1);
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic void v(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.setListener$lambda$3(p0, p1);
        return;
    }

    public static synthetic void w(com.yunke.lib_call.ble.OtaUpgradeActivity p0, String p1)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.initData$lambda$0$0(p0, p1);
        return;
    }

    public static synthetic void x(com.yunke.lib_call.ble.OtaUpgradeActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.showSuccessDialogAndFinish$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit y(com.yunke.lib_call.ble.OtaUpgradeActivity p0, long p1, long p3)
    {
        return com.yunke.lib_call.ble.OtaUpgradeActivity.startFirmwareDownload$lambda$0(p0, p1, p3);
    }

    public static synthetic void z(com.yunke.lib_call.ble.OtaUpgradeActivity p0, d63 p1, java.io.File p2)
    {
        com.yunke.lib_call.ble.OtaUpgradeActivity.startFirmwareDownload$lambda$1$0(p0, p2, p1);
        return;
    }

    public void initData()
    {
        android.widget.TextView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            String v1_6 = this.getString(com.yunke.lib_common.R$string.firmware_upgrade);
            v1_6.getClass();
            v0_0.setTitleText(v1_6);
        }
        android.widget.TextView v0_32 = this.getToolBarView();
        if (v0_32 != null) {
            v0_32.setAddResource(0);
        }
        android.widget.TextView v0_9 = this.getToolBarView();
        if (v0_9 != null) {
            v0_9.setSettingResource(0);
        }
        this.otaUpgradeViewModel = ((com.yunke.lib_call.ble.OtaUpgradeViewModel) new androidx.lifecycle.ViewModelProvider(this).get(com.yunke.lib_call.ble.OtaUpgradeViewModel));
        android.widget.TextView v0_15 = pq.o.l(this);
        this.bleAudioBridge = v0_15;
        if (v0_15.a.Q()) {
            android.widget.TextView v0_18 = this.bleAudioBridge;
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v0_18 = 0;
            }
            android.widget.TextView v0_22 = ((aw) v0_18.b.b.getValue());
            if (((v0_22 instanceof yv)) || (((v0_22 instanceof tv)) || ((v0_22 instanceof sv)))) {
                android.widget.TextView v0_24 = this.bleAudioBridge;
                if (v0_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    v0_24 = 0;
                }
                v0_24.c();
            }
            android.widget.TextView v0_25 = this.bleAudioBridge;
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v0_25 = 0;
            }
            v0_25.b.B = new x53(this, 1);
            this.observeFirmwareVersion();
            android.widget.TextView v0_27 = this.otaUpgradeViewModel;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("otaUpgradeViewModel");
                v0_27 = 0;
            }
            if (!v0_27.c) {
                v0_27.c = 1;
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_27), kotlinx.coroutines.Dispatchers.getIO(), 0, new k63(v0_27, 0), 2, 0);
            }
            android.widget.TextView v0_30 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
            if (v0_30 != null) {
                android.widget.TextView v0_31 = v0_30.tvSourceOnlineSubtitle;
                if (v0_31 != null) {
                    v0_31.setText(this.getString(com.yunke.lib_common.R$string.ota_source_online_subtitle_fmt, new Object[] {"获取中"})));
                }
            }
            if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isOutbotBtMode()) {
                android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
                if (v0_1 != null) {
                    android.widget.TextView v0_2 = v0_1.tvSourceFactoryTitle;
                    if (v0_2 != null) {
                        v0_2.setText(this.getString(com.yunke.lib_common.R$string.ota_source_factory_title_fmt, new Object[] {this.getFactoryVersion()})));
                    }
                }
            } else {
                android.widget.TextView v0_4 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
                if (v0_4 != null) {
                    android.widget.TextView v0_5 = v0_4.layoutSourceFactory;
                    if (v0_5 != null) {
                        v0_5.setVisibility(8);
                    }
                }
            }
            this.renderDownloadState();
            this.observeOtaState();
            this.triggerInitialVersionQuery();
            return;
        } else {
            android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.bluetooth_device_not_connected), 0).show();
            this.finish();
            return;
        }
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onBackPressed()
    {
        if (!this.isOtaInProgress()) {
            if (!this.isDownloading()) {
                super.onBackPressed();
                return;
            } else {
                new android.app.AlertDialog$Builder(this).setMessage(com.yunke.lib_common.R$string.ota_cancel_download_on_back).setPositiveButton(com.yunke.lib_common.R$string.ota_dialog_confirm, new z53(this, 0)).setNegativeButton(com.yunke.lib_common.R$string.ota_dialog_cancel, 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.ota_upgrading_do_not_exit), 0).show();
            return;
        }
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.getWindow().setStatusBarColor(-1);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        int v0_0 = this.downloadTask;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.downloadTask = 0;
        android.app.AlertDialog v1_0 = this.bleAudioBridge;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v1_0 = 0;
        }
        v1_0.b.B = 0;
        android.app.AlertDialog v1_2 = this.successDialog;
        if (v1_2 != null) {
            v1_2.dismiss();
        }
        this.successDialog = 0;
        return;
    }

    public void setListener()
    {
        com.yunke.module_call.databinding.ActivityOtaUpgradeBinding v0_1 = ((com.yunke.module_call.databinding.ActivityOtaUpgradeBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.btnRefresh.setOnClickListener(new a63(this, 0));
            android.widget.Button v1_0 = new a63(this, 1);
            v0_1.cardSourceOnline.setOnClickListener(v1_0);
            v0_1.btnSourceOnlineAction.setOnClickListener(v1_0);
            v0_1.btnSourceOnlineCancel.setOnClickListener(new a63(this, 2));
            if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isOutbotBtMode()) {
                android.widget.Button v1_5 = new a63(this, 3);
                v0_1.layoutSourceFactory.setOnClickListener(v1_5);
                v0_1.btnSourceFactoryAction.setOnClickListener(v1_5);
            }
            android.widget.Button v1_7 = new a63(this, 4);
            v0_1.cardSourceLocal.setOnClickListener(v1_7);
            v0_1.btnSelectFirmware.setOnClickListener(v1_7);
            v0_1.btnClearFirmware.setOnClickListener(new a63(this, 5));
            v0_1.btnStart.setOnClickListener(new a63(this, 6));
            v0_1.btnClearLogs.setOnClickListener(new dt1(3, this, v0_1));
            return;
        } else {
            return;
        }
    }
}

package com.yunke.lib_call.ble;
public final class BleDeviceActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    public static final du Companion = None;
    private static final long GRACE_WAIT_MS = 700;
    private static final long LOCAL_HFP_CHECK_DELAY_MS = 2500;
    private static final int OUTBOT_BT_MAX_RECONNECT_ATTEMPTS = 60;
    private static final int REQUEST_PERMISSIONS = 1001;
    private static final long SNAPSHOT_ATTEMPT_TIMEOUT_MS = 900;
    private static final int SNAPSHOT_MAX_ATTEMPTS = 3;
    private static final long SNAPSHOT_POLL_MS = 50;
    private static final long SPEED_UPDATE_INTERVAL_MS = 1000;
    private static final long SYS_STATUS_POLL_INTERVAL_MS = 5000;
    private static final String TAG = "BleDeviceActivity";
    private ev adapter;
    private kotlin.jvm.functions.Function2 authFailedCallback;
    private boolean autoConnectArmed;
    private pq bleAudioBridge;
    private int hfpBattery;
    private int hfpCall;
    private int hfpCallSetup;
    private String hfpDeviceSerial;
    private String hfpOperator;
    private String hfpPeerName;
    private int hfpSignal;
    private int hfpSlcState;
    private volatile boolean hfpSnapshotComplete;
    private kotlinx.coroutines.Job hfpSnapshotJob;
    private boolean hpJackEverDetected;
    private boolean isBleAuthenticated;
    private boolean isOutbotBtDevice;
    private long lastRxBytes;
    private long lastSpeedUpdateTime;
    private long lastTxBytes;
    private kotlinx.coroutines.Job localHfpCheckJob;
    private volatile boolean outbotHfpPromptShown;
    private kotlinx.coroutines.Job speedUpdateJob;
    private volatile boolean sppPermissionDialogShown;
    private kotlinx.coroutines.Job sysStatusPollJob;
    private final int totalInternalRamKB;

    static BleDeviceActivity()
    {
        com.yunke.lib_call.ble.BleDeviceActivity.Companion = new du();
        return;
    }

    public BleDeviceActivity()
    {
        this.totalInternalRamKB = 349;
        this.autoConnectArmed = 1;
        this.hfpSlcState = -1;
        this.hfpCall = -1;
        this.hfpCallSetup = -1;
        this.hfpSignal = -1;
        this.hfpBattery = -1;
        return;
    }

    public static final synthetic ev access$getAdapter$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.adapter;
    }

    public static final synthetic boolean access$getAutoConnectArmed$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.autoConnectArmed;
    }

    public static final synthetic pq access$getBleAudioBridge$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.bleAudioBridge;
    }

    public static final synthetic String access$getHfpDeviceSerial$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.hfpDeviceSerial;
    }

    public static final synthetic int access$getHfpSlcState$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.hfpSlcState;
    }

    public static final synthetic boolean access$getHfpSnapshotComplete$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.hfpSnapshotComplete;
    }

    public static final synthetic long access$getLastRxBytes$p(com.yunke.lib_call.ble.BleDeviceActivity p2)
    {
        return p2.lastRxBytes;
    }

    public static final synthetic long access$getLastSpeedUpdateTime$p(com.yunke.lib_call.ble.BleDeviceActivity p2)
    {
        return p2.lastSpeedUpdateTime;
    }

    public static final synthetic long access$getLastTxBytes$p(com.yunke.lib_call.ble.BleDeviceActivity p2)
    {
        return p2.lastTxBytes;
    }

    public static final synthetic boolean access$getOutbotHfpPromptShown$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.outbotHfpPromptShown;
    }

    public static final synthetic boolean access$getSppPermissionDialogShown$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.sppPermissionDialogShown;
    }

    public static final synthetic String access$getTAG(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic boolean access$isOutbotBtDevice$p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.isOutbotBtDevice;
    }

    public static final synthetic boolean access$isOutbotHfpName(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1, String p2)
    {
        return p0.isOutbotHfpName(p1, p2);
    }

    public static final synthetic boolean access$isUsbAudioConnected(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.isUsbAudioConnected();
    }

    public static final synthetic boolean access$isUsbLinkActive(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return p0.isUsbLinkActive();
    }

    public static final synthetic void access$onDeviceTypeResolved(com.yunke.lib_call.ble.BleDeviceActivity p0, xs p1)
    {
        p0.onDeviceTypeResolved(p1);
        return;
    }

    public static final synthetic void access$onPhoneEvent(com.yunke.lib_call.ble.BleDeviceActivity p0, pq1 p1)
    {
        p0.onPhoneEvent(p1);
        return;
    }

    public static final synthetic void access$queryLocalHfpDevices(com.yunke.lib_call.ble.BleDeviceActivity p0, kotlin.jvm.functions.Function1 p1)
    {
        p0.queryLocalHfpDevices(p1);
        return;
    }

    public static final synthetic void access$scheduleHfpSnapshot(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1)
    {
        p0.scheduleHfpSnapshot(p1);
        return;
    }

    public static final synthetic void access$setAutoConnectArmed$p(com.yunke.lib_call.ble.BleDeviceActivity p0, boolean p1)
    {
        p0.autoConnectArmed = p1;
        return;
    }

    public static final synthetic void access$setBleAuthenticated$p(com.yunke.lib_call.ble.BleDeviceActivity p0, boolean p1)
    {
        p0.isBleAuthenticated = p1;
        return;
    }

    public static final synthetic void access$setHpJackEverDetected$p(com.yunke.lib_call.ble.BleDeviceActivity p0, boolean p1)
    {
        p0.hpJackEverDetected = p1;
        return;
    }

    public static final synthetic void access$setLastRxBytes$p(com.yunke.lib_call.ble.BleDeviceActivity p0, long p1)
    {
        p0.lastRxBytes = p1;
        return;
    }

    public static final synthetic void access$setLastSpeedUpdateTime$p(com.yunke.lib_call.ble.BleDeviceActivity p0, long p1)
    {
        p0.lastSpeedUpdateTime = p1;
        return;
    }

    public static final synthetic void access$setLastTxBytes$p(com.yunke.lib_call.ble.BleDeviceActivity p0, long p1)
    {
        p0.lastTxBytes = p1;
        return;
    }

    public static final synthetic void access$setOutbotHfpPromptShown$p(com.yunke.lib_call.ble.BleDeviceActivity p0, boolean p1)
    {
        p0.outbotHfpPromptShown = p1;
        return;
    }

    public static final synthetic void access$setSppPermissionDialogShown$p(com.yunke.lib_call.ble.BleDeviceActivity p0, boolean p1)
    {
        p0.sppPermissionDialogShown = p1;
        return;
    }

    public static final synthetic void access$showConnectOutbotHfpDialog(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1)
    {
        p0.showConnectOutbotHfpDialog(p1);
        return;
    }

    public static final synthetic void access$showSppPermissionDeniedDialog(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1)
    {
        p0.showSppPermissionDeniedDialog(p1);
        return;
    }

    public static final synthetic void access$showWrongHfpDeviceDialog(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1, java.util.List p2)
    {
        p0.showWrongHfpDeviceDialog(p1, p2);
        return;
    }

    public static final synthetic void access$updateAuthStatusUI(com.yunke.lib_call.ble.BleDeviceActivity p0, boolean p1)
    {
        p0.updateAuthStatusUI(p1);
        return;
    }

    public static final synthetic void access$updateConnectionState(com.yunke.lib_call.ble.BleDeviceActivity p0, lr p1)
    {
        p0.updateConnectionState(p1);
        return;
    }

    public static final synthetic void access$updateConnectionStateColor(com.yunke.lib_call.ble.BleDeviceActivity p0, boolean p1)
    {
        p0.updateConnectionStateColor(p1);
        return;
    }

    public static final synthetic void access$updateDataModeUI(com.yunke.lib_call.ble.BleDeviceActivity p0, vs p1)
    {
        p0.updateDataModeUI(p1);
        return;
    }

    public static final synthetic void access$updateHpStatusUI(com.yunke.lib_call.ble.BleDeviceActivity p0, zs p1, boolean p2)
    {
        p0.updateHpStatusUI(p1, p2);
        return;
    }

    public static final synthetic void access$updateSysStatusUI(com.yunke.lib_call.ble.BleDeviceActivity p0, jt p1)
    {
        p0.updateSysStatusUI(p1);
        return;
    }

    public static final synthetic com.yunke.module_call.databinding.ActivityBleDeviceBinding access$viewBinding(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p0.viewBinding());
    }

    public static final synthetic Object access$waitSnapshotEnd(com.yunke.lib_call.ble.BleDeviceActivity p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.waitSnapshotEnd(p1, p3);
    }

    private final void bindMetricChip(android.widget.TextView p1, String p2, int p3)
    {
        if (p1 != null) {
            if ((p2 != null) && (!kotlin.text.StringsKt.isBlank(p2))) {
                p1.setText(p2);
                p1.setVisibility(0);
                tk4.f(p1, android.content.res.ColorStateList.valueOf(p3));
                return;
            } else {
                p1.setVisibility(8);
                return;
            }
        } else {
            return;
        }
    }

    private final boolean checkPermissions()
    {
        String[] v0_1 = new java.util.ArrayList();
        if (android.os.Build$VERSION.SDK_INT >= 31) {
            if (af2.m(this, "android.permission.BLUETOOTH_SCAN") != 0) {
                v0_1.add("android.permission.BLUETOOTH_SCAN");
            }
            if (af2.m(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                v0_1.add("android.permission.BLUETOOTH_CONNECT");
            }
        }
        if (af2.m(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            v0_1.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (v0_1.isEmpty()) {
            return 1;
        } else {
            int v2_2 = new String[0];
            af2.e0(this, ((String[]) v0_1.toArray(v2_2)), 1001);
            return 0;
        }
    }

    private final String formatUptime(long p8)
    {
        if (p8 >= 60) {
            if (p8 >= 3600) {
                if (p8 >= 86400) {
                    return String.format("%dd %dh", java.util.Arrays.copyOf(new Object[] {Long.valueOf((p8 / 86400)), Long.valueOf(((p8 % 86400) / 3600))}), 2));
                } else {
                    return String.format("%dh %dm", java.util.Arrays.copyOf(new Object[] {Long.valueOf((p8 / 3600)), Long.valueOf(((p8 % 3600) / 60))}), 2));
                }
            } else {
                return String.format("%dm", java.util.Arrays.copyOf(new Object[] {Long.valueOf((p8 / 60))}), 1));
            }
        } else {
            return String.format("%ds", java.util.Arrays.copyOf(new Object[] {Long.valueOf(p8)}), 1));
        }
    }

    public static synthetic kotlin.Unit h(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return com.yunke.lib_call.ble.BleDeviceActivity.showConnectOutbotHfpDialog$lambda$0(p0);
    }

    public static synthetic void i(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$0(p0, p1);
        return;
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.lib_call.ble.BleDeviceActivity p8, tr p9)
    {
        p9.getClass();
        pq v4 = 0;
        if ((!p9.d) || (p9.e)) {
            String v0_1 = p8.getTAG();
            v0_1.getClass();
            com.yunke.lib_common.util.LogUtil.i(v0_1, s12.k("Connecting to ", p9.a, " (", p9.b, ")"));
            android.widget.Toast v8_1 = p8.bleAudioBridge;
            if (v8_1 != null) {
                v4 = v8_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            }
            v4.a.q(p9.b);
        } else {
            String v0_2 = p8.getTAG();
            v0_2.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_2, s12.k("发起经典配对 ", p9.a, " (", p9.b, ")"));
            String v0_3 = p8.bleAudioBridge;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v0_3 = 0;
            }
            int v2_6;
            String v0_4 = v0_3.a;
            String v9_2 = p9.b;
            v0_4.getClass();
            v9_2.getClass();
            if (v0_4.L()) {
                v0_4.h0();
                try {
                    int v2_4 = v0_4.D0;
                } catch (Throwable) {
                    int v2_5 = 0;
                    if (v2_5 != 0) {
                        v0_4.G1 = v9_2;
                        v0_4.H1.setValue(v9_2);
                        try {
                            v2_6 = v2_5.createBond();
                        } catch (int v2_7) {
                            ec4.w("createBond 异常: ", v2_7.getMessage(), "BleAudioManager");
                            v2_6 = 0;
                        }
                        if (v2_6 != 0) {
                            com.yunke.lib_common.util.LogUtil.w("BleAudioManager", "createBond 已发起 address=".concat(v9_2));
                        } else {
                            v0_4.G1 = 0;
                            v0_4.H1.setValue(0);
                            com.yunke.lib_common.util.LogUtil.w("BleAudioManager", "createBond 调用失败 address=".concat(v9_2));
                        }
                    } else {
                        v2_6 = 0;
                    }
                }
                if (v2_4 == 0) {
                } else {
                    v2_5 = v2_4.getRemoteDevice(v9_2);
                }
            }
            if (v2_6 == 0) {
                android.widget.Toast.makeText(p8, com.yunke.lib_common.R$string.ble_pair_failed, 0).show();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean isOutbotHfpName(String p2, String p3)
    {
        int v1_4 = kotlin.text.StringsKt.P(p2, " ", "");
        if ((!kotlin.text.StringsKt.o(v1_4, "outbot")) && ((p3 == null) || (!kotlin.text.StringsKt.s(v1_4, p3)))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean isUsbAudioConnected()
    {
        return s63.k();
    }

    private final boolean isUsbLinkActive()
    {
        try {
            int v3_1 = this.bleAudioBridge;
        } catch (Exception) {
            return 0;
        }
        if (v3_1 == 0) {
            return 0;
        } else {
            int v3_4;
            if (v3_1.a.K0 != rr.d) {
                v3_4 = 0;
            } else {
                v3_4 = 1;
            }
            if (v3_4 == 0) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public static synthetic void j(android.content.DialogInterface p0, int p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.showAuthFailedDialog$lambda$0(p0, p1);
        return;
    }

    public static synthetic void k(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$5(p0, p1);
        return;
    }

    public static synthetic void l(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1, String p2)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.observeStates$lambda$0$0(p0, p1, p2);
        return;
    }

    private final int levelColor(int p1)
    {
        if (p1 >= 0) {
            if (p1 < 4) {
                if (p1 < 2) {
                    return -1750963;
                } else {
                    return -678365;
                }
            } else {
                return -14701991;
            }
        } else {
            return -6643546;
        }
    }

    public static synthetic void m(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic boolean n(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        return com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.lib_call.ble.BleDeviceActivity p0, tr p1)
    {
        return com.yunke.lib_call.ble.BleDeviceActivity.initData$lambda$0(p0, p1);
    }

    private final void observeSpeedStats()
    {
        this.speedUpdateJob = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new fu(this, 0), 3, 0);
        return;
    }

    private final void observeStates()
    {
        rs v0_0 = this.bleAudioBridge;
        pq v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_0 = 0;
        }
        rs v0_7 = v0_0.a.M;
        this.isBleAuthenticated = v0_7;
        this.updateAuthStatusUI(v0_7);
        rs v0_1 = this.bleAudioBridge;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_1 = 0;
        }
        this.updateConnectionState(((lr) v0_1.a.c.getValue()));
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new ju(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new lu(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new ou(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new pu(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new ru(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new su(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new tu(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new uu(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new wu(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new iu(this, 0), 3, 0);
        this.authFailedCallback = new qh(this, 1);
        rs v0_10 = this.bleAudioBridge;
        if (v0_10 != null) {
            v2 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
        }
        v2.a.P = this.authFailedCallback;
        this.observeSpeedStats();
        return;
    }

    private static final kotlin.Unit observeStates$lambda$0(com.yunke.lib_call.ble.BleDeviceActivity p2, String p3, String p4)
    {
        p3.getClass();
        p4.getClass();
        if ((!p2.isFinishing()) && (!p2.isDestroyed())) {
            p2.runOnUiThread(new br(p2, p3, p4, 2));
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final void observeStates$lambda$0$0(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1, String p2)
    {
        p0.showAuthFailedDialog(p1, p2);
        return;
    }

    private final void onDeviceTypeResolved(xs p10)
    {
        String v0_22;
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum v1_0 = 1;
        if (p10.d != 16) {
            v0_22 = 0;
        } else {
            v0_22 = 1;
        }
        boolean v4_0;
        if (v0_22 == this.isOutbotBtDevice) {
            v4_0 = 0;
        } else {
            v4_0 = 1;
        }
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum v3_1;
        this.isOutbotBtDevice = v0_22;
        if (v0_22 == null) {
            String v0_11 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (v0_11.isBluetoothMode()) {
                v1_0 = 0;
            } else {
                v0_11.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH);
            }
            String v0_13 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v0_13 != null) {
                String v0_14 = v0_13.tvHfpBadge;
                if (v0_14 != null) {
                    v0_14.setVisibility(8);
                }
            }
            String v0_16 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v0_16 != null) {
                String v0_17 = v0_16.layoutHfpStatus;
                if (v0_17 != null) {
                    v0_17.setVisibility(8);
                }
            }
            String v0_19 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v0_19 != null) {
                String v0_20 = v0_19.tvDataMode;
                if (v0_20 != null) {
                    v0_20.setVisibility(8);
                }
            }
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v9_4 = this.getTAG();
            v9_4.getClass();
            Boolean v10_6 = Integer.toString(p10.d, kotlin.text.CharsKt.checkRadix(16));
            v10_6.getClass();
            ee.B("识别到 USB 声卡设备(type=0x", v10_6, ")，保持蓝牙声卡模式", v9_4);
            v3_1 = v1_0;
        } else {
            String v0_24 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            com.yunke.lib_http.account.AccountManage$DeviceModeEnum v1_1 = v0_24.isOutbotBtMode();
            v3_1 = (v1_1 ^ 1);
            v0_24.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_BT);
            this.hfpDeviceSerial = p10.b;
            String v6_1 = this.getApplicationContext();
            v6_1.getClass();
            s63.a.h(v6_1);
            String v0_27 = this.bleAudioBridge;
            zs v7_1 = 0;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v0_27 = 0;
            }
            v0_27.a.i1 = 60;
            String v0_30 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v0_30 != null) {
                String v0_31 = v0_30.tvHfpBadge;
                if (v0_31 != null) {
                    String v8_4;
                    if ((p10.e & -128) == 0) {
                        v8_4 = this.getString(com.yunke.lib_common.R$string.ble_hfp_badge);
                    } else {
                        v8_4 = this.getString(com.yunke.lib_common.R$string.ble_hfp_badge_usb);
                    }
                    v0_31.setText(v8_4);
                    v0_31.setVisibility(0);
                }
            }
            if ((p10.e & 8) == 0) {
                String v0_35 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
                if (v0_35 != null) {
                    String v0_1 = v0_35.tvHpStatus;
                    if (v0_1 != null) {
                        v0_1.setVisibility(8);
                    }
                }
            } else {
                String v0_2 = this.bleAudioBridge;
                if (v0_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    v0_2 = 0;
                }
                String v0_4 = v0_2.a.T;
                if (v0_4 != null) {
                    v7_1 = new zs(v0_4.booleanValue(), v0_4.booleanValue(), 0);
                }
                this.updateHpStatusUI(v7_1, 0);
            }
            this.seedHfpStateFromCache();
            this.renderHfpStatus();
            this.scheduleHfpSnapshot("deviceTypeResolved");
            this.scheduleLocalHfpLinkCheck("deviceTypeResolved");
            if ((v4_0) || (v1_1 == null)) {
                android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.ble_hfp_mode_switched), 0).show();
            }
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v9_1 = this.getTAG();
            v9_1.getClass();
            com.yunke.lib_common.util.LogUtil.w(v9_1, "识别到外呼宝蓝牙版(HFP)，已切换 OUTBOT_BT 模式 sn=".concat(p10.b));
        }
        if (v3_1 != null) {
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_device_mode_changed").postLiveData(Boolean.TRUE);
        }
        return;
    }

    private final void onPhoneEvent(pq1 p4)
    {
        if (this.isOutbotBtDevice) {
            String v0_1 = p4.a;
            if (v0_1 != 1) {
                if (v0_1 != 3) {
                    if (v0_1 != 4) {
                        if (v0_1 != 7) {
                            if (v0_1 != 9) {
                                if (v0_1 != 13) {
                                    if (v0_1 != 21) {
                                        if (v0_1 == 20) {
                                            this.hfpSnapshotComplete = 1;
                                            String v4_2 = this.getTAG();
                                            v4_2.getClass();
                                            com.yunke.lib_common.util.LogUtil.i(v4_2, "收到 HFP SNAPSHOT_END(0x14)，状态快照同步完成");
                                        }
                                    } else {
                                        this.hfpPeerName = p4.d;
                                    }
                                } else {
                                    this.hfpOperator = p4.d;
                                }
                            } else {
                                this.hfpBattery = p4.b;
                            }
                        } else {
                            this.hfpSignal = p4.b;
                        }
                    } else {
                        this.hfpCallSetup = p4.b;
                    }
                } else {
                    this.hfpCall = p4.b;
                }
            } else {
                this.hfpSlcState = p4.b;
            }
            this.renderHfpStatus();
            return;
        } else {
            return;
        }
    }

    private final void openAppDetailsSettings()
    {
        try {
            this.startActivity(new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(android.net.Uri.fromParts("package", this.getPackageName(), 0)).addFlags(268435456));
            String v0_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (String v0_5) {
            v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
        }
        String v0_7 = kotlin.Result.exceptionOrNull-impl(v0_4);
        if (v0_7 != null) {
            String v4_1 = this.getTAG();
            v4_1.getClass();
            ec4.w("打开应用信息页失败: ", v0_7.getMessage(), v4_1);
        }
        return;
    }

    private final void openBluetoothSettings()
    {
        try {
            this.startActivity(new android.content.Intent("android.settings.BLUETOOTH_SETTINGS"));
            String v0_2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (String v0_7) {
            v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        }
        String v0_3 = kotlin.Result.exceptionOrNull-impl(v0_2);
        if (v0_3 != null) {
            String v2_1 = this.getTAG();
            v2_1.getClass();
            ec4.w("打开蓝牙设置失败: ", v0_3.getMessage(), v2_1);
        }
        return;
    }

    private final String outbotBtName(String p2)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt.isBlank(p2))) {
            String v1_2 = this.getString(com.yunke.lib_common.R$string.ble_outbot_headset_name, new Object[] {p2}));
            v1_2.getClass();
            return v1_2;
        } else {
            String v1_1 = this.getString(com.yunke.lib_common.R$string.ble_outbot_headset_name_plain);
            v1_1.getClass();
            return v1_1;
        }
    }

    public static synthetic kotlin.Unit p(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return com.yunke.lib_call.ble.BleDeviceActivity.showSppPermissionDeniedDialog$lambda$0(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return com.yunke.lib_call.ble.BleDeviceActivity.showWrongHfpDeviceDialog$lambda$1(p0);
    }

    private final void queryLocalHfpDevices(kotlin.jvm.functions.Function1 p4)
    {
        if ((android.os.Build$VERSION.SDK_INT < 31) || (af2.m(this, "android.permission.BLUETOOTH_CONNECT") == 0)) {
            java.util.List v0_1;
            java.util.List v0_16 = this.getSystemService("bluetooth");
            android.bluetooth.BluetoothAdapter v2_0 = 0;
            if (!(v0_16 instanceof android.bluetooth.BluetoothManager)) {
                v0_1 = 0;
            } else {
                v0_1 = ((android.bluetooth.BluetoothManager) v0_16);
            }
            if (v0_1 != null) {
                v2_0 = v0_1.getAdapter();
            }
            if (v2_0 != null) {
                if (v2_0.isEnabled()) {
                    if (!v2_0.getProfileProxy(this, new xu(this, v2_0, p4), 1)) {
                        p4.invoke(kotlin.collections.CollectionsKt.emptyList());
                    }
                    return;
                } else {
                }
            }
            p4.invoke(kotlin.collections.CollectionsKt.emptyList());
            return;
        } else {
            java.util.List v0_9 = this.getTAG();
            v0_9.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_9, "queryLocalHfpDevices: 无 BLUETOOTH_CONNECT 权限，跳过本机 HFP 读取");
            p4.invoke(kotlin.collections.CollectionsKt.emptyList());
            return;
        }
    }

    public static synthetic kotlin.Unit r(com.yunke.lib_call.ble.BleDeviceActivity p0, String p1, String p2)
    {
        return com.yunke.lib_call.ble.BleDeviceActivity.observeStates$lambda$0(p0, p1, p2);
    }

    private final void renderHfpStatus()
    {
        int v0_20 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_20 != 0) {
            int v0_26 = v0_20.layoutHfpStatus;
            if (v0_26 != 0) {
                if (this.isOutbotBtDevice) {
                    int v1_1 = this.bleAudioBridge;
                    int v3 = 0;
                    if (v1_1 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                        v1_1 = 0;
                    }
                    if (v1_1.a.Q()) {
                        int v0_25;
                        v0_26.setVisibility(0);
                        int v0_24 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
                        if (v0_24 == 0) {
                            v0_25 = 0;
                        } else {
                            v0_25 = v0_24.tvHfpPeerName;
                        }
                        int v4_5;
                        int v4_4 = this.hfpSlcState;
                        if ((v4_4 != 3) && (v4_4 != 2)) {
                            v4_5 = 0;
                        } else {
                            v4_5 = 1;
                        }
                        int v8_1 = this.hfpPeerName;
                        if ((v8_1 != 0) && (!kotlin.text.StringsKt.isBlank(v8_1))) {
                            if (v0_25 != 0) {
                                v0_25.setText(this.getString(com.yunke.lib_common.R$string.ble_hfp_peer_name, new Object[] {this.hfpPeerName})));
                            }
                            if (v0_25 != 0) {
                                v0_25.setVisibility(0);
                            }
                        } else {
                            if (v4_5 == 0) {
                                if (v0_25 != 0) {
                                    v0_25.setVisibility(8);
                                }
                            } else {
                                if (v0_25 != 0) {
                                    v0_25.setText(this.getString(com.yunke.lib_common.R$string.ble_hfp_peer_recognizing));
                                }
                                if (v0_25 != 0) {
                                    v0_25.setVisibility(0);
                                }
                            }
                        }
                        int v1_18;
                        int v0_27 = this.isUsbAudioConnected();
                        int v1_17 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
                        if (v1_17 == 0) {
                            v1_18 = 0;
                        } else {
                            v1_18 = v1_17.tvHfpPhoneState;
                        }
                        int v8_0 = -14701991;
                        if (!this.isUsbLinkActive()) {
                            if ((v4_5 != 0) || (v0_27 == 0)) {
                                int v0_30;
                                int v0_28 = this.hfpSlcState;
                                if (v0_28 == 0) {
                                    v0_30 = this.getString(com.yunke.lib_common.R$string.ble_hfp_slc_disconnected);
                                } else {
                                    if (v0_28 == 1) {
                                        v0_30 = this.getString(com.yunke.lib_common.R$string.ble_hfp_slc_connecting);
                                    } else {
                                        if (v0_28 == 2) {
                                            v0_30 = this.getString(com.yunke.lib_common.R$string.ble_hfp_slc_connected);
                                        } else {
                                            if (v0_28 == 3) {
                                                v0_30 = this.getString(com.yunke.lib_common.R$string.ble_hfp_slc_ready);
                                            } else {
                                                v0_30 = this.getString(com.yunke.lib_common.R$string.ble_hfp_slc_unknown);
                                            }
                                        }
                                    }
                                }
                                boolean v2_1;
                                v0_30.getClass();
                                if (this.hfpCall != 1) {
                                    boolean v2_18 = this.hfpCallSetup;
                                    if (v2_18 != 1) {
                                        if (v2_18 != 2) {
                                            if (v2_18 != 3) {
                                                v2_1 = this.getString(com.yunke.lib_common.R$string.ble_hfp_call_idle);
                                            } else {
                                                v2_1 = this.getString(com.yunke.lib_common.R$string.ble_hfp_call_alerting);
                                            }
                                        } else {
                                            v2_1 = this.getString(com.yunke.lib_common.R$string.ble_hfp_call_outgoing);
                                        }
                                    } else {
                                        v2_1 = this.getString(com.yunke.lib_common.R$string.ble_hfp_call_incoming);
                                    }
                                } else {
                                    v2_1 = this.getString(com.yunke.lib_common.R$string.ble_hfp_call_active);
                                }
                                v2_1.getClass();
                                if (v1_18 != 0) {
                                    v1_18.setText(this.getString(com.yunke.lib_common.R$string.ble_hfp_phone_state, new Object[] {v0_30, v2_1})));
                                }
                                if (this.hfpCall != 1) {
                                    int v0_4 = this.hfpCallSetup;
                                    if ((v0_4 == 0) || (v0_4 < 0)) {
                                        if (this.hfpSlcState != 3) {
                                            v8_0 = -6643546;
                                        }
                                    } else {
                                        v8_0 = -678365;
                                    }
                                }
                                if (v1_18 != 0) {
                                    tk4.f(v1_18, android.content.res.ColorStateList.valueOf(v8_0));
                                }
                            } else {
                                if (v1_18 != 0) {
                                    v1_18.setText(this.getString(com.yunke.lib_common.R$string.ble_hfp_usb_uac));
                                }
                                if (v1_18 != 0) {
                                    tk4.f(v1_18, android.content.res.ColorStateList.valueOf(-14701991));
                                }
                            }
                        } else {
                            if (v1_18 != 0) {
                                v1_18.setText(this.getString(com.yunke.lib_common.R$string.ble_hfp_usb_data_call));
                            }
                            if (v1_18 != 0) {
                                tk4.f(v1_18, android.content.res.ColorStateList.valueOf(-14701991));
                            }
                        }
                        int v0_15;
                        int v0_14 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
                        if (v0_14 == 0) {
                            v0_15 = 0;
                        } else {
                            v0_15 = v0_14.tvHfpSignal;
                        }
                        int v1_4;
                        int v1_3 = this.hfpSignal;
                        if ((v1_3 < 0) || (v1_3 >= 6)) {
                            v1_4 = 0;
                        } else {
                            v1_4 = this.getString(com.yunke.lib_common.R$string.ble_hfp_signal, new Object[] {Integer.valueOf(v1_3)}));
                        }
                        int v0_18;
                        this.bindMetricChip(v0_15, v1_4, this.levelColor(this.hfpSignal));
                        int v0_17 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
                        if (v0_17 == 0) {
                            v0_18 = 0;
                        } else {
                            v0_18 = v0_17.tvHfpBattery;
                        }
                        int v1_9;
                        int v1_8 = this.hfpBattery;
                        if ((v1_8 < 0) || (v1_8 >= 6)) {
                            v1_9 = 0;
                        } else {
                            v1_9 = this.getString(com.yunke.lib_common.R$string.ble_hfp_battery, new Object[] {Integer.valueOf(v1_8)}));
                        }
                        int v0_22;
                        this.bindMetricChip(v0_18, v1_9, this.levelColor(this.hfpBattery));
                        int v0_21 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
                        if (v0_21 == 0) {
                            v0_22 = 0;
                        } else {
                            v0_22 = v0_21.tvHfpOperator;
                        }
                        int v1_13 = this.hfpOperator;
                        if ((v1_13 != 0) && (!kotlin.text.StringsKt.isBlank(v1_13))) {
                            v3 = v1_13;
                        }
                        this.bindMetricChip(v0_22, v3, -11896618);
                        return;
                    }
                }
                v0_26.setVisibility(8);
            }
        }
        return;
    }

    public static synthetic void s(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$6(p0, p1);
        return;
    }

    private final void scheduleHfpSnapshot(String p11)
    {
        if (this.isOutbotBtDevice) {
            if (!this.isUsbLinkActive()) {
                int v0_1 = this.bleAudioBridge;
                if (v0_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    v0_1 = 0;
                }
                if (v0_1.a.Q()) {
                    int v0_4 = this.bleAudioBridge;
                    if (v0_4 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                        v0_4 = 0;
                    }
                    if (v0_4.a.M) {
                        int v0_7 = this.hfpSnapshotJob;
                        if (v0_7 != 0) {
                            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_7, 0, 1, 0);
                        }
                        this.hfpSnapshotComplete = 0;
                        this.hfpSnapshotJob = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new zu(this, p11, 0), 3, 0);
                        return;
                    }
                }
                String v10_1 = this.getTAG();
                v10_1.getClass();
                int v0_11 = new StringBuilder("scheduleHfpSnapshot 跳过(");
                v0_11.append(p11);
                v0_11.append(")：未连接或未认证，等待鉴权后自动快照");
                com.yunke.lib_common.util.LogUtil.i(v10_1, v0_11.toString());
                return;
            } else {
                String v10_2 = this.getTAG();
                v10_2.getClass();
                int v0_13 = new StringBuilder("scheduleHfpSnapshot 跳过(");
                v0_13.append(p11);
                v0_13.append(")：USB 数据模式无 HFP");
                com.yunke.lib_common.util.LogUtil.i(v10_2, v0_13.toString());
                return;
            }
        } else {
            return;
        }
    }

    private final void scheduleLocalHfpLinkCheck(String p10)
    {
        if ((this.isOutbotBtDevice) && (!this.outbotHfpPromptShown)) {
            if (!this.isUsbLinkActive()) {
                kotlinx.coroutines.Job v0_5 = this.localHfpCheckJob;
                if (v0_5 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_5, 0, 1, 0);
                }
                this.localHfpCheckJob = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new bv(this, p10, 0), 3, 0);
            } else {
                String v9_1 = this.getTAG();
                v9_1.getClass();
                kotlinx.coroutines.Job v0_3 = new StringBuilder("scheduleLocalHfpLinkCheck 跳过(");
                v0_3.append(p10);
                v0_3.append(")：USB 数据模式无 HFP");
                com.yunke.lib_common.util.LogUtil.i(v9_1, v0_3.toString());
                return;
            }
        }
        return;
    }

    private final void seedHfpStateFromCache()
    {
        int v0_0 = this.bleAudioBridge;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_0 = 0;
        }
        int v0_4 = v0_0.a;
        int v1_12 = v0_4.B(1);
        if (v1_12 != 0) {
            this.hfpSlcState = v1_12.intValue();
        }
        int v1_2 = v0_4.B(3);
        if (v1_2 != 0) {
            this.hfpCall = v1_2.intValue();
        }
        int v1_5 = v0_4.B(4);
        if (v1_5 != 0) {
            this.hfpCallSetup = v1_5.intValue();
        }
        int v1_8 = v0_4.B(7);
        if (v1_8 != 0) {
            this.hfpSignal = v1_8.intValue();
        }
        int v0_2 = v0_4.B(9);
        if (v0_2 != 0) {
            this.hfpBattery = v0_2.intValue();
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.ble.BleDeviceActivity p1, android.view.View p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/Ble/EarphoneDeviceActivity").withTransition(0, 0).navigation();
        p1.finish();
        p1.overridePendingTransition(0, 0);
        return;
    }

    private static final void setListener$lambda$1(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        if (p0.checkPermissions()) {
            p0.startScan();
        }
        return;
    }

    private static final void setListener$lambda$2(com.yunke.lib_call.ble.BleDeviceActivity p3, android.view.View p4)
    {
        if (p3.checkPermissions()) {
            boolean v4_8 = p3.bleAudioBridge;
            pq v0 = 0;
            if (!v4_8) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v4_8 = 0;
            }
            if (v4_8.a.P()) {
                rs v3_1 = p3.bleAudioBridge;
                if (v3_1 != null) {
                    v0 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                }
                rs v3_2 = v0.a;
                if (!((Boolean) v3_2.F1.getValue()).booleanValue()) {
                    v3_2.w1 = 1;
                    if (!v3_2.x1) {
                        v3_2.e();
                        return;
                    }
                } else {
                    v3_2.w1 = 0;
                    v3_2.f();
                    return;
                }
            } else {
                android.widget.Toast.makeText(p3, com.yunke.lib_common.R$string.ble_please_enable_bluetooth, 0).show();
                return;
            }
        }
        return;
    }

    private static final void setListener$lambda$3(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        rs v0_1 = p0.bleAudioBridge;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_1 = 0;
        }
        v0_1.a.v();
        return;
    }

    private static final void setListener$lambda$4(android.view.View p1)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/Ble/OtaUpgradeActivity").navigation();
        return;
    }

    private static final void setListener$lambda$5(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        p0.showManualPairDialog();
        return;
    }

    private static final void setListener$lambda$6(com.yunke.lib_call.ble.BleDeviceActivity p10, android.view.View p11)
    {
        com.yunke.lib_call.ble.UacProfileDialog v11_0 = p10.bleAudioBridge;
        if (v11_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v11_0 = 0;
        }
        if (v11_0.a.Q()) {
            com.yunke.lib_call.ble.UacProfileDialog v11_1 = p10.bleAudioBridge;
            if (v11_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v11_1 = 0;
            }
            if (v11_1.a.M) {
                if (!p10.isOutbotBtDevice) {
                    kotlinx.coroutines.CoroutineScope v4_0 = p10.bleAudioBridge;
                    if (v4_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                        v4_0 = 0;
                    }
                    com.yunke.lib_call.ble.UacProfileDialog v11_6 = new com.yunke.lib_call.ble.UacProfileDialog(p10, v4_0, androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p10));
                    v11_6.setWindow();
                    v11_6.g(0);
                    v11_6.f(0);
                    v11_6.h("正在读取当前模式…", 1);
                    kotlinx.coroutines.Job v10_2 = v11_6.e;
                    if (v10_2 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v10_2, 0, 1, 0);
                    }
                    v11_6.e = kotlinx.coroutines.BuildersKt.launch$default(v11_6.b, 0, 0, new qr4(v11_6, 0), 3, 0);
                    return;
                } else {
                    kotlinx.coroutines.CoroutineScope v4_2 = p10.bleAudioBridge;
                    if (v4_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                        v4_2 = 0;
                    }
                    com.yunke.lib_call.ble.UacProfileDialog v11_8 = new com.yunke.lib_call.ble.BtDataModeDialog(p10, v4_2, androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p10));
                    v11_8.setWindow();
                    v11_8.h(0);
                    v11_8.g(0);
                    androidx.lifecycle.LifecycleCoroutineScope v0_3 = new Object[0];
                    v11_8.i(v11_8.j(com.yunke.lib_common.R$string.bt_data_mode_reading, v0_3), 1);
                    kotlinx.coroutines.Job v10_6 = v11_8.f;
                    if (v10_6 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v10_6, 0, 1, 0);
                    }
                    v11_8.f = kotlinx.coroutines.BuildersKt.launch$default(v11_8.b, 0, 0, new t10(v11_8, 0), 3, 0);
                    return;
                }
            }
        }
        android.widget.Toast.makeText(p10, com.yunke.lib_common.R$string.ble_please_connect_and_auth, 0).show();
        return;
    }

    private static final boolean setListener$lambda$7(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        new com.yunke.lib_call.ble.UsbBulkTestDialog(p0).setWindow();
        return 1;
    }

    private final void showAuthFailedDialog(String p2, String p3)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            ot v2_1 = this.getString(com.yunke.lib_common.R$string.ble_auth_failed_message, new Object[] {p2, p3}));
            v2_1.getClass();
            na v3_2 = new na(this);
            v3_2.setTitle(com.yunke.lib_common.R$string.ble_auth_failed_title);
            v3_2.setMessage(v2_1);
            v3_2.setPositiveButton(com.yunke.lib_common.R$string.ble_auth_failed_confirm, new ot(2));
            v3_2.setCancelable(0);
            v3_2.show();
        }
        return;
    }

    private static final void showAuthFailedDialog$lambda$0(android.content.DialogInterface p0, int p1)
    {
        p0.dismiss();
        return;
    }

    private final void showConnectOutbotHfpDialog(String p3)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            com.yunke.lib_call.ble.ConnectOutbotHfpDialog v0_3 = new com.yunke.lib_call.ble.ConnectOutbotHfpDialog(this);
            v0_3.setWindow();
            int v1_0 = this.getString(com.yunke.lib_common.R$string.ble_hfp_dialog_title);
            v1_0.getClass();
            v0_3.f(v1_0);
            int v1_2 = this.getString(com.yunke.lib_common.R$string.ble_hfp_dialog_content);
            v1_2.getClass();
            v0_3.c(v1_2);
            int v1_4 = this.getString(com.yunke.lib_common.R$string.ble_hfp_dialog_hint);
            v1_4.getClass();
            v0_3.e(v1_4);
            v0_3.d(this.outbotBtName(p3));
            v0_3.a = new au(this, 0);
        }
        return;
    }

    private static final kotlin.Unit showConnectOutbotHfpDialog$lambda$0(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        p0.openBluetoothSettings();
        return kotlin.Unit.INSTANCE;
    }

    private final void showManualPairDialog()
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            com.yunke.lib_call.ble.ConnectOutbotHfpDialog v0_3 = new com.yunke.lib_call.ble.ConnectOutbotHfpDialog(this);
            v0_3.setWindow();
            au v1_0 = this.getString(com.yunke.lib_common.R$string.ble_manual_pair_title);
            v1_0.getClass();
            v0_3.f(v1_0);
            au v1_2 = this.getString(com.yunke.lib_common.R$string.ble_manual_pair_content);
            v1_2.getClass();
            v0_3.c(v1_2);
            au v1_4 = this.getString(com.yunke.lib_common.R$string.ble_manual_pair_hint);
            v1_4.getClass();
            v0_3.e(v1_4);
            au v1_6 = this.getString(com.yunke.lib_common.R$string.ble_manual_pair_device_name);
            v1_6.getClass();
            v0_3.d(v1_6);
            v0_3.a = new au(this, 2);
        }
        return;
    }

    private static final kotlin.Unit showManualPairDialog$lambda$0(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        p0.openBluetoothSettings();
        return kotlin.Unit.INSTANCE;
    }

    private final void showSppPermissionDeniedDialog(String p10)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            au v0_3 = this.bleAudioBridge;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v0_3 = 0;
            }
            au v0_4 = v0_3.a;
            v0_4.getClass();
            int v3 = 0;
            if (af2.m(v0_4.a, "android.permission.BLUETOOTH") == 0) {
                v3 = 1;
            }
            au v0_8 = ((android.content.SharedPreferences) v0_4.k1.getValue()).getString("last_device_name", 0);
            if (v0_8 == null) {
                v0_8 = this.getString(com.yunke.lib_common.R$string.ble_default_headset_name);
                v0_8.getClass();
            }
            android.widget.TextView v1_1 = ec4.c(android.os.Build.MANUFACTURER, " Android ", android.os.Build$VERSION.RELEASE);
            if (v3 != 0) {
                String v4_5 = this.getString(com.yunke.lib_common.R$string.ble_spp_denied_content_with_legacy, new Object[] {v1_1}));
            } else {
                v4_5 = this.getString(com.yunke.lib_common.R$string.ble_spp_denied_content_no_legacy, new Object[] {v1_1}));
            }
            v4_5.getClass();
            String v5_4 = this.getTAG();
            v5_4.getClass();
            android.widget.TextView v1_2 = ax3.u("弹出 SPP 权限拒绝引导: legacyGranted=", " os=", v1_1, " detail=", v3);
            v1_2.append(p10);
            com.yunke.lib_common.util.LogUtil.w(v5_4, v1_2.toString());
            com.yunke.lib_call.ble.ConnectOutbotHfpDialog v10_3 = new com.yunke.lib_call.ble.ConnectOutbotHfpDialog(this);
            v10_3.setWindow();
            android.widget.TextView v1_4 = this.getString(com.yunke.lib_common.R$string.ble_spp_denied_title);
            v1_4.getClass();
            v10_3.f(v1_4);
            v10_3.c(v4_5);
            v10_3.d(v0_8);
            au v0_12 = this.getString(com.yunke.lib_common.R$string.ble_spp_denied_hint);
            v0_12.getClass();
            v10_3.e(v0_12);
            au v0_14 = this.getString(com.yunke.lib_common.R$string.ble_login_i_know);
            v0_14.getClass();
            android.widget.TextView v1_7 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) v10_3.getMViewBinding());
            if (v1_7 != null) {
                android.widget.TextView v1_8 = v1_7.tvCancel;
                if (v1_8 != null) {
                    v1_8.setText(v0_14);
                }
            }
            au v0_17 = this.getString(com.yunke.lib_common.R$string.ble_spp_denied_app_info);
            v0_17.getClass();
            android.widget.TextView v1_10 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) v10_3.getMViewBinding());
            if (v1_10 != null) {
                android.widget.TextView v1_11 = v1_10.tvConfirm;
                if (v1_11 != null) {
                    v1_11.setText(v0_17);
                }
            }
            v10_3.a = new au(this, 1);
        }
        return;
    }

    private static final kotlin.Unit showSppPermissionDeniedDialog$lambda$0(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        p0.openAppDetailsSettings();
        return kotlin.Unit.INSTANCE;
    }

    private final void showWrongHfpDeviceDialog(String p3, java.util.List p4)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            com.yunke.lib_call.ble.ConnectOutbotHfpDialog v4_5 = ((Iterable) p4).iterator();
            while (v4_5.hasNext()) {
                int v0_2 = v4_5.next();
                if (!kotlin.text.StringsKt.isBlank(((String) v0_2))) {
                }
                int v0_3 = ((String) v0_2);
                if (v0_3 == 0) {
                    v0_3 = this.getString(com.yunke.lib_common.R$string.ble_wrong_hfp_other_device);
                    v0_3.getClass();
                }
                com.yunke.lib_call.ble.ConnectOutbotHfpDialog v4_3 = new com.yunke.lib_call.ble.ConnectOutbotHfpDialog(this);
                v4_3.setWindow();
                int v1_4 = this.getString(com.yunke.lib_common.R$string.ble_wrong_hfp_title);
                v1_4.getClass();
                v4_3.f(v1_4);
                int v0_5 = this.getString(com.yunke.lib_common.R$string.ble_wrong_hfp_content, new Object[] {v0_3}));
                v0_5.getClass();
                v4_3.c(v0_5);
                int v0_8 = this.getString(com.yunke.lib_common.R$string.ble_wrong_hfp_hint);
                v0_8.getClass();
                v4_3.e(v0_8);
                v4_3.d(this.outbotBtName(p3));
                v4_3.a = new au(this, 3);
            }
            v0_2 = 0;
        }
        return;
    }

    private static final kotlin.Unit showWrongHfpDeviceDialog$lambda$1(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        p0.openBluetoothSettings();
        return kotlin.Unit.INSTANCE;
    }

    private final void startScan()
    {
        int v0_0 = this.bleAudioBridge;
        pq v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_0 = 0;
        }
        if (v0_0.a.P()) {
            rs v3_1 = this.bleAudioBridge;
            if (v3_1 != null) {
                v1_0 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            }
            v1_0.a.w0();
            return;
        } else {
            android.widget.Toast.makeText(this, com.yunke.lib_common.R$string.ble_please_enable_bluetooth, 0).show();
            return;
        }
    }

    private final void startSysStatusPolling()
    {
        kotlinx.coroutines.Job v0_0 = this.sysStatusPollJob;
        if ((v0_0 == null) || (v0_0.isActive() != 1)) {
            this.sysStatusPollJob = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new cv(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    private final void stopSysStatusPolling()
    {
        kotlinx.coroutines.Job v0 = this.sysStatusPollJob;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.sysStatusPollJob = 0;
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.lib_call.ble.BleDeviceActivity p0)
    {
        return com.yunke.lib_call.ble.BleDeviceActivity.showManualPairDialog$lambda$0(p0);
    }

    private final void tryReconnectCachedDevice()
    {
        String v0_0 = this.bleAudioBridge;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_0 = 0;
        }
        String v0_4 = v0_0.a;
        if ((!v0_4.j1) && ((v0_4.P()) && ((v0_4.L()) && (v0_4.r())))) {
            String v2_1 = this.getTAG();
            v2_1.getClass();
            com.yunke.lib_common.util.LogUtil.w(v2_1, "onResume: BLE 未连接且存在缓存设备，已发起免扫描定向重连");
        }
        return;
    }

    public static synthetic void u(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$3(p0, p1);
        return;
    }

    private final void updateAuthStatusUI(boolean p3)
    {
        android.widget.TextView v0_4 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.tvAuthStatus;
            if (v0_5 != null) {
                String v1_1;
                if (p3 == 0) {
                    v1_1 = this.getString(com.yunke.lib_common.R$string.ble_auth_status_unauthenticated);
                } else {
                    v1_1 = this.getString(com.yunke.lib_common.R$string.ble_auth_status_authenticated);
                }
                v0_5.setText(v1_1);
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvAuthStatus;
            if (v0_3 != null) {
                int v3_1;
                if (p3 == 0) {
                    v3_1 = 17170457;
                } else {
                    v3_1 = 17170453;
                }
                v0_3.setTextColor(fn0.a(this, v3_1));
            }
        }
        return;
    }

    private final void updateConnectionState(lr p3)
    {
        this.runOnUiThread(new j(16, p3, this));
        return;
    }

    private static final void updateConnectionState$lambda$0(lr p7, com.yunke.lib_call.ble.BleDeviceActivity p8)
    {
        String v2_0 = 0;
        if (!(p7 instanceof hr)) {
            if (!(p7 instanceof kr)) {
                if (!(p7 instanceof gr)) {
                    if (!(p7 instanceof fr)) {
                        if (!(p7 instanceof jr)) {
                            if (!(p7 instanceof ir)) {
                                wq1.q();
                                return;
                            } else {
                                long v0_25 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                if (v0_25 != 0) {
                                    long v0_29 = v0_25.tvConnectionStatus;
                                    if (v0_29 != 0) {
                                        v0_29.setTextColor(fn0.a(p8, 17170455));
                                    }
                                }
                                long v0_44 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                if (v0_44 != 0) {
                                    long v0_49 = v0_44.tvDeviceName;
                                    if (v0_49 != 0) {
                                        v0_49.setText(((ir) p7).a);
                                    }
                                }
                                long v0_53 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                if (v0_53 != 0) {
                                    long v0_54 = v0_53.progressScan;
                                    if (v0_54 != 0) {
                                        v0_54.setVisibility(8);
                                    }
                                }
                                long v0_57 = ((ir) p7).b.ordinal();
                                if (v0_57 == 0) {
                                    long v0_59 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                    if (v0_59 != 0) {
                                        long v0_60 = v0_59.tvConnectionStatus;
                                        if (v0_60 != 0) {
                                            v0_60.setText(p8.getString(com.yunke.lib_common.R$string.ble_connection_error));
                                        }
                                    }
                                    android.widget.Toast.makeText(p8, ((ir) p7).a, 0).show();
                                } else {
                                    if (v0_57 != 1) {
                                        wq1.q();
                                        return;
                                    } else {
                                        kotlinx.coroutines.Job v7_109 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                        if (v7_109 != null) {
                                            kotlinx.coroutines.Job v7_110 = v7_109.tvConnectionStatus;
                                            if (v7_110 != null) {
                                                v7_110.setText(p8.getString(com.yunke.lib_common.R$string.ble_spp_permission_denied_status));
                                            }
                                        }
                                        kotlinx.coroutines.Job v7_112 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                        if (v7_112 != null) {
                                            kotlinx.coroutines.Job v7_113 = v7_112.btnConnect;
                                            if (v7_113 != null) {
                                                v7_113.setVisibility(0);
                                            }
                                        }
                                        kotlinx.coroutines.Job v7_115 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                        if (v7_115 != null) {
                                            kotlinx.coroutines.Job v7_116 = v7_115.btnScanClassic;
                                            if (v7_116 != null) {
                                                v7_116.setVisibility(0);
                                            }
                                        }
                                        kotlinx.coroutines.Job v7_118 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                                        if (v7_118 != null) {
                                            kotlinx.coroutines.Job v7_119 = v7_118.btnDisconnect;
                                            if (v7_119 != null) {
                                                v7_119.setVisibility(8);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            kotlinx.coroutines.Job v7_2 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                            if (v7_2 != null) {
                                kotlinx.coroutines.Job v7_3 = v7_2.tvConnectionStatus;
                                if (v7_3 != null) {
                                    v7_3.setText(p8.getString(com.yunke.lib_common.R$string.ble_reconnecting));
                                }
                            }
                            kotlinx.coroutines.Job v7_5 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                            if (v7_5 != null) {
                                kotlinx.coroutines.Job v7_6 = v7_5.tvConnectionStatus;
                                if (v7_6 != null) {
                                    v7_6.setTextColor(fn0.a(p8, 17170456));
                                }
                            }
                            kotlinx.coroutines.Job v7_8 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                            if (v7_8 != null) {
                                kotlinx.coroutines.Job v7_9 = v7_8.progressScan;
                                if (v7_9 != null) {
                                    v7_9.setVisibility(0);
                                }
                            }
                        }
                    } else {
                        if (!p8.isBleAuthenticated) {
                            long v0_8 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                            if (v0_8 != 0) {
                                long v0_9 = v0_8.tvConnectionStatus;
                                if (v0_9 != 0) {
                                    v0_9.setText(p8.getString(com.yunke.lib_common.R$string.ble_connected_authenticating));
                                }
                            }
                            long v0_12 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                            if (v0_12 != 0) {
                                long v0_13 = v0_12.tvConnectionStatus;
                                if (v0_13 != 0) {
                                    v0_13.setTextColor(fn0.a(p8, 17170451));
                                }
                            }
                        } else {
                            long v0_15 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                            if (v0_15 != 0) {
                                long v0_16 = v0_15.tvConnectionStatus;
                                if (v0_16 != 0) {
                                    v0_16.setText(p8.getString(com.yunke.lib_common.R$string.ble_connected_authenticated));
                                }
                            }
                            long v0_19 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                            if (v0_19 != 0) {
                                long v0_20 = v0_19.tvConnectionStatus;
                                if (v0_20 != 0) {
                                    v0_20.setTextColor(fn0.a(p8, 17170453));
                                }
                            }
                        }
                        long v0_22 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                        if (v0_22 != 0) {
                            long v0_23 = v0_22.tvDeviceName;
                            if (v0_23 != 0) {
                                kotlinx.coroutines.Job v7_11 = ((fr) p7).a;
                                String v1_9 = p8.getString(com.yunke.lib_common.R$string.ble_device_name_replacement);
                                v1_9.getClass();
                                v0_23.setText(kotlin.text.StringsKt.P(v7_11, "Yunke", v1_9));
                            }
                        }
                        kotlinx.coroutines.Job v7_14 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                        if (v7_14 != null) {
                            kotlinx.coroutines.Job v7_15 = v7_14.btnConnect;
                            if (v7_15 != null) {
                                v7_15.setVisibility(8);
                            }
                        }
                        kotlinx.coroutines.Job v7_17 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                        if (v7_17 != null) {
                            kotlinx.coroutines.Job v7_18 = v7_17.btnScanClassic;
                            if (v7_18 != null) {
                                v7_18.setVisibility(8);
                            }
                        }
                        kotlinx.coroutines.Job v7_20 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                        if (v7_20 != null) {
                            kotlinx.coroutines.Job v7_21 = v7_20.btnDisconnect;
                            if (v7_21 != null) {
                                v7_21.setVisibility(0);
                            }
                        }
                        kotlinx.coroutines.Job v7_23 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                        if (v7_23 != null) {
                            kotlinx.coroutines.Job v7_24 = v7_23.btnOta;
                            if (v7_24 != null) {
                                v7_24.setVisibility(0);
                            }
                        }
                        kotlinx.coroutines.Job v7_26 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                        if (v7_26 != null) {
                            kotlinx.coroutines.Job v7_27 = v7_26.progressScan;
                            if (v7_27 != null) {
                                v7_27.setVisibility(8);
                            }
                        }
                        if (p8.isUsbLinkActive()) {
                            kotlinx.coroutines.Job v7_29 = p8.bleAudioBridge;
                            if (v7_29 != null) {
                                v2_0 = v7_29;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                            }
                            kotlinx.coroutines.Job v7_31 = v2_0.a;
                            v7_31.w1 = 0;
                            v7_31.f();
                        }
                        p8 = p8.startSysStatusPolling();
                    }
                } else {
                    long v0_27 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                    if (v0_27 != 0) {
                        long v0_28 = v0_27.tvConnectionStatus;
                        if (v0_28 != 0) {
                            v0_28.setText(p8.getString(com.yunke.lib_common.R$string.ble_connecting));
                        }
                    }
                    long v0_31 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                    if (v0_31 != 0) {
                        long v0_32 = v0_31.tvConnectionStatus;
                        if (v0_32 != 0) {
                            v0_32.setTextColor(fn0.a(p8, 17170451));
                        }
                    }
                    long v0_34 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                    if (v0_34 != 0) {
                        long v0_35 = v0_34.tvDeviceName;
                        if (v0_35 != 0) {
                            kotlinx.coroutines.Job v7_33 = ((gr) p7).a;
                            String v1_14 = p8.getString(com.yunke.lib_common.R$string.ble_device_name_replacement);
                            v1_14.getClass();
                            v0_35.setText(kotlin.text.StringsKt.P(v7_33, "Yunke", v1_14));
                        }
                    }
                    kotlinx.coroutines.Job v7_36 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                    if (v7_36 != null) {
                        kotlinx.coroutines.Job v7_37 = v7_36.progressScan;
                        if (v7_37 != null) {
                            v7_37.setVisibility(0);
                        }
                    }
                }
            } else {
                kotlinx.coroutines.Job v7_39 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                if (v7_39 != null) {
                    kotlinx.coroutines.Job v7_40 = v7_39.tvConnectionStatus;
                    if (v7_40 != null) {
                        v7_40.setText(p8.getString(com.yunke.lib_common.R$string.ble_scanning));
                    }
                }
                kotlinx.coroutines.Job v7_42 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                if (v7_42 != null) {
                    kotlinx.coroutines.Job v7_43 = v7_42.tvConnectionStatus;
                    if (v7_43 != null) {
                        v7_43.setTextColor(fn0.a(p8, 17170451));
                    }
                }
                kotlinx.coroutines.Job v7_45 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                if (v7_45 != null) {
                    kotlinx.coroutines.Job v7_46 = v7_45.btnConnect;
                    if (v7_46 != null) {
                        v7_46.setText(p8.getString(com.yunke.lib_common.R$string.ble_scanning));
                    }
                }
                kotlinx.coroutines.Job v7_48 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                if (v7_48 != null) {
                    kotlinx.coroutines.Job v7_49 = v7_48.progressScan;
                    if (v7_49 != null) {
                        v7_49.setVisibility(0);
                    }
                }
            }
        } else {
            p8.isBleAuthenticated = 0;
            kotlinx.coroutines.Job v7_51 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_51 != null) {
                kotlinx.coroutines.Job v7_52 = v7_51.tvConnectionStatus;
                if (v7_52 != null) {
                    v7_52.setText(p8.getString(com.yunke.lib_common.R$string.ble_disconnected));
                }
            }
            kotlinx.coroutines.Job v7_54 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_54 != null) {
                kotlinx.coroutines.Job v7_55 = v7_54.tvConnectionStatus;
                if (v7_55 != null) {
                    v7_55.setTextColor(fn0.a(p8, 17170457));
                }
            }
            kotlinx.coroutines.Job v7_57 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_57 != null) {
                kotlinx.coroutines.Job v7_58 = v7_57.tvDeviceName;
                if (v7_58 != null) {
                    v7_58.setText(p8.getString(com.yunke.lib_common.R$string.ble_scan_hint));
                }
            }
            kotlinx.coroutines.Job v7_60 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_60 != null) {
                kotlinx.coroutines.Job v7_61 = v7_60.btnConnect;
                if (v7_61 != null) {
                    v7_61.setText(p8.getString(com.yunke.lib_common.R$string.ble_scan_standard));
                }
            }
            kotlinx.coroutines.Job v7_63 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_63 != null) {
                kotlinx.coroutines.Job v7_64 = v7_63.btnConnect;
                if (v7_64 != null) {
                    v7_64.setVisibility(0);
                }
            }
            kotlinx.coroutines.Job v7_66 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_66 != null) {
                kotlinx.coroutines.Job v7_67 = v7_66.btnScanClassic;
                if (v7_67 != null) {
                    v7_67.setVisibility(0);
                }
            }
            kotlinx.coroutines.Job v7_69 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_69 != null) {
                kotlinx.coroutines.Job v7_70 = v7_69.btnDisconnect;
                if (v7_70 != null) {
                    v7_70.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_72 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_72 != null) {
                kotlinx.coroutines.Job v7_73 = v7_72.btnOta;
                if (v7_73 != null) {
                    v7_73.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_75 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_75 != null) {
                kotlinx.coroutines.Job v7_76 = v7_75.layoutDeviceInfo;
                if (v7_76 != null) {
                    v7_76.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_78 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_78 != null) {
                kotlinx.coroutines.Job v7_79 = v7_78.progressScan;
                if (v7_79 != null) {
                    v7_79.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_81 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_81 != null) {
                kotlinx.coroutines.Job v7_82 = v7_81.layoutSpeedStats;
                if (v7_82 != null) {
                    v7_82.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_84 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_84 != null) {
                kotlinx.coroutines.Job v7_85 = v7_84.layoutSysStats;
                if (v7_85 != null) {
                    v7_85.setVisibility(8);
                }
            }
            if (!p8.hpJackEverDetected) {
                kotlinx.coroutines.Job v7_88 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
                if (v7_88 != null) {
                    kotlinx.coroutines.Job v7_89 = v7_88.tvHpStatus;
                    if (v7_89 != null) {
                        v7_89.setVisibility(8);
                    }
                }
            } else {
                p8 = p8.updateHpStatusUI(0, 1);
            }
            kotlinx.coroutines.Job v7_91 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_91 != null) {
                kotlinx.coroutines.Job v7_92 = v7_91.tvDeviceType;
                if (v7_92 != null) {
                    v7_92.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_94 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_94 != null) {
                kotlinx.coroutines.Job v7_95 = v7_94.tvDataMode;
                if (v7_95 != null) {
                    v7_95.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_97 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_97 != null) {
                kotlinx.coroutines.Job v7_98 = v7_97.tvHfpBadge;
                if (v7_98 != null) {
                    v7_98.setVisibility(8);
                }
            }
            kotlinx.coroutines.Job v7_100 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) p8.viewBinding());
            if (v7_100 != null) {
                kotlinx.coroutines.Job v7_101 = v7_100.layoutHfpStatus;
                if (v7_101 != null) {
                    v7_101.setVisibility(8);
                }
            }
            p8.isOutbotBtDevice = 0;
            p8.hfpSlcState = -1;
            p8.hfpCall = -1;
            p8.hfpCallSetup = -1;
            p8.hfpSignal = -1;
            p8.hfpBattery = -1;
            p8.hfpOperator = 0;
            p8.hfpPeerName = 0;
            kotlinx.coroutines.Job v7_103 = p8.hfpSnapshotJob;
            if (v7_103 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v7_103, 0, 1, 0);
            }
            p8.hfpSnapshotComplete = 0;
            kotlinx.coroutines.Job v7_104 = p8.localHfpCheckJob;
            if (v7_104 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v7_104, 0, 1, 0);
            }
            p8.outbotHfpPromptShown = 0;
            p8.hfpDeviceSerial = 0;
            void v8_1 = p8.updateAuthStatusUI(0);
            v8_1.lastRxBytes = 0;
            v8_1.lastTxBytes = 0;
            v8_1.lastSpeedUpdateTime = 0;
            p8 = v8_1.stopSysStatusPolling();
        }
        p8.updateDiscoveryAreaVisibility();
        return;
    }

    private final void updateConnectionStateColor(boolean p2)
    {
        if (p2 == null) {
            android.widget.TextView v2_8 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v2_8 != null) {
                android.widget.TextView v2_12 = v2_8.tvConnectionStatus;
                if (v2_12 != null) {
                    v2_12.setText(this.getString(com.yunke.lib_common.R$string.ble_connected_auth_failed));
                }
            }
            android.widget.TextView v2_2 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v2_2 != null) {
                android.widget.TextView v2_3 = v2_2.tvConnectionStatus;
                if (v2_3 != null) {
                    v2_3.setTextColor(fn0.a(this, 17170455));
                }
            }
        } else {
            android.widget.TextView v2_6 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v2_6 != null) {
                android.widget.TextView v2_7 = v2_6.tvConnectionStatus;
                if (v2_7 != null) {
                    v2_7.setText(this.getString(com.yunke.lib_common.R$string.ble_connected_authenticated));
                }
            }
            android.widget.TextView v2_10 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v2_10 != null) {
                android.widget.TextView v2_11 = v2_10.tvConnectionStatus;
                if (v2_11 != null) {
                    v2_11.setTextColor(fn0.a(this, 17170453));
                    return;
                }
            }
        }
        return;
    }

    private final void updateDataModeUI(vs p8)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvDataMode;
            if (v0_2 != null) {
                if (this.isOutbotBtDevice) {
                    int v1_5;
                    int v1_15 = p8.a;
                    if (v1_15 != 0) {
                        if (v1_15 != 1) {
                            if (v1_15 != 2) {
                                if (v1_15 != 3) {
                                    v1_5 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_status_unknown, new Object[] {String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v1_15)}), 1))}));
                                } else {
                                    v1_5 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_status_usb);
                                }
                            } else {
                                v1_5 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_status_dual);
                            }
                        } else {
                            v1_5 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_status_ble);
                        }
                    } else {
                        v1_5 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_status_classic);
                    }
                    v1_5.getClass();
                    int v5_2 = new StringBuilder();
                    v5_2.append(this.getString(com.yunke.lib_common.R$string.bt_data_mode_status_prefix, new Object[] {v1_5})));
                    int v1_12 = p8.b;
                    if (v1_12 != p8.a) {
                        String v8_3;
                        if (v1_12 != 0) {
                            if (v1_12 != 1) {
                                if (v1_12 != 2) {
                                    if (v1_12 != 3) {
                                        v8_3 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_unknown);
                                    } else {
                                        v8_3 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_usb);
                                    }
                                } else {
                                    v8_3 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_pending_dual);
                                }
                            } else {
                                v8_3 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_pending_ble);
                            }
                        } else {
                            v8_3 = this.getString(com.yunke.lib_common.R$string.bt_data_mode_pending_classic);
                        }
                        v8_3.getClass();
                        v5_2.append(this.getString(com.yunke.lib_common.R$string.bt_data_mode_status_pending_suffix, new Object[] {v8_3})));
                    }
                    v0_2.setText(v5_2.toString());
                    v0_2.setVisibility(0);
                } else {
                    v0_2.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    private final void updateDiscoveryAreaVisibility()
    {
        int v2;
        android.widget.TextView v0_0 = this.isUsbLinkActive();
        if (v0_0 == null) {
            v2 = 0;
        } else {
            v2 = 8;
        }
        android.widget.TextView v3_8 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v3_8 != null) {
            android.widget.TextView v3_0 = v3_8.tvDeviceListTitle;
            if (v3_0 != null) {
                v3_0.setVisibility(v2);
            }
        }
        android.widget.TextView v3_2 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v3_2 != null) {
            android.widget.TextView v3_3 = v3_2.rvDevices;
            if (v3_3 != null) {
                v3_3.setVisibility(v2);
            }
        }
        android.widget.TextView v3_5 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v3_5 != null) {
            android.widget.TextView v3_6 = v3_5.btnGotoBtSettings;
            if (v3_6 != null) {
                v3_6.setVisibility(v2);
            }
        }
        if (v0_0 != null) {
            android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v0_2 != null) {
                android.widget.TextView v0_3 = v0_2.tvEmpty;
                if (v0_3 != null) {
                    v0_3.setVisibility(8);
                }
            }
            android.widget.ProgressBar v4_2 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
            if (v4_2 != null) {
                android.widget.ProgressBar v4_3 = v4_2.progressScan;
                if (v4_3 != null) {
                    v4_3.setVisibility(8);
                }
            }
        }
        return;
    }

    private final void updateHpStatusUI(zs p3, boolean p4)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvHpStatus;
            if (v0_2 != null) {
                v0_2.setVisibility(0);
                if ((!p4) && (p3 != null)) {
                    if (!p3.a) {
                        v0_2.setText(this.getString(com.yunke.lib_common.R$string.ble_hp_not_inserted));
                        v0_2.setTextColor(fn0.a(this, 17170432));
                        return;
                    } else {
                        v0_2.setText(this.getString(com.yunke.lib_common.R$string.ble_hp_inserted));
                        v0_2.setTextColor(fn0.a(this, 17170453));
                        return;
                    }
                } else {
                    v0_2.setText(this.getString(com.yunke.lib_common.R$string.ble_hp_unplugged));
                    v0_2.setTextColor(fn0.a(this, 17170432));
                }
            }
        }
        return;
    }

    private final void updateSysStatusUI(jt p8)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_1 != null) {
            int v3_3;
            int v2_0 = 0;
            v0_1.layoutSysStats.setVisibility(0);
            v0_1.tvSysCpu.setText(this.getString(com.yunke.lib_common.R$string.ble_sys_cpu, new Object[] {Integer.valueOf(p8.a), Integer.valueOf(p8.b)})));
            int v1_0 = v0_1.tvSysTemp;
            int v3_1 = p8.d;
            if (v3_1 <= -1027080192) {
                v3_3 = this.getString(com.yunke.lib_common.R$string.ble_sys_temp_invalid);
            } else {
                v3_3 = this.getString(com.yunke.lib_common.R$string.ble_sys_temp, new Object[] {Float.valueOf(v3_1)}));
            }
            v1_0.setText(v3_3);
            int v1_1 = this.totalInternalRamKB;
            int v3_7 = (v1_1 - p8.e);
            if (v3_7 <= 0) {
                v3_7 = 0;
            }
            int v1_3 = ((int) ((((long) v3_7) * 100) / ((long) v1_1)));
            if (v1_3 >= 0) {
                v2_0 = 100;
                if (v1_3 <= 100) {
                    v2_0 = v1_3;
                }
            }
            v0_1.tvSysMem.setText(this.getString(com.yunke.lib_common.R$string.ble_sys_mem, new Object[] {Integer.valueOf(v2_0)})));
            v0_1.tvSysUptime.setText(this.getString(com.yunke.lib_common.R$string.ble_sys_uptime, new Object[] {this.formatUptime(p8.i)})));
            return;
        } else {
            return;
        }
    }

    public static synthetic void v(com.yunke.lib_call.ble.BleDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic void w(android.view.View p0)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.setListener$lambda$4(p0);
        return;
    }

    private final Object waitSnapshotEnd(long p11, kotlin.coroutines.Continuation p13)
    {
        com.yunke.lib_call.ble.a v0_2;
        if (!(p13 instanceof com.yunke.lib_call.ble.a)) {
            v0_2 = new com.yunke.lib_call.ble.a(this, p13);
        } else {
            v0_2 = ((com.yunke.lib_call.ble.a) p13);
            Object v1_2 = ((com.yunke.lib_call.ble.a) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.ble.a) p13).label = (v1_2 - -2147483648);
            }
        }
        long v6_1;
        long v11_1;
        Object v13_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.label;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v6_1 = p11;
            v11_1 = 0;
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v11_1 = v0_2.J$1;
                v6_1 = v0_2.J$0;
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11_1 += 50;
            }
        }
        boolean v2_1 = this.hfpSnapshotComplete;
        if (v11_1 >= v6_1) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_1);
        } else {
            if (!v2_1) {
                v0_2.J$0 = v6_1;
                v0_2.J$1 = v11_1;
                v0_2.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(50, v0_2) != v1_1) {
                } else {
                    return v1_1;
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        }
    }

    public static synthetic void x(lr p0, com.yunke.lib_call.ble.BleDeviceActivity p1)
    {
        com.yunke.lib_call.ble.BleDeviceActivity.updateConnectionState$lambda$0(p0, p1);
        return;
    }

    public void initData()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            String v1_2 = this.getString(com.yunke.lib_common.R$string.ble_page_title);
            v1_2.getClass();
            v0_0.setTitleText(v1_2);
        }
        androidx.recyclerview.widget.RecyclerView v0_12 = this.getToolBarView();
        String v1_0 = 0;
        if (v0_12 != null) {
            v0_12.setAddResource(0);
        }
        androidx.recyclerview.widget.RecyclerView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setSettingResource(0);
        }
        this.bleAudioBridge = pq.o.l(this);
        this.adapter = new ev(new j0(this, 12));
        androidx.recyclerview.widget.RecyclerView v0_7 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.rvDevices;
            if (v0_8 != null) {
                v0_8.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_10 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_10 != null) {
            androidx.recyclerview.widget.RecyclerView v0_11 = v0_10.rvDevices;
            if (v0_11 != null) {
                String v2_4 = this.adapter;
                if (v2_4 != null) {
                    v1_0 = v2_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                v0_11.setAdapter(v1_0);
            }
        }
        this.observeStates();
        this.checkPermissions();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onDestroy()
    {
        rs v0_0 = this.bleAudioBridge;
        if (v0_0 != null) {
            if (v0_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v0_0 = 0;
            }
            if (v0_0.a.P == this.authFailedCallback) {
                rs v0_1 = this.bleAudioBridge;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                    v0_1 = 0;
                }
                v0_1.a.P = 0;
            }
        }
        this.authFailedCallback = 0;
        super.onDestroy();
        rs v0_3 = this.speedUpdateJob;
        if (v0_3 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_3, 0, 1, 0);
        }
        this.speedUpdateJob = 0;
        this.stopSysStatusPolling();
        return;
    }

    public void onPause()
    {
        super.onPause();
        rs v1_1 = this.bleAudioBridge;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v1_1 = 0;
        }
        rs v1_3 = v1_1.a;
        v1_3.w1 = 0;
        v1_3.f();
        return;
    }

    public void onRequestPermissionsResult(int p3, String[] p4, int[] p5)
    {
        p4.getClass();
        p5.getClass();
        super.onRequestPermissionsResult(p3, p4, p5);
        if (p3 == 1001) {
            int v0 = 0;
            while (v0 < p5.length) {
                if (p5[v0] != 0) {
                    android.widget.Toast.makeText(this, com.yunke.lib_common.R$string.ble_need_bluetooth_permission, 0).show();
                    return;
                } else {
                    v0++;
                }
            }
            this.startScan();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.tryReconnectCachedDevice();
        if (!this.isUsbLinkActive()) {
            rs v1_2 = this.bleAudioBridge;
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v1_2 = 0;
            }
            rs v1_1 = v1_2.a;
            v1_1.w1 = 1;
            if (!v1_1.x1) {
                v1_1.e();
            }
        }
        return;
    }

    public void setListener()
    {
        android.widget.ImageView v0_4 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.ImageView v0_11 = v0_4.tabEarphone;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new bu(this, 2));
            }
        }
        android.widget.ImageView v0_2 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.ImageView v0_3 = v0_2.btnConnect;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new bu(this, 3));
            }
        }
        android.widget.ImageView v0_6 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.ImageView v0_7 = v0_6.btnScanClassic;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new bu(this, 4));
            }
        }
        android.widget.ImageView v0_9 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_9 != null) {
            android.widget.ImageView v0_10 = v0_9.btnDisconnect;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new bu(this, 5));
            }
        }
        android.widget.ImageView v0_13 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_13 != null) {
            android.widget.ImageView v0_14 = v0_13.btnOta;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new u2(3));
            }
        }
        android.widget.ImageView v0_16 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_16 != null) {
            android.widget.ImageView v0_17 = v0_16.btnGotoBtSettings;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new bu(this, 0));
            }
        }
        android.widget.ImageView v0_19 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_19 != null) {
            android.widget.ImageView v0_20 = v0_19.btnUacSettings;
            if (v0_20 != null) {
                v0_20.setOnClickListener(new bu(this, 1));
            }
        }
        android.widget.ImageView v0_22 = ((com.yunke.module_call.databinding.ActivityBleDeviceBinding) this.viewBinding());
        if (v0_22 != null) {
            android.widget.ImageView v0_23 = v0_22.btnUacSettings;
            if (v0_23 != null) {
                v0_23.setOnLongClickListener(new cu(this, 0));
            }
        }
        return;
    }
}

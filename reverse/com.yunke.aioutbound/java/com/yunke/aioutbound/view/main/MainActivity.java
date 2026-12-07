package com.yunke.aioutbound.view.main;
public final class MainActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final oh2 Companion = None;
    private static final String KEY_HAS_CHECKED_BT_PERMISSIONS = "has_checked_bt_permissions";
    private static final String KEY_HAS_REQUESTED_BT_PERMISSIONS = "has_requested_bt_permissions";
    private final int REQ_ALL_RUNTIME;
    private final int REQ_ANSWER_PHONE_CALLS;
    private final int REQ_BLUETOOTH_PERMISSIONS;
    private final long backPressInterval;
    private final kotlin.jvm.functions.Function1 bridgeStatusListener;
    private Runnable guideRetryRunnable;
    private boolean hasCheckedBluetoothModePermissions;
    private boolean hasRequestedBluetoothPermissions;
    private boolean hasTriggeredSetupWizard;
    private long lastBackPressTime;
    private String lastLocaleTag;
    private long lastPermissionCheckTime;
    private th2 mAdapter;
    private final kotlin.Lazy mCustomerFragment$delegate;
    private final kotlin.Lazy mDialFragment$delegate;
    private java.util.ArrayList mFragmentList;
    private final kotlin.Lazy mMineFragment$delegate;
    private final kotlin.Lazy mScriptFragment$delegate;
    private final kotlin.Lazy mTaskListFragment$delegate;
    private final kotlinx.coroutines.CoroutineScope mainScope;
    private boolean pendingShowPermissionGuide;
    private final long permissionCheckMinInterval;
    private Runnable permissionRefreshRunnable;
    private int selectPosition;
    private com.yunke.aioutbound.view.window.SpecialPermissionGuideDialog specialPermissionDialog;

    static MainActivity()
    {
        com.yunke.aioutbound.view.main.MainActivity.Companion = new oh2();
        return;
    }

    public MainActivity()
    {
        this.mFragmentList = new java.util.ArrayList();
        this.selectPosition = 2;
        this.mTaskListFragment$delegate = kotlin.LazyKt.lazy(new yo1(3));
        this.mCustomerFragment$delegate = kotlin.LazyKt.lazy(new yo1(4));
        this.mDialFragment$delegate = kotlin.LazyKt.lazy(new yo1(5));
        this.mScriptFragment$delegate = kotlin.LazyKt.lazy(new yo1(6));
        this.mMineFragment$delegate = kotlin.LazyKt.lazy(new yo1(7));
        this.REQ_ANSWER_PHONE_CALLS = 10010;
        this.REQ_BLUETOOTH_PERMISSIONS = 10011;
        this.REQ_ALL_RUNTIME = 10012;
        this.lastLocaleTag = "";
        this.permissionCheckMinInterval = 2000;
        this.bridgeStatusListener = new nh2(this, 0);
        this.mainScope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain()));
        this.backPressInterval = 2000;
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        com.yunke.aioutbound.view.main.MainActivity.bridgeStatusListener$lambda$0$0(p0);
        return;
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.main.MainActivity p0, v94 p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.bridgeStatusListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.main.MainActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic com.yunke.aioutbound.view.main.call.DialFragment D()
    {
        return com.yunke.aioutbound.view.main.MainActivity.mDialFragment_delegate$lambda$0();
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.main.MainActivity p0, com.yunke.module_api.bean.WHBAppVersionBean p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit F(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.onRequestPermissionsResult$lambda$4$1(p0);
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$9(p0, p1);
    }

    public static synthetic kotlin.Unit H(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.onRequestPermissionsResult$lambda$3$1(p0);
    }

    public static synthetic kotlin.Unit I(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    public static synthetic com.yunke.aioutbound.view.main.model.ModelFragment J()
    {
        return com.yunke.aioutbound.view.main.MainActivity.mScriptFragment_delegate$lambda$0();
    }

    public static synthetic kotlin.Unit K(com.yunke.aioutbound.view.main.MainActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic kotlin.Unit L(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$10(p0, p1);
    }

    public static synthetic kotlin.Unit M(com.yunke.aioutbound.view.main.MainActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic void N(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        com.yunke.aioutbound.view.main.MainActivity.onRequestPermissionsResult$lambda$1(p0);
        return;
    }

    public static synthetic com.yunke.aioutbound.view.main.customer.CustomerFragment O()
    {
        return com.yunke.aioutbound.view.main.MainActivity.mCustomerFragment_delegate$lambda$0();
    }

    public static final synthetic void access$checkBluetoothPermissionsInternal(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.checkBluetoothPermissionsInternal();
        return;
    }

    public static final synthetic long access$getBackPressInterval$p(com.yunke.aioutbound.view.main.MainActivity p2)
    {
        return p2.backPressInterval;
    }

    public static final synthetic long access$getLastBackPressTime$p(com.yunke.aioutbound.view.main.MainActivity p2)
    {
        return p2.lastBackPressTime;
    }

    public static final synthetic com.yunke.aioutbound.view.window.SpecialPermissionGuideDialog access$getSpecialPermissionDialog$p(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return p0.specialPermissionDialog;
    }

    public static final synthetic void access$selectTab(com.yunke.aioutbound.view.main.MainActivity p0, int p1)
    {
        p0.selectTab(p1);
        return;
    }

    public static final synthetic void access$setGuideRetryRunnable$p(com.yunke.aioutbound.view.main.MainActivity p0, Runnable p1)
    {
        p0.guideRetryRunnable = p1;
        return;
    }

    public static final synthetic void access$setHasCheckedBluetoothModePermissions$p(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        p0.hasCheckedBluetoothModePermissions = p1;
        return;
    }

    public static final synthetic void access$setLastBackPressTime$p(com.yunke.aioutbound.view.main.MainActivity p0, long p1)
    {
        p0.lastBackPressTime = p1;
        return;
    }

    public static final synthetic void access$setPendingShowPermissionGuide$p(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        p0.pendingShowPermissionGuide = p1;
        return;
    }

    public static final synthetic void access$setPermissionRefreshRunnable$p(com.yunke.aioutbound.view.main.MainActivity p0, Runnable p1)
    {
        p0.permissionRefreshRunnable = p1;
        return;
    }

    public static final synthetic void access$showSetupWizardDialog(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.showSetupWizardDialog();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.MainViewModel access$viewModel(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.MainViewModel) p0.viewModel());
    }

    private static final kotlin.Unit bridgeStatusListener$lambda$0(com.yunke.aioutbound.view.main.MainActivity p1, v94 p2)
    {
        p2.getClass();
        p1.runOnUiThread(new n21(p1, 1));
        return kotlin.Unit.INSTANCE;
    }

    private static final void bridgeStatusListener$lambda$0$0(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.updateTakeoverBanner();
        return;
    }

    private final void checkBluetoothModePermissions()
    {
        int v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (v0_0.isNormalAppMode()) {
            if (!v0_0.isTutuMode()) {
                if (!v0_0.isOutbotBtMode()) {
                    if (this.hasCheckedBluetoothModePermissions) {
                        this.checkBluetoothPermissionsInternal();
                        return;
                    } else {
                        kotlinx.coroutines.BuildersKt.launch$default(this.mainScope, 0, 0, new ph2(this, 0), 3, 0);
                        return;
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "外呼宝高级版(OUTBOT_BT)，跳过默认拨号/无障碍强制引导");
                    this.hasCheckedBluetoothModePermissions = 1;
                    this.showSetupWizardDialog();
                    return;
                }
            } else {
                if (!gp4.h) {
                    com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "图图智控模式但未连接，回退到蓝牙声卡权限检测");
                    this.checkBluetoothPermissionsInternal();
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "图图智控模式且已连接，跳过蓝牙权限检测");
                    this.hasCheckedBluetoothModePermissions = 1;
                    if (pp4.a) {
                        this.showSetupWizardDialog();
                    }
                    return;
                }
            }
        } else {
            com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "工作手机模式，跳过普通APP模式权限检测");
            return;
        }
    }

    private final void checkBluetoothPermissionsInternal()
    {
        String[] v0_0 = uk1.h(this);
        java.util.ArrayList v2_1 = v0_0.b;
        int v3_1 = v0_0.c;
        String v4_1 = v0_0.d;
        String v5_2 = v0_0.e;
        int v1_0 = s12.o("蓝牙模式权限状态: 蓝牙开关=", v0_0.a, ", 蓝牙权限=", v2_1, ", 定位权限=");
        qq0.z(v1_0, v3_1, ", 定位服务=", v4_1, ", 无障碍=");
        v1_0.append(v5_2);
        com.yunke.lib_common.util.LogUtil.i("PermissionCheck", v1_0.toString());
        if (!v0_0.b()) {
            if ((v2_1 == null) || (v3_1 == 0)) {
                String[] v0_3;
                if (android.os.Build$VERSION.SDK_INT < 31) {
                    v0_3 = new String[1];
                    v0_3[0] = "android.permission.ACCESS_FINE_LOCATION";
                } else {
                    v0_3 = new String[3];
                    v0_3[0] = "android.permission.BLUETOOTH_SCAN";
                    v0_3[1] = "android.permission.BLUETOOTH_CONNECT";
                    v0_3[2] = "android.permission.ACCESS_FINE_LOCATION";
                }
                java.util.ArrayList v2_6 = new java.util.ArrayList();
                String v5_1 = v0_3.length;
                int v6_1 = 0;
                while (v6_1 < v5_1) {
                    String v7_1 = v0_3[v6_1];
                    if (af2.m(this, v7_1) != 0) {
                        v2_6.add(v7_1);
                    }
                    v6_1++;
                }
                if ((!v2_6.isEmpty()) && (!this.hasRequestedBluetoothPermissions)) {
                    String[] v0_10 = new StringBuilder("蓝牙模式需要申请运行时权限: ");
                    v0_10.append(v2_6);
                    com.yunke.lib_common.util.LogUtil.w("PermissionCheck", v0_10.toString());
                    this.hasRequestedBluetoothPermissions = 1;
                    String[] v0_12 = new String[0];
                    af2.e0(this, ((String[]) v2_6.toArray(v0_12)), this.REQ_BLUETOOTH_PERMISSIONS);
                    return;
                }
            }
            this.hasCheckedBluetoothModePermissions = 1;
            t75.M(this, new mh2(this, 8), new mh2(this, 1));
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "蓝牙模式所有权限已满足");
            this.hasCheckedBluetoothModePermissions = 1;
            this.showSetupWizardDialog();
            return;
        }
    }

    private static final kotlin.Unit checkBluetoothPermissionsInternal$lambda$1(com.yunke.aioutbound.view.main.MainActivity p1)
    {
        p1.pendingShowPermissionGuide = 1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit checkBluetoothPermissionsInternal$lambda$2(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.showSetupWizardDialog();
        return kotlin.Unit.INSTANCE;
    }

    private final boolean checkCaptureAudioOutputPermission()
    {
        if (af2.m(this, "android.permission.CAPTURE_AUDIO_OUTPUT") != 0) {
            return 0;
        } else {
            com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "已获得 CAPTURE_AUDIO_OUTPUT 权限");
            return 1;
        }
    }

    private final void checkPermission()
    {
        String[] v0_0 = this.collectMissingRuntimePermissions();
        int v1_2 = ((java.util.Collection) v0_0);
        if (v1_2.isEmpty()) {
            this.checkSpecialPermissions();
            return;
        } else {
            String v2_0 = new StringBuilder("缺失运行时权限: ");
            v2_0.append(v0_0);
            com.yunke.lib_common.util.LogUtil.w("PermissionCheck", v2_0.toString());
            String[] v0_3 = new String[0];
            af2.e0(this, ((String[]) v1_2.toArray(v0_3)), this.REQ_ALL_RUNTIME);
            return;
        }
    }

    private final void checkSpecialPermissions()
    {
        if (this.specialPermissionDialog == null) {
            if (((android.os.Build$VERSION.SDK_INT < 30) || (c6.q())) && (android.provider.Settings.canDrawOverlays(this))) {
                String v0_4;
                String v0_3 = this.getSystemService("power");
                if (!(v0_3 instanceof android.os.PowerManager)) {
                    v0_4 = 0;
                } else {
                    v0_4 = ((android.os.PowerManager) v0_3);
                }
                if ((v0_4 == null) || (v0_4.isIgnoringBatteryOptimizations(this.getPackageName()))) {
                    com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "所有特殊权限已授权");
                    this.onAllPermissionsReady();
                    return;
                }
            }
            com.yunke.lib_common.util.LogUtil.w("PermissionCheck", "有缺失的特殊权限，显示清单弹窗");
            String v0_9 = new com.yunke.aioutbound.view.window.SpecialPermissionGuideDialog(this, new mh2(this, 0));
            this.specialPermissionDialog = v0_9;
            v0_9.show();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("PermissionCheck", "特殊权限弹窗已存在，跳过重复创建");
            return;
        }
    }

    private static final kotlin.Unit checkSpecialPermissions$lambda$0(com.yunke.aioutbound.view.main.MainActivity p2)
    {
        com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "特殊权限全部授权完成");
        p2.specialPermissionDialog = 0;
        p2.onAllPermissionsReady();
        return kotlin.Unit.INSTANCE;
    }

    private final java.util.List collectMissingRuntimePermissions()
    {
        Object v2 = "android.permission.READ_PHONE_NUMBERS";
        String v4 = "android.permission.READ_CALL_LOG";
        String v6 = "android.permission.READ_CONTACTS";
        java.util.Iterator v0_1 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"android.permission.RECORD_AUDIO", "android.permission.ANSWER_PHONE_CALLS"}));
        if (android.os.Build$VERSION.SDK_INT <= 29) {
            kotlin.collections.CollectionsKt.c(((java.util.Collection) v0_1), ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))));
        }
        java.util.Iterator v0_3 = ((Iterable) v0_1);
        java.util.ArrayList v1_4 = new java.util.ArrayList();
        java.util.Iterator v0_4 = v0_3.iterator();
        while (v0_4.hasNext()) {
            Object v2_6 = v0_4.next();
            if (af2.m(this, ((String) v2_6)) != 0) {
                v1_4.add(v2_6);
            }
        }
        return v1_4;
    }

    private final void forceReloadFragment(com.yunke.module_base.view.fragment.ViewModelFragment p1)
    {
        p1.setLoadData(1);
        p1.onLoadData2();
        p1.refreshNetwork();
        return;
    }

    private final String getCallTypeString(com.yunke.module_api.bean.CallTypeEnum p1)
    {
        return tm2.I(p1.getType());
    }

    private final String getCurrentLocaleTag()
    {
        String v1_6 = this.getResources().getConfiguration().getLocales().get(0);
        if (v1_6 != null) {
            String v1_2 = v1_6.toLanguageTag();
            if (v1_2 != null) {
                return v1_2;
            }
        }
        return "";
    }

    private final com.yunke.aioutbound.view.main.customer.CustomerFragment getMCustomerFragment()
    {
        return ((com.yunke.aioutbound.view.main.customer.CustomerFragment) this.mCustomerFragment$delegate.getValue());
    }

    private final com.yunke.aioutbound.view.main.call.DialFragment getMDialFragment()
    {
        return ((com.yunke.aioutbound.view.main.call.DialFragment) this.mDialFragment$delegate.getValue());
    }

    private final com.yunke.aioutbound.view.main.mine.MineFragment getMMineFragment()
    {
        return ((com.yunke.aioutbound.view.main.mine.MineFragment) this.mMineFragment$delegate.getValue());
    }

    private final com.yunke.aioutbound.view.main.model.ModelFragment getMScriptFragment()
    {
        return ((com.yunke.aioutbound.view.main.model.ModelFragment) this.mScriptFragment$delegate.getValue());
    }

    private final com.yunke.aioutbound.view.main.task.TaskListFragment getMTaskListFragment()
    {
        return ((com.yunke.aioutbound.view.main.task.TaskListFragment) this.mTaskListFragment$delegate.getValue());
    }

    private final void handleDialPhone(android.content.Intent p2)
    {
        String v2_1;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p2.getStringExtra("phoneNumber");
        }
        if ((v2_1 != null) && (v2_1.length() != 0)) {
            this.selectTab(0);
            com.yunke.aioutbound.view.main.call.DialFragment v1_1 = this.getMDialFragment();
            v1_1.getClass();
            v1_1.F();
            v1_1.E(com.yunke.aioutbound.view.main.call.DialFragment.D(v2_1), 1);
        }
        return;
    }

    private final void hideFragment(androidx.fragment.app.Fragment p1)
    {
        return;
    }

    private final void jumpToTab(android.content.Intent p2)
    {
        int v2_1;
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = p2.getStringExtra("path");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "configPage")) {
            this.selectPosition = 3;
        }
        int v2_3 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v2_3 != 0) {
            int v2_4 = v2_3.customTabBar;
            if (v2_4 != 0) {
                v2_4.b(this.selectPosition);
            }
        }
        this.selectTab(this.selectPosition);
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.onRequestPermissionsResult$lambda$3$0(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.onRequestPermissionsResult$lambda$4$0(p0);
    }

    private static final com.yunke.aioutbound.view.main.customer.CustomerFragment mCustomerFragment_delegate$lambda$0()
    {
        return new com.yunke.aioutbound.view.main.customer.CustomerFragment();
    }

    private static final com.yunke.aioutbound.view.main.call.DialFragment mDialFragment_delegate$lambda$0()
    {
        return new com.yunke.aioutbound.view.main.call.DialFragment();
    }

    private static final com.yunke.aioutbound.view.main.mine.MineFragment mMineFragment_delegate$lambda$0()
    {
        return new com.yunke.aioutbound.view.main.mine.MineFragment();
    }

    private static final com.yunke.aioutbound.view.main.model.ModelFragment mScriptFragment_delegate$lambda$0()
    {
        return new com.yunke.aioutbound.view.main.model.ModelFragment();
    }

    private static final com.yunke.aioutbound.view.main.task.TaskListFragment mTaskListFragment_delegate$lambda$0()
    {
        return new com.yunke.aioutbound.view.main.task.TaskListFragment();
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.MainActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.MainActivity p0, com.yunke.module_api.bean.WHBAppVersionBean p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    private final void onAllPermissionsReady()
    {
        this.checkCaptureAudioOutputPermission();
        this.checkBluetoothModePermissions();
        return;
    }

    private final void onLocaleChangedReloadData()
    {
        this.updateTakeoverBanner();
        this.forceReloadFragment(this.getMTaskListFragment());
        this.forceReloadFragment(this.getMCustomerFragment());
        this.forceReloadFragment(this.getMDialFragment());
        this.forceReloadFragment(this.getMScriptFragment());
        this.forceReloadFragment(this.getMMineFragment());
        return;
    }

    private static final void onRequestPermissionsResult$lambda$1(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.checkSpecialPermissions();
        return;
    }

    private static final void onRequestPermissionsResult$lambda$3(com.yunke.aioutbound.view.main.MainActivity p3)
    {
        t75.M(p3, new mh2(p3, 6), new mh2(p3, 7));
        return;
    }

    private static final kotlin.Unit onRequestPermissionsResult$lambda$3$0(com.yunke.aioutbound.view.main.MainActivity p1)
    {
        p1.pendingShowPermissionGuide = 1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit onRequestPermissionsResult$lambda$3$1(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.showSetupWizardDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final void onRequestPermissionsResult$lambda$4(com.yunke.aioutbound.view.main.MainActivity p3)
    {
        t75.M(p3, new mh2(p3, 4), new mh2(p3, 5));
        return;
    }

    private static final kotlin.Unit onRequestPermissionsResult$lambda$4$0(com.yunke.aioutbound.view.main.MainActivity p1)
    {
        p1.pendingShowPermissionGuide = 1;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit onRequestPermissionsResult$lambda$4$1(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.showSetupWizardDialog();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.checkSpecialPermissions$lambda$0(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$7$0(p0);
    }

    public static synthetic com.yunke.aioutbound.view.main.task.TaskListFragment r()
    {
        return com.yunke.aioutbound.view.main.MainActivity.mTaskListFragment_delegate$lambda$0();
    }

    private final boolean renderBridgeBanner(android.widget.TextView p6)
    {
        r94.a.c();
        kotlin.Triple v0_3 = r94.b;
        Integer v1_5 = r94.f;
        v0_3.getClass();
        v1_5.getClass();
        r94.g.getClass();
        if (v0_3.a) {
            kotlin.Triple v0_4;
            kotlin.Triple v0_1 = v1_5.ordinal();
            if (v0_1 == 2) {
                v0_4 = new kotlin.Triple(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_banner_online), Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), Integer.valueOf(co3.shape_main_banner_bg));
            } else {
                if (v0_1 == 3) {
                    v0_4 = new kotlin.Triple(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_banner_failed), Integer.valueOf(com.yunke.lib_common.R$color.color_FF3042), Integer.valueOf(co3.shape_main_banner_error_bg));
                } else {
                    if (v0_1 == 4) {
                        v0_4 = new kotlin.Triple(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_banner_invalid), Integer.valueOf(com.yunke.lib_common.R$color.color_FF3042), Integer.valueOf(co3.shape_main_banner_error_bg));
                    } else {
                        v0_4 = new kotlin.Triple(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_banner_connecting), Integer.valueOf(com.yunke.lib_common.R$color.color_FF8A00), Integer.valueOf(co3.shape_main_banner_warn_bg));
                    }
                }
            }
            Integer v1_14 = ((Number) v0_4.component1()).intValue();
            Integer v3_10 = ((Number) v0_4.component2()).intValue();
            kotlin.Triple v0_10 = ((Number) v0_4.component3()).intValue();
            p6.setText(this.getString(v1_14));
            p6.setTextColor(fn0.a(this, v3_10));
            p6.setBackgroundResource(v0_10);
            p6.setVisibility(0);
            this.updateAiTabIcon(1);
            return 1;
        } else {
            return 0;
        }
    }

    private final void retryRefreshPermissions(com.yunke.aioutbound.view.window.SpecialPermissionGuideDialog p4)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                kotlin.jvm.internal.Ref$IntRef v1_2 = this.permissionRefreshRunnable;
                if (v1_2 != null) {
                    v0_2.removeCallbacks(v1_2);
                }
                qh2 v2_1 = new qh2(this, p4, new kotlin.jvm.internal.Ref$IntRef(), v0_2);
                this.permissionRefreshRunnable = v2_1;
                v0_2.postDelayed(v2_1, 500);
            }
        }
        return;
    }

    private final void retryShowPermissionGuide()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                long v1_2 = this.guideRetryRunnable;
                if (v1_2 != 0) {
                    v0_2.removeCallbacks(v1_2);
                }
                rh2 v3_1 = new rh2(this, new kotlin.jvm.internal.Ref$IntRef(), uk1.h(this), v0_2);
                this.guideRetryRunnable = v3_1;
                v0_2.postDelayed(v3_1, 500);
            }
        }
        return;
    }

    public static synthetic void s(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        com.yunke.aioutbound.view.main.MainActivity.onRequestPermissionsResult$lambda$3(p0);
        return;
    }

    private final void selectTab(int p4)
    {
        if ((p4 >= null) && (p4 < this.mFragmentList.size())) {
            this.hideFragment(((androidx.fragment.app.Fragment) this.mFragmentList.get(this.selectPosition)));
            this.selectPosition = p4;
            androidx.fragment.app.Fragment v0_2 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
            if (v0_2 != null) {
                androidx.fragment.app.Fragment v0_3 = v0_2.customTabBar;
                if (v0_3 != null) {
                    v0_3.b(p4);
                }
            }
            this.showFragment(((androidx.fragment.app.Fragment) this.mFragmentList.get(this.selectPosition)));
        }
        if (p4 == 2) {
            int v3_3;
            com.yunke.lib_common.animation.AnimationUtil v4_2 = new com.yunke.lib_common.animation.AnimationUtil();
            androidx.fragment.app.Fragment v0_9 = this.getContext();
            int v3_2 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
            if (v3_2 == 0) {
                v3_3 = 0;
            } else {
                v3_3 = v3_2.ivAiCenter;
            }
            v4_2.startAnimation(v0_9, v3_3, com.yunke.lib_common.R$anim.bt_click_scale, 0);
        }
        return;
    }

    private static final r15 setListener$lambda$0$0(android.view.View p4, r15 p5)
    {
        p4.getClass();
        p5.getClass();
        p4.setPadding(p4.getPaddingLeft(), p5.a.g(1).b, p4.getPaddingRight(), p4.getPaddingBottom());
        return p5;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        p0.showSetupWizardDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        h75.r0(p0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$10(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        p0.updateTakeoverBanner();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.MainActivity p0, int p1)
    {
        p0.selectTab(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.MainActivity p3, String p4)
    {
        p4.getClass();
        g2 v0_1 = p3.getTAG();
        v0_1.getClass();
        String v1_2 = new StringBuilder("收到拨号广播  phone=");
        v1_2.append(p4);
        v1_2.append("   解决小米手机从 Service 启动 Activity 被后台限制的问题");
        com.yunke.lib_common.util.LogUtil.w(v0_1, v1_2.toString());
        if (p4.length() > 0) {
            g2.j(p3, p4);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.main.MainActivity p0, com.yunke.module_api.bean.WHBAppVersionBean p1)
    {
        if (p1 != null) {
            p0.showUpgradeDialog(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.main.MainActivity p0, com.yunke.module_api.bean.WHBAppVersionBean p1)
    {
        p1.getClass();
        p0.showUpgradeDialog(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.main.MainActivity p1, String p2)
    {
        p2.getClass();
        if (p2.length() > 0) {
            qw4.d(p1, p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.main.MainActivity p2, Integer p3)
    {
        if (p3 != 0) {
            kw4.c(p2, p3.intValue(), new mh2(p2, 3));
        } else {
            kw4.b();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7$0(com.yunke.aioutbound.view.main.MainActivity p3)
    {
        androidx.lifecycle.MutableLiveData v3_4 = ((com.yunke.aioutbound.view.main.MainViewModel) p3.viewModel());
        if (v3_4 != null) {
            kotlinx.coroutines.Job v0 = v3_4.d;
            if (v0 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
            }
            v3_4.d = 0;
            v3_4.c.postValue(0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.main.MainActivity p2, boolean p3)
    {
        String v0_1 = new StringBuilder("收到退出广播 it=");
        v0_1.append(p3);
        com.yunke.lib_common.util.LogUtil.i("EVENT_LOGOUT", v0_1.toString());
        if (p3) {
            p2.finish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$9(com.yunke.aioutbound.view.main.MainActivity p2, boolean p3)
    {
        if (p3 != null) {
            com.yunke.lib_common.util.SharedManage.INSTANCE.putString("key_upgrade_ignored_version_codes", "");
            com.yunke.lib_common.util.LogUtil.w("js4", "已清除忽略版本列表");
            com.yunke.lib_http.account.AccountManage.INSTANCE.logout();
            android.content.Context v3_2 = p2.getContext();
            v3_2.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/LoginByCodeActivity").with(0).navigation(v3_2);
            p2.finish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showDebugSetupWizardDialog()
    {
        return;
    }

    private final void showFragment(androidx.fragment.app.Fragment p5)
    {
        boolean v0_4 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_4) {
            boolean v0_9 = v0_4.viewPager2;
            if (v0_9) {
                v0_9.setCurrentItem(this.selectPosition);
            }
        }
        if (!(p5 instanceof com.yunke.aioutbound.view.main.task.TaskListFragment)) {
            if (!(p5 instanceof com.yunke.aioutbound.view.main.customer.CustomerFragment)) {
                if (!(p5 instanceof com.yunke.aioutbound.view.main.call.DialFragment)) {
                    if ((p5 instanceof com.yunke.aioutbound.view.main.mine.MineFragment)) {
                        ((com.yunke.aioutbound.view.main.mine.MineFragment) p5).onLoadData2();
                        gj4 v5_3 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) ((com.yunke.aioutbound.view.main.mine.MineFragment) p5).viewModel());
                        if (v5_3 != null) {
                            v5_3.d();
                        }
                        this.test();
                    }
                } else {
                    this.getMDialFragment().s();
                    ((com.yunke.aioutbound.view.main.call.DialFragment) p5).onLoadData2();
                }
            } else {
                ((com.yunke.aioutbound.view.main.customer.CustomerFragment) p5).onLoadData2();
            }
        } else {
            boolean v0_8;
            ((com.yunke.aioutbound.view.main.task.TaskListFragment) p5).onLoadData2();
            boolean v0_7 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) ((com.yunke.aioutbound.view.main.task.TaskListFragment) p5).viewBinding());
            if (!v0_7) {
                v0_8 = 0;
            } else {
                v0_8 = v0_7.ibAddTask;
            }
            if (v0_8) {
                gj4 v5_9;
                boolean v0_11 = new com.yunke.lib_common.animation.AnimationUtil();
                android.content.Context v2 = ((com.yunke.aioutbound.view.main.task.TaskListFragment) p5).getMContext();
                gj4 v5_8 = ((com.yunke.aioutbound.databinding.FragmentTaskListBinding) ((com.yunke.aioutbound.view.main.task.TaskListFragment) p5).viewBinding());
                if (v5_8 == null) {
                    v5_9 = 0;
                } else {
                    v5_9 = v5_8.ibAddTask;
                }
                v0_11.startAnimation(v2, v5_9, com.yunke.module_base.R$anim.view_in_from_right, 0);
            }
        }
        gj4 v5_10 = this.getMTaskListFragment();
        boolean v0_12 = v5_10.h;
        if ((v0_12) && (v0_12.isShowing() == 1)) {
            boolean v0_14 = v5_10.h;
            if (v0_14) {
                v0_14.dismiss();
            }
        }
        boolean v0_15 = v5_10.g;
        if ((v0_15) && (v0_15.isShowing() == 1)) {
            gj4 v5_11 = v5_10.g;
            if (v5_11 != null) {
                v5_11.dismiss();
            }
        }
        this.getMCustomerFragment().o();
        return;
    }

    private final void showSetupWizardDialog()
    {
        return;
    }

    private final void showUpgradeDialog(com.yunke.module_api.bean.WHBAppVersionBean p3)
    {
        com.yunke.aioutbound.view.window.VersionDialog v0_1 = new com.yunke.aioutbound.view.window.VersionDialog(this);
        v0_1.d();
        v0_1.e(p3);
        v0_1.d = new xs3(this, 24);
        return;
    }

    private final void startAnotherApp()
    {
        if (!this.checkCaptureAudioOutputPermission()) {
            if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) {
                try {
                    String v0_8 = new android.content.Intent();
                    v0_8.setPackage("com.yunke.phonebridge");
                    v0_8.putExtra("needHide", 1);
                    v0_8.addFlags(268435456);
                    this.startActivity(v0_8);
                    String v0_1 = this.getTAG();
                    v0_1.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v0_1, "启动phone bridge应用成功");
                    return;
                } catch (String v0_2) {
                    v0_2.printStackTrace();
                    String v1_4 = ((com.yunke.aioutbound.view.main.MainViewModel) this.viewModel());
                    if (v1_4 != null) {
                        String v1_5 = v1_4.getTipMsgLd();
                        if (v1_5 != null) {
                            String v4_0 = v0_2.getMessage();
                            if (v4_0 == null) {
                                v4_0 = "";
                            }
                            v1_5.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, this.getString(com.yunke.lib_common.R$string.phone_bridge_start_failed_with_reason, new Object[] {v4_0})), 0, 0, 13, 0));
                        }
                    }
                    String v9_1 = this.getTAG();
                    v9_1.getClass();
                    ec4.w("启动phone bridge应用失败  ", v0_2.getMessage(), v9_1);
                    return;
                }
            } else {
                String v9_2 = this.getTAG();
                v9_2.getClass();
                com.yunke.lib_common.util.LogUtil.w(v9_2, "普通手机不需要启动phonebridge");
                return;
            }
        } else {
            return;
        }
    }

    private final void startCallingService()
    {
        q40.H(6, "action_get_data", 0, 0);
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isLogin()) {
            r22.U(this);
        }
        return;
    }

    public static synthetic r15 t(android.view.View p0, r15 p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setListener$lambda$0$0(p0, p1);
    }

    private final void test()
    {
        return;
    }

    public static synthetic void u(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        com.yunke.aioutbound.view.main.MainActivity.onRequestPermissionsResult$lambda$4(p0);
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.MainActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.checkBluetoothPermissionsInternal$lambda$2(p0);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.checkBluetoothPermissionsInternal$lambda$1(p0);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.main.MainActivity p0)
    {
        return com.yunke.aioutbound.view.main.MainActivity.setLiveDataListener$lambda$0(p0);
    }

    public static synthetic com.yunke.aioutbound.view.main.mine.MineFragment z()
    {
        return com.yunke.aioutbound.view.main.MainActivity.mMineFragment_delegate$lambda$0();
    }

    public final String extractNames(String p3)
    {
        p3.getClass();
        return kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\(.*?\\)").replace(kotlin.text.StringsKt.P(p3, "智能助手", ""), "")).toString();
    }

    public void initData()
    {
        this.mFragmentList.add(this.getMDialFragment());
        this.mFragmentList.add(this.getMCustomerFragment());
        this.mFragmentList.add(this.getMTaskListFragment());
        this.mFragmentList.add(this.getMScriptFragment());
        this.mFragmentList.add(this.getMMineFragment());
        this.mAdapter = new th2(this, this.mFragmentList);
        String v0_6 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_6 != null) {
            String v0_7 = v0_6.viewPager2;
            if (v0_7 != null) {
                v0_7.setAdapter(this.mAdapter);
            }
        }
        String v0_9 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_9 != null) {
            String v0_10 = v0_9.viewPager2;
            if (v0_10 != null) {
                v0_10.setUserInputEnabled(0);
            }
        }
        String v0_13 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_13 != null) {
            String v0_14 = v0_13.viewPager2;
            if (v0_14 != null) {
                v0_14.setOffscreenPageLimit(this.mFragmentList.size());
            }
        }
        String v0_16 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_16 != null) {
            String v0_17 = v0_16.customTabBar;
            if (v0_17 != null) {
                v0_17.setBackgroundColor(0);
            }
        }
        this.jumpToTab(this.getIntent());
        com.yunke.lib_common.util.NetworkQualityMonitor.INSTANCE.start(this);
        this.startCallingService();
        h75.r0(this);
        String v0_21 = ((com.yunke.aioutbound.view.main.MainViewModel) this.viewModel());
        if (v0_21 != null) {
            v0_21.loadData(this.getContext());
        }
        try {
            String v0 = tm2.a;
            tm2.B0();
            kotlin.Result.constructor-impl(Boolean.valueOf(tm2.n));
        } catch (String v0_24) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_24));
        }
        if (com.yunke.lib_common.bean.PhoneBrandEnum.REALME == com.yunke.lib_common.util.AppUtil.getPhoneType()) {
            this.startAnotherApp();
        }
        this.updateTakeoverBanner();
        com.yunke.lib_common.util.LogUtil.INSTANCE.init(0);
        this.lastLocaleTag = this.getCurrentLocaleTag();
        this.showDebugSetupWizardDialog();
        return;
    }

    public void onActivityResult(int p3, int p4, android.content.Intent p5)
    {
        super.onActivityResult(p3, p4, p5);
        if (p3 == 2001) {
            int v4_2;
            if (p3 == 2001) {
                int v4_8;
                if (p4 != -1) {
                    v4_8 = "取消/失败";
                } else {
                    v4_8 = "成功";
                }
                com.yunke.lib_common.util.LogUtil.i("DefaultDialerHelper", "设置默认拨号应用结果: ".concat(v4_8));
                v4_2 = af2.T(this);
                int v0_1 = new StringBuilder("实际检查是否为默认拨号应用: ");
                v0_1.append(v4_2);
                com.yunke.lib_common.util.LogUtil.i("DefaultDialerHelper", v0_1.toString());
            } else {
                v4_2 = 0;
            }
            if (v4_2 == 0) {
                int v4_3 = this.getTAG();
                v4_3.getClass();
                com.yunke.lib_common.util.LogUtil.w(v4_3, "设置默认拨号应用取消或失败");
            } else {
                int v4_4 = this.getTAG();
                v4_4.getClass();
                com.yunke.lib_common.util.LogUtil.i(v4_4, "已成功设置为默认拨号应用");
                this.showSetupWizardDialog();
            }
        }
        if (p3 == 41217) {
            androidx.lifecycle.MutableLiveData v3_2 = ((com.yunke.aioutbound.view.main.MainViewModel) this.viewModel());
            if (v3_2 != null) {
                int v4_6 = v3_2.e;
                if (v4_6 != 0) {
                    if (!this.getPackageManager().canRequestPackageInstalls()) {
                        v3_2.e = 0;
                        v3_2.getToastLd().postValue(this.getString(com.yunke.lib_common.R$string.install_permission_denied));
                    } else {
                        v3_2.e = 0;
                        v3_2.c(this, v4_6);
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onConfigurationChanged(android.content.res.Configuration p2)
    {
        p2.getClass();
        super.onConfigurationChanged(p2);
        String v2_1 = this.getCurrentLocaleTag();
        if ((this.lastLocaleTag.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.lastLocaleTag, v2_1))) {
            this.onLocaleChangedReloadData();
        }
        this.lastLocaleTag = v2_1;
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        this.getWindow().getDecorView().setSystemUiVisibility(1280);
        super.onCreate(p3);
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId().length() == 0) {
            this.finish();
        }
        if (p3) {
            this.hasCheckedBluetoothModePermissions = p3.getBoolean("has_checked_bt_permissions", 0);
            this.hasRequestedBluetoothPermissions = p3.getBoolean("has_requested_bt_permissions", 0);
        }
        return;
    }

    public void onDestroy()
    {
        int v0_0 = this.bridgeStatusListener;
        v0_0.getClass();
        r94.h.remove(v0_0);
        com.yunke.lib_common.util.NetworkQualityMonitor.INSTANCE.stop();
        q40.H(6, "action_on_destroy", 0, 0);
        super.onDestroy();
        return;
    }

    public void onNewIntent(android.content.Intent p4)
    {
        int v1;
        super.onNewIntent(p4);
        String v0 = this.getTAG();
        v0.getClass();
        if (p4 == null) {
            v1 = 0;
        } else {
            v1 = p4.getAction();
        }
        qq0.r("onNewIntent: ", v1, v0);
        this.handleDialPhone(p4);
        this.jumpToTab(p4);
        return;
    }

    public void onPause()
    {
        super.onPause();
        String v0_0 = jg4.r;
        if (v0_0 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v2_0 = fe2.a(this);
            java.util.ArrayList v4_1 = ((java.util.ArrayList) ((java.util.HashMap) v2_0.c).remove(v0_0));
            if (v4_1 != null) {
                int v5_1 = (v4_1.size() - 1);
                while (v5_1 >= 0) {
                    ee2 v7_1 = ((ee2) v4_1.get(v5_1));
                    v7_1.d = 1;
                    int v8 = 0;
                    while (v8 < v7_1.a.countActions()) {
                        String v9_3 = v7_1.a.getAction(v8);
                        java.util.HashMap v10_3 = ((java.util.ArrayList) ((java.util.HashMap) v2_0.d).get(v9_3));
                        if (v10_3 != null) {
                            int v11_1 = (v10_3.size() - 1);
                            while (v11_1 >= 0) {
                                ee2 v12_1 = ((ee2) v10_3.get(v11_1));
                                if (v12_1.b == v0_0) {
                                    v12_1.d = 1;
                                    v10_3.remove(v11_1);
                                }
                                v11_1--;
                            }
                            if (v10_3.size() <= 0) {
                                ((java.util.HashMap) v2_0.d).remove(v9_3);
                            }
                        }
                        v8++;
                    }
                    v5_1--;
                }
            } else {
            }
            jg4.r = 0;
            com.yunke.lib_common.util.LogUtil.i("DefaultDialerSetting", "已取消注册接收器");
        }
        String v0_2 = this.permissionRefreshRunnable;
        if (v0_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v2_3 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
            if (v2_3 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v2_4 = v2_3.getRoot();
                if (v2_4 != null) {
                    v2_4.removeCallbacks(v0_2);
                }
            }
            this.permissionRefreshRunnable = 0;
        }
        String v0_3 = this.guideRetryRunnable;
        if (v0_3 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v2_6 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
            if (v2_6 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v2_7 = v2_6.getRoot();
                if (v2_7 != null) {
                    v2_7.removeCallbacks(v0_3);
                }
            }
            this.guideRetryRunnable = 0;
        }
        return;
    }

    public void onRequestPermissionsResult(int p6, String[] p7, int[] p8)
    {
        p7.getClass();
        p8.getClass();
        super.onRequestPermissionsResult(p6, p7, p8);
        int v1 = 0;
        if (p6 != this.REQ_ALL_RUNTIME) {
            if (p6 == this.REQ_BLUETOOTH_PERMISSIONS) {
                if (p8.length != 0) {
                    while (v1 < p8.length) {
                        if (p8[v1] == 0) {
                            v1++;
                        }
                    }
                    com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "蓝牙模式运行时权限已全部授予");
                    this.hasCheckedBluetoothModePermissions = 1;
                    if (!uk1.h(this).b()) {
                        androidx.constraintlayout.widget.ConstraintLayout v6_6 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
                        if (v6_6 == null) {
                            return;
                        } else {
                            androidx.constraintlayout.widget.ConstraintLayout v6_7 = v6_6.getRoot();
                            if (v6_7 == null) {
                                return;
                            } else {
                                v6_7.postDelayed(new n21(this, 3), 500);
                                return;
                            }
                        }
                    } else {
                        this.showSetupWizardDialog();
                        return;
                    }
                }
                com.yunke.lib_common.util.LogUtil.w("PermissionCheck", "蓝牙模式运行时权限被拒绝");
                this.hasCheckedBluetoothModePermissions = 1;
                androidx.constraintlayout.widget.ConstraintLayout v6_10 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
                if (v6_10 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v6_11 = v6_10.getRoot();
                    if (v6_11 != null) {
                        v6_11.postDelayed(new n21(this, 4), 500);
                        return;
                    }
                }
            }
        } else {
            if (p8.length != 0) {
                while (v1 < p8.length) {
                    if (p8[v1] != 0) {
                        com.yunke.lib_common.util.LogUtil.w("PermissionCheck", "部分运行时权限被拒绝");
                    } else {
                        v1++;
                    }
                }
                com.yunke.lib_common.util.LogUtil.i("PermissionCheck", "所有运行时权限已授予");
            }
            androidx.constraintlayout.widget.ConstraintLayout v6_17 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
            if (v6_17 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v6_18 = v6_17.getRoot();
                if (v6_18 != null) {
                    v6_18.postDelayed(new n21(this, 2), 300);
                    return;
                }
            }
        }
        return;
    }

    public void onRestart()
    {
        super.onRestart();
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (jg4.r == null) {
            jg4.r = new gf(this, 4);
            String v0_11 = fe2.a(this);
            int v2_0 = jg4.r;
            v2_0.getClass();
            android.content.IntentFilter v3_1 = new android.content.IntentFilter("com.yunke.lib_call.ACTION_REQUEST_DEFAULT_DIALER");
            ee2 v5_1 = new ee2(v2_0, v3_1);
            String v6_3 = ((java.util.ArrayList) ((java.util.HashMap) v0_11.c).get(v2_0));
            if (v6_3 == null) {
                v6_3 = new java.util.ArrayList(1);
                ((java.util.HashMap) v0_11.c).put(v2_0, v6_3);
            }
            v6_3.add(v5_1);
            int v2_1 = 0;
            while (v2_1 < v3_1.countActions()) {
                String v6_6 = v3_1.getAction(v2_1);
                java.util.ArrayList v8_5 = ((java.util.ArrayList) ((java.util.HashMap) v0_11.d).get(v6_6));
                if (v8_5 == null) {
                    v8_5 = new java.util.ArrayList(1);
                    ((java.util.HashMap) v0_11.d).put(v6_6, v8_5);
                }
                v8_5.add(v5_1);
                v2_1++;
            }
            com.yunke.lib_common.util.LogUtil.i("DefaultDialerSetting", "已在 MainActivity 注册接收器");
        } else {
            com.yunke.lib_common.util.LogUtil.w("DefaultDialerSetting", "接收器已注册");
        }
        String v0_4 = this.specialPermissionDialog;
        if (v0_4 == null) {
            if (!this.pendingShowPermissionGuide) {
                String v0_7 = System.currentTimeMillis();
                long v4_2 = this.permissionCheckMinInterval;
                if ((v0_7 - this.lastPermissionCheckTime) < v4_2) {
                    boolean v1_3 = new StringBuilder("onResume 防抖: 距上次检查不足 ");
                    v1_3.append(v4_2);
                    v1_3.append("ms，跳过");
                    com.yunke.lib_common.util.LogUtil.i("PermissionCheck", v1_3.toString());
                } else {
                    this.lastPermissionCheckTime = v0_7;
                    this.checkPermission();
                }
            } else {
                this.pendingShowPermissionGuide = 0;
                this.retryShowPermissionGuide();
            }
            com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
            com.yunke.lib_call.remote.RemoteSessionManager.a();
            String v0_10 = this.getCurrentLocaleTag();
            if ((this.lastLocaleTag.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.lastLocaleTag, v0_10))) {
                this.onLocaleChangedReloadData();
            }
            this.lastLocaleTag = v0_10;
            return;
        } else {
            if (!v0_4.isShowing()) {
                v0_4.show();
            }
            this.retryRefreshPermissions(v0_4);
            com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
            com.yunke.lib_call.remote.RemoteSessionManager.a();
            return;
        }
    }

    public void onSaveInstanceState(android.os.Bundle p3)
    {
        p3.getClass();
        super.onSaveInstanceState(p3);
        p3.putBoolean("has_checked_bt_permissions", this.hasCheckedBluetoothModePermissions);
        p3.putBoolean("has_requested_bt_permissions", this.hasRequestedBluetoothPermissions);
        return;
    }

    public void setListener()
    {
        androidx.activity.c v0_4 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.activity.c v0_6 = v0_4.takeoverBanner;
            if (v0_6 != null) {
                cx4.u(v0_6, new wq1());
                v0_6.bringToFront();
            }
        }
        androidx.activity.c v0_2 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.activity.c v0_3 = v0_2.customTabBar;
            if (v0_3 != null) {
                v0_3.setOnTabSelectedListener(new fs2(this, 22));
            }
        }
        this.getOnBackPressedDispatcher().a(this, new sh2(this));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        l32 v2_2 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v2_2.with("event_tutu_ready").observerSticky(this, 1, new e50(21, new u(25, this, new mh2(this, 2))));
        v2_2.with("event_device_mode_changed").observe(this, new l32(4, new nh2(this, 2)));
        v2_2.with("event_main_tab").observe(this, new l32(4, new nh2(this, 3)));
        v2_2.with("event_call_phone").observe(this, new l32(4, new nh2(this, 4)));
        java.util.concurrent.CopyOnWriteArrayList v0_14 = ((com.yunke.aioutbound.view.main.MainViewModel) this.viewModel());
        if (v0_14 != null) {
            java.util.concurrent.CopyOnWriteArrayList v0_15 = v0_14.a;
            if (v0_15 != null) {
                v0_15.observe(this, new l32(4, new nh2(this, 5)));
            }
        }
        v2_2.with("event_app_upgrade_available").observerSticky(this, new l32(4, new nh2(this, 6)));
        java.util.concurrent.CopyOnWriteArrayList v0_19 = ((com.yunke.aioutbound.view.main.MainViewModel) this.viewModel());
        if (v0_19 != null) {
            java.util.concurrent.CopyOnWriteArrayList v0_20 = v0_19.b;
            if (v0_20 != null) {
                v0_20.observe(this, new l32(4, new nh2(this, 7)));
            }
        }
        java.util.concurrent.CopyOnWriteArrayList v0_22 = ((com.yunke.aioutbound.view.main.MainViewModel) this.viewModel());
        if (v0_22 != null) {
            java.util.concurrent.CopyOnWriteArrayList v0_23 = v0_22.c;
            if (v0_23 != null) {
                v0_23.observe(this, new l32(4, new nh2(this, 8)));
            }
        }
        v2_2.with("event_logout").observe(this, new l32(4, new nh2(this, 9)));
        v2_2.with("EVENT_TOKEN_ERROR").observe(this, new l32(4, new nh2(this, 10)));
        v2_2.with("event_update_takeover_banner").observe(this, new l32(4, new nh2(this, 1)));
        kotlin.jvm.functions.Function1 v6_1 = this.bridgeStatusListener;
        v6_1.getClass();
        r94.h.addIfAbsent(v6_1);
        return;
    }

    public final void updateAiTabIcon(boolean p1)
    {
        int v1_1;
        if (p1 == 0) {
            v1_1 = ep3.ic_tab_task_p;
        } else {
            v1_1 = ep3.ic_tab_task;
        }
        android.widget.ImageView v0_2 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.ImageView v0_3 = v0_2.ivAiCenter;
            if (v0_3 != null) {
                v0_3.setImageResource(v1_1);
            }
        }
        return;
    }

    public final void updateTakeoverBanner()
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityMainBinding) this.viewBinding());
        if (v0_1 != 0) {
            int v0_2 = v0_1.takeoverBanner;
            if ((v0_2 != 0) && (!this.renderBridgeBanner(v0_2))) {
                int v1_0 = tm2.W();
                Object[] v2_1 = tm2.Y(0);
                if ((v1_0 != 0) || (v2_1 != null)) {
                    StringBuilder v3_1 = new StringBuilder();
                    if (v2_1 != null) {
                        Object[] v2_3 = this.getString(com.yunke.lib_common.R$string.call_out);
                        StringBuilder v6_2 = this.extractNames(this.getCallTypeString(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT));
                        StringBuilder v7_1 = new StringBuilder();
                        v7_1.append(v2_3);
                        v7_1.append("【");
                        v7_1.append(v6_2);
                        v7_1.append("】");
                        v3_1.append(v7_1.toString());
                    }
                    if (v1_0 != 0) {
                        int v1_2 = this.getString(com.yunke.lib_common.R$string.call_in);
                        Object[] v2_7 = this.extractNames(this.getCallTypeString(com.yunke.module_api.bean.CallTypeEnum.CALL_IN));
                        StringBuilder v6_4 = new StringBuilder();
                        v6_4.append(v1_2);
                        v6_4.append("【");
                        v6_4.append(v2_7);
                        v6_4.append("】");
                        v3_1.append(v6_4.toString());
                    }
                    v0_2.setText(this.getString(com.yunke.lib_common.R$string.takeover_banner_format, new Object[] {v3_1.toString()})));
                    v0_2.setBackgroundResource(co3.shape_main_banner_bg);
                    v0_2.setTextColor(fn0.a(this, com.yunke.lib_common.R$color.app_theme_color));
                    v0_2.setVisibility(0);
                    this.updateAiTabIcon(0);
                } else {
                    v0_2.setVisibility(8);
                    this.updateAiTabIcon(1);
                    return;
                }
            }
        }
        return;
    }
}

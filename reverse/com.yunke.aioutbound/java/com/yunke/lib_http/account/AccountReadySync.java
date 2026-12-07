package com.yunke.lib_http.account;
public final class AccountReadySync {
    private static final long[] BACKOFF_DELAYS_MS = None;
    private static final android.net.Uri DOMAIN_URI = None;
    public static final com.yunke.lib_http.account.AccountReadySync INSTANCE = None;
    private static final android.net.Uri LOGIN_MODEL_URI = None;
    private static final String TAG = "AccountReadySync";
    private static android.database.ContentObserver contentObserver;
    private static volatile kotlin.jvm.functions.Function0 onAccountReady;
    private static kotlinx.coroutines.Job pollJob;
    private static final java.util.concurrent.atomic.AtomicBoolean readyNotified;
    private static kotlinx.coroutines.CoroutineScope scope;
    private static final java.util.concurrent.atomic.AtomicBoolean started;

    static AccountReadySync()
    {
        com.yunke.lib_http.account.AccountReadySync.INSTANCE = new com.yunke.lib_http.account.AccountReadySync();
        java.util.concurrent.atomic.AtomicBoolean v0_9 = new long[25];
        v0_9 = {4.94e-321, 9.88e-321, 1.482e-320, 2.4703e-320, 2.4703e-320, 2.4703e-320, 4.9407e-320, 4.9407e-320, 4.9407e-320, 7.411e-320, 7.411e-320, 7.411e-320, 9.8813e-320, 9.8813e-320, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319, 1.4822e-319};
        com.yunke.lib_http.account.AccountReadySync.BACKOFF_DELAYS_MS = v0_9;
        java.util.concurrent.atomic.AtomicBoolean v0_11 = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL");
        v0_11.getClass();
        com.yunke.lib_http.account.AccountReadySync.LOGIN_MODEL_URI = v0_11;
        java.util.concurrent.atomic.AtomicBoolean v0_3 = android.net.Uri.parse("content://com.android.dialer.domain/domain");
        v0_3.getClass();
        com.yunke.lib_http.account.AccountReadySync.DOMAIN_URI = v0_3;
        com.yunke.lib_http.account.AccountReadySync.started = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.lib_http.account.AccountReadySync.readyNotified = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    private AccountReadySync()
    {
        return;
    }

    public static final synthetic long[] access$getBACKOFF_DELAYS_MS$p()
    {
        return com.yunke.lib_http.account.AccountReadySync.BACKOFF_DELAYS_MS;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean access$getReadyNotified$p()
    {
        return com.yunke.lib_http.account.AccountReadySync.readyNotified;
    }

    public static final synthetic kotlinx.coroutines.CoroutineScope access$getScope$p()
    {
        return com.yunke.lib_http.account.AccountReadySync.scope;
    }

    public static final synthetic void access$trySyncAccount(com.yunke.lib_http.account.AccountReadySync p0, String p1)
    {
        p0.trySyncAccount(p1);
        return;
    }

    private final void registerObservers(android.content.Context p4)
    {
        String v3_0 = new android.os.Handler;
        v3_0(android.os.Looper.getMainLooper());
        String v0_3 = new com.yunke.lib_http.account.AccountReadySync$registerObservers$observer$1(v3_0);
        com.yunke.lib_http.account.AccountReadySync.contentObserver = v0_3;
        try {
            p4.getContentResolver().registerContentObserver(com.yunke.lib_http.account.AccountReadySync.LOGIN_MODEL_URI, 1, v0_3);
            p4.getContentResolver().registerContentObserver(com.yunke.lib_http.account.AccountReadySync.DOMAIN_URI, 1, v0_3);
            return;
        } catch (String v3_2) {
            ec4.w("注册 ContentObserver 失败: ", v3_2.getMessage(), "AccountReadySync");
            return;
        }
    }

    private final void startPolling()
    {
        this = com.yunke.lib_http.account.AccountReadySync.pollJob;
        kotlinx.coroutines.Job v0 = 0;
        if (this != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(this, 0, 1, 0);
        }
        kotlinx.coroutines.CoroutineScope v2 = com.yunke.lib_http.account.AccountReadySync.scope;
        if (v2 != null) {
            v0 = kotlinx.coroutines.BuildersKt.launch$default(v2, 0, 0, new com.yunke.lib_http.account.AccountReadySync$startPolling$1(0), 3, 0);
        }
        com.yunke.lib_http.account.AccountReadySync.pollJob = v0;
        return;
    }

    private final void trySyncAccount(String p6)
    {
        kotlinx.coroutines.Job v5_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (com.yunke.lib_http.account.AccountReadySyncKt.shouldSyncWorkbenchAccount(v5_0.isNormalAppMode())) {
            v5_0.getYkAccount();
            kotlinx.coroutines.Job v5_8 = v5_0.getUserId();
            if (v5_8.length() != 0) {
                String v0_1 = com.yunke.lib_http.account.AccountReadySync.readyNotified;
                if ((com.yunke.lib_http.account.AccountReadySyncKt.shouldPublishInitialAccountReady(v0_1.get(), v5_8)) && (v0_1.compareAndSet(0, 1))) {
                    qq0.s("[", p6, "] 已同步工作台登录信息 userId=", v5_8, "AccountReadySync");
                    com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_login_info_ready").postLiveData(Boolean.TRUE);
                    try {
                        kotlinx.coroutines.Job v5_3 = com.yunke.lib_http.account.AccountReadySync.onAccountReady;
                    } catch (kotlinx.coroutines.Job v5_4) {
                        ec4.w("onAccountReady 回调异常: ", v5_4.getMessage(), "AccountReadySync");
                        kotlinx.coroutines.Job v5_6 = com.yunke.lib_http.account.AccountReadySync.pollJob;
                        if (v5_6 != null) {
                            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v5_6, 0, 1, 0);
                        }
                        com.yunke.lib_http.account.AccountReadySync.pollJob = 0;
                        return;
                    }
                    if (v5_3 == null) {
                    } else {
                        v5_3.invoke();
                    }
                }
            } else {
                ec4.o("[", p6, "] 仍未拿到 userId", "AccountReadySync");
                return;
            }
        }
        return;
    }

    private final void unregisterObservers()
    {
        try {
            kotlin.Unit v0_1 = com.yunke.lib_common.BaseApplication.getContext().getContentResolver();
        } catch (Exception) {
            v0_1 = 0;
        }
        android.database.ContentObserver v1 = com.yunke.lib_http.account.AccountReadySync.contentObserver;
        try {
            if ((v1 != null) && (v0_1 != null)) {
                v0_1.unregisterContentObserver(v1);
            }
        } catch (Exception) {
        }
        com.yunke.lib_http.account.AccountReadySync.contentObserver = 0;
        return;
    }

    public final kotlin.jvm.functions.Function0 getOnAccountReady()
    {
        return com.yunke.lib_http.account.AccountReadySync.onAccountReady;
    }

    public final void retrySync(android.content.Context p3)
    {
        p3.getClass();
        boolean v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (!v0_0.isNormalAppMode()) {
            if (v0_0.getUserId().length() <= 0) {
                com.yunke.lib_http.account.AccountReadySync.readyNotified.set(0);
                if (com.yunke.lib_http.account.AccountReadySync.started.get()) {
                    this.stop();
                }
                this.start(p3);
            } else {
                return;
            }
        }
        return;
    }

    public final void setOnAccountReady(kotlin.jvm.functions.Function0 p1)
    {
        com.yunke.lib_http.account.AccountReadySync.onAccountReady = p1;
        return;
    }

    public final void start(android.content.Context p6)
    {
        p6.getClass();
        int v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if ((!v0_0.isNormalAppMode()) && (com.yunke.lib_http.account.AccountReadySync.started.compareAndSet(0, 1))) {
            com.yunke.lib_common.util.LogUtil.w("AccountReadySync", "工作手机模式启动账号同步监听（ContentObserver + 按需轮询）");
            int v6_1 = p6.getApplicationContext();
            com.yunke.lib_http.account.AccountReadySync.scope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getDefault()));
            v6_1.getClass();
            this.registerObservers(v6_1);
            int v6_5 = com.yunke.lib_http.account.AccountReadySync$WhenMappings.$EnumSwitchMapping$0[com.yunke.lib_http.account.AccountReadySyncKt.decideAccountReadyStartAction(v0_0.getUserId()).ordinal()];
            if (v6_5 == 1) {
                com.yunke.lib_http.account.AccountReadySync.readyNotified.set(1);
                com.yunke.lib_common.util.LogUtil.w("AccountReadySync", "启动时账号已就绪，保留工作台账号变化监听");
                return;
            } else {
                if (v6_5 != 2) {
                    wq1.q();
                    return;
                } else {
                    this.startPolling();
                    return;
                }
            }
        } else {
            return;
        }
    }

    public final void stop()
    {
        int v0_0 = com.yunke.lib_http.account.AccountReadySync.pollJob;
        if (v0_0 != 0) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        com.yunke.lib_http.account.AccountReadySync.pollJob = 0;
        this.unregisterObservers();
        java.util.concurrent.atomic.AtomicBoolean v3_2 = com.yunke.lib_http.account.AccountReadySync.scope;
        if (v3_2 != null) {
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(v3_2, 0, 1, 0);
        }
        com.yunke.lib_http.account.AccountReadySync.scope = 0;
        com.yunke.lib_http.account.AccountReadySync.started.set(0);
        return;
    }
}
